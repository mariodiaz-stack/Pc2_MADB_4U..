package com.example.appcolee;

import android.os.Bundle;

// Importación de clases necesarias
import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.EditText;
import android.widget.TextView;
import android.view.View;

public class MainActivity extends AppCompatActivity {
    // Declaración de los campos de texto para ingresar los números
    private EditText ET1;
    private EditText ET2;
    // Declaración del campo donde se mostrará el resultado
    private TextView TV1;

    // Método que se ejecuta al iniciar la aplicación
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Permite utilizar toda la pantalla de la aplicación
        EdgeToEdge.enable(this);
        // Carga el diseño de la actividad
        setContentView(R.layout.activity_main);
        // Relaciona los componentes del XML con las variables Java
        ET1 = findViewById(R.id.ET1);
        ET2 = findViewById(R.id.ET2);
        TV1 = findViewById(R.id.TV1);
    }

    // Método que se ejecutará cuando se presione el botón de sumar
    public void sumar(View view) {
        // Obtiene el valor ingresado en el primer campo
        String valor1 = ET1.getText().toString();
        // Obtiene el valor ingresado en el segundo campo
        String valor2 = ET2.getText().toString();
        // Convierte los valores de texto a números enteros
        int nro1 = Integer.parseInt(valor1);
        int nro2 = Integer.parseInt(valor2);
        // Realiza la suma de los dos números
        int suma = nro1 + nro2;
        // Convierte el resultado de número a texto
        String resu = String.valueOf(suma);
        // Muestra el resultado en el TextView
        TV1.setText(resu);
    }
}