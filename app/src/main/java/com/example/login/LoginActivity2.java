package com.example.login;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity2 extends AppCompatActivity {
    EditText etUsername , etPassword;
    Button btnLogin;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login2);

        etUsername = (EditText)findViewById(R.id.etUsernameLogin);
        etPassword = (EditText)findViewById(R.id.etPasswordLogin);
        btnLogin = (Button) findViewById(R.id.btnLoginLogin);
    }
    public void login (View view){
        String Username = etUsername.getText().toString();
        String password = etPassword.getText().toString();
        // TODO : connect to DB an check if username exists, and then check if password is correct
        Toast.makeText(this, "you have sucessfully logged in ", Toast.LENGTH_LONG).show();
        Intent i = new Intent(this, CalcActivity.class);
        startActivity(i);

        }
    }
