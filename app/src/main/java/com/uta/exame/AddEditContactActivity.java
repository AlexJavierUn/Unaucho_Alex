package com.uta.exame;



import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class AddEditContactActivity extends AppCompatActivity {

    private EditText editTextNombre;
    private EditText editTextTelefono;
    private EditText editTextEmail;
    private EditText editTextCalle;
    private EditText editTextCiudad;
    private EditText editTextEstado;
    private EditText editTextZip;
    private Button btnGuardar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit_contact);

        editTextNombre = findViewById(R.id.editTextNombre);
        editTextTelefono = findViewById(R.id.editTextTelefono);
        editTextEmail = findViewById(R.id.editTextEmail);
        editTextCalle = findViewById(R.id.editTextCalle);
        editTextCiudad = findViewById(R.id.editTextCiudad);
        editTextEstado = findViewById(R.id.editTextEstado);
        editTextZip = findViewById(R.id.editTextZip);
        btnGuardar = findViewById(R.id.btnGuardar);

        btnGuardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                guardarContacto();
            }
        });
    }

    private void guardarContacto() {
        String nombre = editTextNombre.getText().toString().trim();
        //String telefono = editTextTelefono.getText().toString().trim();

        String telefonoOriginal = editTextTelefono.getText().toString().trim();
        String telefono = telefonoOriginal.replace(" ", "").replace("-", "");

        String email = editTextEmail.getText().toString().trim();
        String calle = editTextCalle.getText().toString().trim();
        String ciudad = editTextCiudad.getText().toString().trim();
        String estado = editTextEstado.getText().toString().trim();
        String zip = editTextZip.getText().toString().trim();

        if (nombre.isEmpty()) {
            editTextNombre.setError("El nombre es obligatorio");
            editTextNombre.requestFocus();
            return;
        }

        if (!email.isEmpty() && !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            editTextEmail.setError("Email inválido");
            editTextEmail.requestFocus();
            return;
        }





        //Ejercicio 1 – Normalización del teléfono

        /*
      if (!zip.matches("\\d{5}")) {
            editTextZip.setError("Debe tener exactamente 5 dígitos");
            editTextZip.requestFocus();
            return;
        }
        }

        if (!telefono.matches("\\d{10}")) {
            editTextTelefono.setError("Debe tener exactamente 10 dígitos");
            editTextTelefono.requestFocus();
            return;
        }

         */


        if (!zip.matches("\\d{5}")) {
            editTextZip.setError("Debe tener exactamente 5 dígitos");
            editTextZip.requestFocus();
            return;
        }

        //Contact contacto = new Contact(nombre, telefono, email, calle, ciudad, estado, zip);

        Contact contacto = new Contact(nombre, telefono, email, calle, ciudad, estado, zip);

        Intent intent = new Intent();
        intent.putExtra("contacto", contacto);
        setResult(RESULT_OK, intent);
        finish();
    }
}