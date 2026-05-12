package com.example.prodcheck;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import android.speech.tts.TextToSpeech;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Uploadimage extends AppCompatActivity implements TextToSpeech.OnInitListener {

    private ImageView uploadedImageView;
    private TextView uploadTextView;
    private TextView detailsView;
    private ImageView soundIcon;

    private ClassifierHelper classifier;
    private ExecutorService executorService = Executors.newSingleThreadExecutor();

    private TextToSpeech tts;
    private boolean ttsReady = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_uploadimage);

        uploadedImageView = findViewById(R.id.uploadedImageView);
        uploadTextView = findViewById(R.id.uploadtextView);
        detailsView = findViewById(R.id.detailsView);
        soundIcon = findViewById(R.id.SoundIcon);

        classifier = new ClassifierHelper(this);

        // Initialize TextToSpeech
        tts = new TextToSpeech(this, this);

        // Load image and classify
        String imageUriStr = getIntent().getStringExtra("imageUri");
        if (imageUriStr != null) {
            Uri imageUri = Uri.parse(imageUriStr);

            uploadedImageView.post(() -> {
                try {
                    Bitmap bitmap;
                    if (Build.VERSION.SDK_INT >= 29) {
                        bitmap = ImageDecoder.decodeBitmap(ImageDecoder.createSource(getContentResolver(), imageUri));
                    } else {
                        bitmap = MediaStore.Images.Media.getBitmap(this.getContentResolver(), imageUri);
                    }

                    uploadedImageView.setImageBitmap(bitmap);

                    executorService.execute(() -> {
                        try {
                            Log.d("UploadImageActivity", "Bitmap width: " + bitmap.getWidth() + ", height: " + bitmap.getHeight());

                            String result = classifier.classify(bitmap).trim();
                            Log.d("UploadImageActivity", "Classified result: '" + result + "'");

                            String details = ProductDetails.getProductInfo(result);

                            runOnUiThread(() -> {
                                uploadTextView.setText("Classified this Product is:\n " + result);
                                detailsView.setText(details);
                            });

                        } catch (Exception e) {
                            e.printStackTrace();
                            runOnUiThread(() -> uploadTextView.setText("Error: " + e.getMessage()));
                        }
                    });

                } catch (Exception e) {
                    e.printStackTrace();
                    runOnUiThread(() -> uploadTextView.setText("Error: " + e.getMessage()));
                }
            });
        }

        // Set click listener on SoundIcon to read text aloud
        soundIcon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!ttsReady) {
                    Log.w("UploadImageActivity", "TTS not ready yet");
                    return;
                }
                String textToSpeak = uploadTextView.getText().toString() + "\n" + detailsView.getText().toString();
                if (!textToSpeak.trim().isEmpty()) {
                    tts.speak(textToSpeak, TextToSpeech.QUEUE_FLUSH, null, "UploadImageTTS");
                }
            }
        });
    }

    @Override
    public void onInit(int status) {
        if (status == TextToSpeech.SUCCESS) {
            int result = tts.setLanguage(Locale.getDefault());
            if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                Log.e("UploadImageActivity", "Language not supported for TTS");
                ttsReady = false;
            } else {
                ttsReady = true;
            }
        } else {
            Log.e("UploadImageActivity", "TTS Initialization failed");
            ttsReady = false;
        }
    }

    @Override
    protected void onDestroy() {
        // Shutdown TTS to release resources
        if (tts != null) {
            tts.stop();
            tts.shutdown();
        }
        executorService.shutdown();
        super.onDestroy();
    }
}
