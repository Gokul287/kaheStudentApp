package com.example.gokul;

import android.content.Intent;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class Profilepage extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profilepage);



    }
    public void onBackPressed() {
        super.onBackPressed();
        startActivity(new Intent(Profilepage.this,Homepage.class));
    }

    public void editbtn(View v) {
        Intent intent = new Intent(this, Editdetails.class);
        startActivity(intent);
        finish();}


}