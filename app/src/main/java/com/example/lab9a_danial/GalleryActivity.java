package com.example.lab9a_danial;

import android.content.Intent;
import android.os.Bundle;
import android.os.Environment;
import android.widget.GridView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

public class GalleryActivity extends AppCompatActivity {

    GridView gridView;
    ArrayList<File> imageFiles;
    ImageAdapter imageAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gallery);

        gridView = findViewById(R.id.gridView);

        loadImages();

        gridView.setOnItemClickListener((parent, view, position, id) -> {
            File selectedFile = imageFiles.get(position);

            Intent intent = new Intent(GalleryActivity.this, ImageViewActivity.class);
            intent.putExtra("imagePath", selectedFile.getAbsolutePath());
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadImages();
    }

    private void loadImages() {
        imageFiles = new ArrayList<>();

        File folder = new File(
                getExternalFilesDir(Environment.DIRECTORY_PICTURES),
                "Lab9Photos"
        );

        if (!folder.exists()) {
            folder.mkdirs();
        }

        File[] files = folder.listFiles((dir, name) ->
                name.toLowerCase().endsWith(".jpg") ||
                        name.toLowerCase().endsWith(".jpeg") ||
                        name.toLowerCase().endsWith(".png")
        );

        if (files != null) {
            Arrays.sort(files, Comparator.comparingLong(File::lastModified).reversed());
            imageFiles.addAll(Arrays.asList(files));
        }

        imageAdapter = new ImageAdapter(this, imageFiles);
        gridView.setAdapter(imageAdapter);

        if (imageFiles.isEmpty()) {
            Toast.makeText(this, "No images found", Toast.LENGTH_SHORT).show();
        }
    }
}