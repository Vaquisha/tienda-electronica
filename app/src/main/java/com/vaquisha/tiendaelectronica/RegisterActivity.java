package com.vaquisha.tiendaelectronica;

import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {
    /* Preparamos las variables privadas exportadas de la clase Database.java para el acceso a la base datos 'Database' */
    private Database db;
    private EditText editTextTextEmailAddress2;
    private EditText editTextTextPassword2;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.register_activity);
        findViewById(R.id.backBtn).setOnClickListener(v -> back());
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true){
            /* Un pequeño snippet para cambiar la animación por defecto del botón hacia atrás */
            @Override
            public void handleOnBackPressed(){
                finish();
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE){
                    overrideActivityTransition(
                            Activity.OVERRIDE_TRANSITION_CLOSE,
                            android.R.anim.slide_in_left,
                            android.R.anim.slide_out_right);
                } else {
                    overridePendingTransition(
                            android.R.anim.slide_in_left,
                            android.R.anim.slide_out_right);
                }
            }
        });



        /* Se conecta el objeto que lleva la base de datos a los campos en el register_activity.xml de RegisterActivity.java */
        db = new Database(this);
        editTextTextEmailAddress2 = findViewById(R.id.editTextTextEmailAddress2);
        editTextTextPassword2 = findViewById(R.id.editTextTextPassword2);
        /* Se indica que el objeto con el id 'saveLoginButton' debe ejecutar 'saveLogin()' */
        findViewById(R.id.saveLoginButton).setOnClickListener(v -> saveLogin());
    }
    private void back() {
        finish();
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE){
            overrideActivityTransition(
                    Activity.OVERRIDE_TRANSITION_CLOSE,
                    android.R.anim.slide_in_left,
                    android.R.anim.slide_out_right);
        } else {
            overridePendingTransition(
                    android.R.anim.slide_in_left,
                    android.R.anim.slide_out_right);
        }
    }
    /* El metodo saveLogin() con sus condicionales */
    private void saveLogin() {
        /* Declaramos las variables para acceder a los campos del register_activity.xml de RegisterActivity.java */
        String email = editTextTextEmailAddress2.getText().toString().trim();
        String password = editTextTextPassword2.getText().toString().trim();

        /* Si los campos están vacíos, se pide que se ingresen datos */
        if (email.isEmpty() || password.isEmpty()){
            Toast.makeText(this, "Por favor ingrese sus datos", Toast.LENGTH_SHORT).show();
            return;
        }
        /* Si los llena satisfactioramente, se guardan los datos en la base */
        if (db.register(email,password)){
            Toast.makeText(this, "Datos añadidos exitosamente!", Toast.LENGTH_SHORT).show();
            finish();
            /* Un pequeño snippet para cambiar la animación por defecto al terminar el registro */
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE){
                overrideActivityTransition(
                        OVERRIDE_TRANSITION_CLOSE,
                        android.R.anim.slide_in_left,
                        android.R.anim.slide_out_right);
            } else {
                overridePendingTransition(
                        android.R.anim.slide_in_left,
                        android.R.anim.slide_out_right);
            }
            /* Cualquier otro error se indica por este toast */
        } else {
            Toast.makeText(this, "Ha habido un error", Toast.LENGTH_SHORT).show();
        }
    }
}
