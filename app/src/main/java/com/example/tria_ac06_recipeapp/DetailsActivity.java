package com.example.tria_ac06_recipeapp;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;

import com.example.myapplication.R;

public class DetailsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Make sure your XML file in res/layout is named activity_details.xml
        setContentView(R.layout.activity_details);

        // 1. Setup the Search Button (Implicit Intent)
        ImageView searchBtn = findViewById(R.id.searchButton);
        if (searchBtn != null) {
            searchBtn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    String url = "https://norecipes.com/orange-chicken-recipe/";
                    Intent intent = new Intent(Intent.ACTION_VIEW);
                    intent.setData(Uri.parse(url));
                    startActivity(intent);
                }
            });
        }

        // 2. Setup the Share Button (Implicit Intent)
        ImageView shareBtn = findViewById(R.id.shareTopButton);
        if (shareBtn != null) {
            shareBtn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    // This creates the text that will be sent to other apps
                    String shareMessage = "Check out this Orange Chicken recipe! It's delicious.";
                    Intent intent = new Intent(Intent.ACTION_SEND);
                    intent.setType("text/plain");
                    intent.putExtra(Intent.EXTRA_TEXT, shareMessage);
                    startActivity(Intent.createChooser(intent, "Share via"));
                }
            });
        }
    }
}