package com.vaquisha.tiendaelectronica;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainActivity extends AppCompatActivity {
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private Database db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = new Database(this);
        EditText email_here = findViewById(R.id.editTextTextEmailAddress2);
        EditText password_here = findViewById(R.id.editTextTextPassword2);

        Button loginBtn = findViewById(R.id.loginBtn);
        loginBtn.setOnClickListener(v -> {
            String email_ins = email_here.getText().toString().trim();
            String password_ins = password_here.getText().toString().trim();
            loginBtn.setEnabled(false);

            executor.execute(() -> {
                boolean ok = db.login(email_ins, password_ins);
                runOnUiThread(() -> {
                    loginBtn.setEnabled(true);
                    if (ok){
                        Intent intent = new Intent(MainActivity.this, StoreActivity.class);
                        startActivity(intent);
                        Toast.makeText
                                        (this, ok ? "Welcome" : "Login Fallido", Toast.LENGTH_SHORT)
                                .show();
                        finish();
                    } else {
                        Toast.makeText(
                                MainActivity.this, "Algo salió mal, inténtalo nuevamente",
                                Toast.LENGTH_SHORT).show();}

                });
            });
        });

        Button goToRegister = findViewById(R.id.saveLoginButton);
        goToRegister.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, RegisterActivity.class);
            startActivity(intent);
            /* Un pequeño snippet para cambiar la animación por defecto al cambio de activity */
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
                overrideActivityTransition(
                        OVERRIDE_TRANSITION_OPEN,
                        android.R.anim.slide_in_left,
                        android.R.anim.slide_out_right);
            } else {
                overridePendingTransition(
                        android.R.anim.slide_in_left,
                        android.R.anim.slide_out_right
                );
            }
        });

    }
}