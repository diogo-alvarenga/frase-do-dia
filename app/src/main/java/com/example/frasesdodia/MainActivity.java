package com.example.frasesdodia;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    String[] frases = {"Fizeste-nos para Ti, e inquieto está o nosso coração enquanto não repousa em Ti."
            ,"Ama e faze o que quiseres."
            ,"A medida do amor é amar sem medida."
            ,"Crê para compreender; compreende para crer melhor."
            ,"Errar é humano, mas perseverar no erro é diabólico."
            ,"A esperança tem duas filhas lindas: a indignação e a coragem."};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    public void gerarFrase(View view){
        TextView text = findViewById(R.id.textResultado);
        int numeroAleatorio = new Random().nextInt(6);
        String frase = frases[numeroAleatorio];
        text.setText(frase);
    }

    public void exibirTodas(View view){
        TextView text = findViewById(R.id.textResultado);
        String textoResultado = "";
        for(String frase:frases){
            textoResultado = textoResultado + frase+ "\n";
        }

        text.setText(textoResultado);
    }
}