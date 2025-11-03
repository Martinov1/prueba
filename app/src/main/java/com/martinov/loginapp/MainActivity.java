package com.martinov.loginapp;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText usernameInput;
    EditText passwordInput;
    Button loginBtn;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        usernameInput = findViewById(R.id.username_input);
        passwordInput = findViewById(R.id.password_input);
        loginBtn = findViewById(R.id.login_btn);

        loginBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = usernameInput.getText().toString().trim(); //trim() elimina espacios al principio y final del texto
                String password = passwordInput.getText().toString().trim();

                Log.i("Test Credentials", "Username : " + username + " and Password : " + password);

                //VALIDACIÓN SIMPLE DE USUARIO Y CONTRASÑA
                if (username.equals("admin") && password.equals("1234")) {
                    Toast.makeText(MainActivity.this, "Inicio de sesión exitosa", Toast.LENGTH_SHORT).show();
                    //Toast.makeText(...) mustra un mensaje emergente en pantalla; puedo cambiar "admin" y "1234" por los valores que quiero
                } else {
                    Toast.makeText(MainActivity.this, "Usuario o contraseña incorrectos", Toast.LENGTH_SHORT).show();
                }

            }
        });

    }
}