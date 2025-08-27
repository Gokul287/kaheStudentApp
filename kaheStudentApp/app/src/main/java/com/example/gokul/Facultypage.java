package com.example.gokul;

import android.content.Intent;

import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

public class Facultypage extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_facultypage);
    }
    public void onBackPressed() {
        super.onBackPressed();
        startActivity(new Intent(Facultypage.this,Homepage.class));
    }
    public void staffbtn(View v) {
        Intent intent = new Intent(this, Engstaffpage.class);
        startActivity(intent);
        finish();}
}