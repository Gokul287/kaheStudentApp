package com.example.gokul;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class Signuppage extends AppCompatActivity {
//
//    EditText email,iPassword,conpassword;
//    Button sig;
//    String emailpatten="[a-zA-Z0-9._-]+@[a-z]+\\.+[a-z]+";
//    ProgressDialog progressDialog;
//    FirebaseAuth mAuth;
//    FirebaseUser mUser;
//    private Context context;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signuppage);
//
//        context = this;
//        email = findViewById(R.id.email);
//        iPassword = findViewById(R.id.password);
////        conpassword=findViewById(R.id);
//        sig = findViewById(R.id.signupbtn);
//        progressDialog = new ProgressDialog(this);
//        mAuth = FirebaseAuth.getInstance();
//        mUser = mAuth.getCurrentUser();
//        sig.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                perforAuth();
//            }
//
//            private void perforAuth() {
//                String Email = email.getText().toString();
//                String Password = iPassword.getText().toString();
////                String confrimpassword=conpassword.getText().toString();
//
//                if (!Email.matches(emailpatten)) {
//                    email.setError("Enter connext email");
//                } else if (Password.isEmpty() || Password.length() < 6) {
//                    iPassword.setError("Enter proper password");
//                }
//
////                } else if (!Password.equals(confrimpassword)) {
////                    conpassword.setError("Enter correct password");
////                }
//                else {
//                    progressDialog.setMessage("Please wait registration...");
//                    progressDialog.setTitle("Registration");
//                    progressDialog.setCanceledOnTouchOutside(false);
//                    progressDialog.show();
//
//                    mAuth.createUserWithEmailAndPassword(Email, Password).addOnCompleteListener(new OnCompleteListener<AuthResult>() {
//                        @Override
//                        public void onComplete(@NonNull Task<AuthResult> task) {
//                            if (task.isSuccessful()) {
//                                progressDialog.dismiss();
//                                sendUserToNextActivity();
//                                Toast.makeText(Signuppage.this, "Registration successful", Toast.LENGTH_SHORT).show();
//                            } else {
//                                progressDialog.dismiss();
//                                Toast.makeText(Signuppage.this, "" + task.getException(), Toast.LENGTH_SHORT).show();
//                            }
//                        }
//
//                        private void sendUserToNextActivity() {
//                            Intent intent = new Intent(context, Homepage.class);
//                            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_NEW_TASK);
//                            startActivity(intent);
//                        }
//                    });
//                }
//            }
//        });

    }}
