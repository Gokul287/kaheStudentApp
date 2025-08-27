package com.example.gokul;

import android.content.Intent;

import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

public class Forgetpasswordpage extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgetpasswordpage);
    }
    public void onBackPressed() {
        super.onBackPressed();
        startActivity(new Intent(Forgetpasswordpage.this,Loginpage.class));
    }

    public void back(View v) {
        Intent intent = new Intent(this, Loginpage.class);
        startActivity(intent);
        finish();}

}