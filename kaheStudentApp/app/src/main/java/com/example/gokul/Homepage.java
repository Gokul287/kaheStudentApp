package com.example.gokul;

import android.content.Intent;

import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.FirebaseApp;

public class Homepage extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_homepage);

    }
    public void profilebtn(View v) {
        Intent intent = new Intent(this, Profilepage.class);
        startActivity(intent);
        finish();}
    public void staffbtn(View v) {
        Intent intent = new Intent(this, Facultypage.class);
        startActivity(intent);
        finish();}
    public void studiesbtn(View v) {
        Intent intent = new Intent(this, Studiespage.class);
        startActivity(intent);
        finish();}
    public void attendbtn(View v) {
        Intent intent = new Intent(this, Attendencepage.class);
        startActivity(intent);
        finish();}
    public void noticebtn(View v) {
        Intent intent = new Intent(this, Noticepage.class);
        startActivity(intent);
        finish();}
    public void competitionbtn(View v) {
        Intent intent = new Intent(this, Competitionpage.class);
        startActivity(intent);
        finish();}
}