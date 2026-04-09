package com.uta.exame;



import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.snackbar.Snackbar;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ListView listViewContactos;
    private Button btnNuevo;

    private ArrayList<Contact> listaContactos;
    private ArrayAdapter<Contact> adapter;

    private Contact contactoEliminado;
    private int posicionEliminada;

    private static final int CODIGO_NUEVO_CONTACTO = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listViewContactos = findViewById(R.id.listViewContactos);
        btnNuevo = findViewById(R.id.btnNuevo);

        listaContactos = new ArrayList<>();

        adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, listaContactos);

        listViewContactos.setAdapter(adapter);

        btnNuevo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this, AddEditContactActivity.class);
                startActivityForResult(intent, CODIGO_NUEVO_CONTACTO);
            }
        });

        listViewContactos.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {

                contactoEliminado = listaContactos.get(position);
                posicionEliminada = position;

                listaContactos.remove(position);
                adapter.notifyDataSetChanged();

                Snackbar.make(findViewById(android.R.id.content),
                                "Contacto eliminado",
                                Snackbar.LENGTH_LONG)
                        .setAction("DESHACER", new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                listaContactos.add(posicionEliminada, contactoEliminado);
                                adapter.notifyDataSetChanged();
                            }
                        })
                        .show();

                return true;
            }
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == CODIGO_NUEVO_CONTACTO && resultCode == RESULT_OK && data != null) {
            Contact contacto = (Contact) data.getSerializableExtra("contacto");

            if (contacto != null) {
                listaContactos.add(contacto);
                adapter.notifyDataSetChanged();
            }
        }
    }
}