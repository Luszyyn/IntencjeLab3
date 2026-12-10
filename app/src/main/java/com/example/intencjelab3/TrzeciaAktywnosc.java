package com.example.intencjelab3;

import android.Manifest;
import android.content.Context;
import android.content.pm.PackageManager;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

public class TrzeciaAktywnosc extends AppCompatActivity {

    private static final int IDENTYFIKATOR_UPRAWNIEN_GPS = 202;

    private Button przyciskRozpocznij;
    private Button przyciskZatrzymaj;
    private TextView wynikSzerokosc;
    private TextView wynikDlugosc;

    public LocationManager menedzerLokalizacji;
    private LocationListener sluchaczPolozenia;

    @Override
    protected void onCreate(Bundle stanInstancji) {
        super.onCreate(stanInstancji);
        setContentView(R.layout.activity_trzecia);

        przyciskRozpocznij = findViewById(R.id.przycisk_rozpocznij);
        przyciskZatrzymaj = findViewById(R.id.przycisk_zatrzymaj);
        wynikSzerokosc = findViewById(R.id.wynik_szerokosc);
        wynikDlugosc = findViewById(R.id.wynik_dlugosc);

        przyciskRozpocznij.setEnabled(true);
        przyciskZatrzymaj.setEnabled(false);

        menedzerLokalizacji = (LocationManager) getSystemService(Context.LOCATION_SERVICE);

        sluchaczPolozenia = new LocationListener() {
            @Override
            public void onLocationChanged(@NonNull Location polozenie) {
                String szerokoscGeograficzna = String.valueOf(polozenie.getLatitude());
                String dlugoscGeograficzna = String.valueOf(polozenie.getLongitude());

                wynikSzerokosc.setText(szerokoscGeograficzna);
                wynikDlugosc.setText(dlugoscGeograficzna);
            }

            @Override
            public void onStatusChanged(String dostawca, int stan, Bundle dodatkoweDane) {
            }

            @Override
            public void onProviderEnabled(@NonNull String dostawca) {
            }

            @Override
            public void onProviderDisabled(@NonNull String dostawca) {
            }
        };

        przyciskRozpocznij.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View widok) {
                wlaczOdczytLokalizacji();
            }
        });

        przyciskZatrzymaj.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View widok) {
                wylaczOdczytLokalizacji();
            }
        });
    }

    private void wlaczOdczytLokalizacji() {
        boolean brakDokladnegoDostepu = ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED;
        boolean brakPrzyblizonegoDostepu = ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED;

        if (brakDokladnegoDostepu && brakPrzyblizonegoDostepu) {
            ActivityCompat.requestPermissions(
                    this,
                    new String[]{Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION},
                    IDENTYFIKATOR_UPRAWNIEN_GPS
            );
            return;
        }

        if (menedzerLokalizacji != null) {
            menedzerLokalizacji.requestLocationUpdates(LocationManager.GPS_PROVIDER, 0, 0, sluchaczPolozenia);
            przyciskRozpocznij.setEnabled(false);
            przyciskZatrzymaj.setEnabled(true);
            Toast.makeText(this, "Uruchomiono odczyt GPS", Toast.LENGTH_SHORT).show();
        }
    }

    private void wylaczOdczytLokalizacji() {
        if (menedzerLokalizacji != null && sluchaczPolozenia != null) {
            menedzerLokalizacji.removeUpdates(sluchaczPolozenia);
        }
        przyciskRozpocznij.setEnabled(true);
        przyciskZatrzymaj.setEnabled(false);
        Toast.makeText(this, "Zatrzymano odczyt GPS", Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onRequestPermissionsResult(int kodZadania, @NonNull String[] uprawnienia, @NonNull int[] wyniki) {
        super.onRequestPermissionsResult(kodZadania, uprawnienia, wyniki);
        if (kodZadania == IDENTYFIKATOR_UPRAWNIEN_GPS) {
            if (wyniki.length > 0 && wyniki[0] == PackageManager.PERMISSION_GRANTED) {
                wlaczOdczytLokalizacji();
            } else {
                Toast.makeText(this, "Nie przyznano uprawnień do lokalizacji", Toast.LENGTH_SHORT).show();
            }
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (menedzerLokalizacji != null && sluchaczPolozenia != null) {
            menedzerLokalizacji.removeUpdates(sluchaczPolozenia);
        }
    }
}
