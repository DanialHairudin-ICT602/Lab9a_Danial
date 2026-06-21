package com.example.lab9a_danial;

import android.app.AlertDialog;
import android.media.MediaScannerConnection;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class ImageViewActivity extends AppCompatActivity {

    ImageView fullImageView;
    TextView imageTimestamp;
    Button deleteButton;

    File imageFile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_image_view);

        fullImageView = findViewById(R.id.fullImageView);
        imageTimestamp = findViewById(R.id.imageTimestamp);
        deleteButton = findViewById(R.id.deleteButton);

        String imagePath = getIntent().getStringExtra("imagePath");

        if (imagePath == null) {
            Toast.makeText(this, "Image path not found", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        imageFile = new File(imagePath);

        Glide.with(this)
                .load(imageFile)
                .fitCenter()
                .into(fullImageView);

        String dateTaken = new SimpleDateFormat(
                "yyyy-MM-dd @ HH:mm:ss",
                Locale.getDefault()
        ).format(new Date(imageFile.lastModified()));

        imageTimestamp.setText("Taken on: " + dateTaken);

        deleteButton.setOnClickListener(v -> confirmDelete());
    }

    private void confirmDelete() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);

        builder.setTitle("Delete Image");
        builder.setMessage("Are you sure you want to delete this image?");

        builder.setPositiveButton("Yes", (dialog, which) -> {
            boolean deleted = imageFile.delete();

            if (deleted) {
                MediaScannerConnection.scanFile(
                        this,
                        new String[]{imageFile.getAbsolutePath()},
                        null,
                        null
                );

                Toast.makeText(this, "Image deleted", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Failed to delete image", Toast.LENGTH_SHORT).show();
            }
        });

        builder.setNegativeButton("Cancel", null);

        builder.show();
    }
}