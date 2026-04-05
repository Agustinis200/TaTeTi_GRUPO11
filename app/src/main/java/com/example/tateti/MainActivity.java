package com.example.tateti;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.*;

public class MainActivity extends AppCompatActivity {

    EditText etNombre;
    RadioGroup rgSimbolo;
    Button btnComenzar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etNombre = findViewById(R.id.etNombre);
        rgSimbolo = findViewById(R.id.rgSimbolo);
        btnComenzar = findViewById(R.id.btnComenzar);

        btnComenzar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String nombre = etNombre.getText().toString().trim();
                if(nombre.isEmpty()){
                    nombre = "Extraño";
                }

                int selectedId = rgSimbolo.getCheckedRadioButtonId();
                String simbolo = "X"; // default

                if(selectedId != -1){
                    RadioButton rb = findViewById(selectedId);
                    simbolo = rb.getText().toString();
                } else if (nombre.equalsIgnoreCase("juan")) {
                    simbolo = "X";
                }

                Intent intent = new Intent(MainActivity.this, GameActivity.class);
                intent.putExtra("nombre", nombre);
                intent.putExtra("simbolo", simbolo);
                startActivity(intent);
            }
        });
    }
}