package com.example.prodcheck;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.ViewFlipper;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class VerifyProd extends AppCompatActivity {

    private ViewFlipper imageSlider;
    private static final int REQUEST_CODE_PICK_IMAGE = 101;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_verify_prod);

        imageSlider = findViewById(R.id.imageSlider);
        ImageView cameraIcon = findViewById(R.id.cameraIcon);
        ImageView uploadIcon = findViewById(R.id.uploadIcon);

        cameraIcon.setOnClickListener(v -> {
            Intent intent = new Intent(VerifyProd.this, CameraActivity.class);
            startActivity(intent);
        });

        uploadIcon.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_PICK);
            intent.setType("image/*");
            startActivityForResult(intent, REQUEST_CODE_PICK_IMAGE);
        });

        // Populate the slider with images
        int[] images = {R.drawable.real1, R.drawable.real2, R.drawable.real3};
        for (int img : images) {
            ImageView imageView = new ImageView(this);
            imageView.setImageResource(img);
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            imageSlider.addView(imageView);
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == REQUEST_CODE_PICK_IMAGE && resultCode == RESULT_OK && data != null) {
            Uri selectedImageUri = data.getData();

            if (selectedImageUri != null) {
                // ✅ Send the selected image URI to Uploadimage activity
                Intent intent = new Intent(VerifyProd.this, Uploadimage.class);
                intent.putExtra("imageUri", selectedImageUri.toString());
                startActivity(intent);
            } else {
                Toast.makeText(this, "No image selected", Toast.LENGTH_SHORT).show();
            }
        }
    }
}
