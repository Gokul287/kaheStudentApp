package com.example.gokul;

import android.content.Intent;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

public class Competitionpage extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_competitionpage);
    }
    public void onBackPressed() {
        super.onBackPressed();
        startActivity(new Intent(Competitionpage.this,Homepage.class));
    }
}