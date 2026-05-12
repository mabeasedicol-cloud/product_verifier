package com.example.prodcheck;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;

import org.tensorflow.lite.Interpreter;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;

public class ClassifierHelper {

    private Interpreter interpreter;
    private List<String> labelList;
    private static final int IMAGE_SIZE = 224;  // Match with model input

    public ClassifierHelper(Context context) {
        try {
            interpreter = new Interpreter(FileUtil.loadModelFile(context, "model_unquant.tflite"));
            labelList = FileUtil.loadLabelList(context, "labels.txt");
            Log.d("ClassifierHelper", "Label list loaded, size: " + labelList.size());
        } catch (Exception e) {
            Log.e("ClassifierHelper", "Error loading model or labels", e);
        }
    }

    // Classify the image and return label + confidence
    public String classify(Bitmap bitmap) {
        Bitmap scaledBitmap = Bitmap.createScaledBitmap(bitmap, IMAGE_SIZE, IMAGE_SIZE, false);
        ByteBuffer inputBuffer = prepareInputData(scaledBitmap);
        float[][] output = new float[1][labelList.size()];

        try {
            interpreter.run(inputBuffer, output);
        } catch (Exception e) {
            Log.e("ClassifierHelper", "Error during inference", e);
            return "Error during inference: " + e.getMessage();
        }

        // Log output
        Log.d("Classifier Output", "Raw model output:");
        for (int i = 0; i < output[0].length; i++) {
            Log.d("Classifier Output", "Class " + i + ": " + output[0][i]);
        }

        // Get max confidence and label
        int maxIndex = 0;
        float maxProb = 0;
        for (int i = 0; i < output[0].length; i++) {
            if (output[0][i] > maxProb) {
                maxProb = output[0][i];
                maxIndex = i;
            }
        }

        String predictedLabel = labelList.get(maxIndex);
        float confidencePercent = maxProb * 100;
        String result = "" + predictedLabel + "\nConfidence: " + String.format("%.2f", confidencePercent) + "%";

        Log.d("Classifier Output", result);
        return result;
    }

    private ByteBuffer prepareInputData(Bitmap bitmap) {
        if (bitmap.getConfig() == Bitmap.Config.HARDWARE) {
            bitmap = bitmap.copy(Bitmap.Config.ARGB_8888, true);
        }

        ByteBuffer byteBuffer = ByteBuffer.allocateDirect(4 * IMAGE_SIZE * IMAGE_SIZE * 3);
        byteBuffer.order(ByteOrder.nativeOrder());

        int[] intValues = new int[IMAGE_SIZE * IMAGE_SIZE];
        bitmap.getPixels(intValues, 0, IMAGE_SIZE, 0, 0, IMAGE_SIZE, IMAGE_SIZE);

        for (int pixel : intValues) {
            byteBuffer.putFloat(((pixel >> 16) & 0xFF) / 255.f);
            byteBuffer.putFloat(((pixel >> 8) & 0xFF) / 255.f);
            byteBuffer.putFloat((pixel & 0xFF) / 255.f);
        }

        return byteBuffer;
    }
}
