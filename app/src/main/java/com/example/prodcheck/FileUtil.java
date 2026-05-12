package com.example.prodcheck;

import android.content.Context;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;

public class FileUtil {

    public static MappedByteBuffer loadModelFile(Context context, String filename) throws Exception {
        // Get model file from assets
        try (FileInputStream inputStream = new FileInputStream(context.getAssets().openFd(filename).getFileDescriptor())) {
            FileChannel fileChannel = inputStream.getChannel();
            long startOffset = context.getAssets().openFd(filename).getStartOffset();
            long declaredLength = context.getAssets().openFd(filename).getDeclaredLength();
            return fileChannel.map(FileChannel.MapMode.READ_ONLY, startOffset, declaredLength);
        } catch (Exception e) {
            throw new Exception("Error loading model file", e);
        }
    }

    public static List<String> loadLabelList(Context context, String filename) throws Exception {
        List<String> labelList = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(context.getAssets().open(filename)))) {
            String line;
            while ((line = reader.readLine()) != null) {
                labelList.add(line);
            }
        } catch (Exception e) {
            throw new Exception("Error loading label file", e);
        }
        return labelList;
    }
}
