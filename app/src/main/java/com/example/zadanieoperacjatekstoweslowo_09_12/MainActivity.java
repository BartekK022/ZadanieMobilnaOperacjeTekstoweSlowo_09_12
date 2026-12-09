package com.example.zadanieoperacjatekstoweslowo_09_12;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    EditText editTextSlowo;
    Button buttonNajczesciej, buttonBezPowtorzen;
    TextView textViewWynik;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        editTextSlowo = findViewById(R.id.editTextText);
        buttonNajczesciej = findViewById(R.id.button);
        buttonBezPowtorzen = findViewById(R.id.button2);
        textViewWynik = findViewById(R.id.textView);
        buttonNajczesciej.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        String tekst = textViewWynik.getText().toString();
                        ArrayList<Character> znaki = OperacjeTekstowe.zwrocLiteryNajczestsza(tekst);
                        String wynik = "";
                        for (int i = 0; i < znaki.size(); i++) {
                            wynik += znaki.get(i)
                        }
                        textViewWynik.setText("Litery: " + wynik);
                    }
                }
        );

    }
}