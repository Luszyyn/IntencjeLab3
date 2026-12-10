package com.example.intencjelab3;


import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private Button przyciskImieNazwisko;
    private Button przyciskAdresUrl;
    private Button przyciskPolozenieGeo;
    private EditText poleTekstoweUrl;

    @Override
    protected void onCreate(Bundle stanInstancji) {
        super.onCreate(stanInstancji);
        setContentView(R.layout.activity_main);

        przyciskImieNazwisko = findViewById(R.id.przycisk_imie_nazwisko);
        przyciskAdresUrl = findViewById(R.id.przycisk_adres_url);
        przyciskPolozenieGeo = findViewById(R.id.przycisk_polozenie_geo);
        poleTekstoweUrl = findViewById(R.id.pole_tekstowe_url);

        przyciskImieNazwisko.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View widok) {
                Intent zamiarOtwarciaDrugiegoEkranu = new Intent(MainActivity.this, DrugaAktywnosc.class);
                startActivity(zamiarOtwarciaDrugiegoEkranu);
            }
        });

        przyciskAdresUrl.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View widok) {
                String wpisanyAdres = poleTekstoweUrl.getText().toString().trim();

                if (wpisanyAdres.isEmpty() || wpisanyAdres.equals("http://")) {
                    Toast.makeText(MainActivity.this, "Wpisz poprawny adres URL", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (!wpisanyAdres.startsWith("http://") && !wpisanyAdres.startsWith("https://")) {
                    wpisanyAdres = "http://" + wpisanyAdres;
                }

                Uri adresZrodlowy = Uri.parse(wpisanyAdres);
                Intent zamiarPrzegladarki = new Intent(Intent.ACTION_VIEW, adresZrodlowy);
                startActivity(zamiarPrzegladarki);
            }
        });

        przyciskPolozenieGeo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View widok) {
                Intent zamiarOtwarciaTrzeciegoEkranu = new Intent(MainActivity.this, TrzeciaAktywnosc.class);
                startActivity(zamiarOtwarciaTrzeciegoEkranu);
            }
        });
    }
}
