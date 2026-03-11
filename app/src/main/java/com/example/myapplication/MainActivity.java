package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Calendar;

public class MainActivity extends AppCompatActivity {

    ArrayList<Sprawdzian> sprawdziany;
    TextView textViewPrzedmiot, textViewZakres, textViewData;
    DatePicker datePicker;
    Button buttonWstecz, buttonDalej, buttonAktualizuj;
    int aktualnySprawdzian = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        sprawdziany = new ArrayList<>();
        sprawdziany.add(new Sprawdzian("Biologia","Budowa Komórki"));
        sprawdziany.add(new Sprawdzian("Matematyka","Ciągi"));
        sprawdziany.add(new Sprawdzian("Język Polski","Lektura"));
        sprawdziany.add(new Sprawdzian("Język Angielski","Dział 2"));


        textViewPrzedmiot = findViewById(R.id.textViewPrzedmiot);
        textViewZakres = findViewById(R.id.textViewZakres);
        textViewData = findViewById(R.id.textViewData);
        datePicker = findViewById(R.id.datePicker);
        buttonWstecz = findViewById(R.id.button);
        buttonDalej = findViewById(R.id.button3);
        buttonAktualizuj = findViewById(R.id.button2);

        wyswietlSprawdzian(0);

        buttonWstecz.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
              aktualnySprawdzian--;
              if (aktualnySprawdzian < 0){
                  aktualnySprawdzian = sprawdziany.size() - 1;
              }
              wyswietlSprawdzian(aktualnySprawdzian);
            }
        });

        buttonDalej.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                aktualnySprawdzian++;
                if(aktualnySprawdzian == sprawdziany.size()){
                    aktualnySprawdzian = 0;
                }
                wyswietlSprawdzian(aktualnySprawdzian);
            }
        });
        buttonAktualizuj.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int rok = datePicker.getYear();
                int miesiac = datePicker.getMonth();
                int dzien = datePicker.getDayOfMonth();
                sprawdziany.get(aktualnySprawdzian).ustawdate(rok, miesiac, dzien);
            }
        });

        datePicker.setOnDateChangedListener(
                new DatePicker.OnDateChangedListener() {
                    @Override
                    public void onDateChanged(DatePicker datePicker, int i, int i1, int i2) {
                        textViewData.setText(i+":"+i1+";"+i2);
                    }
                }
        );
    }

    private void wyswietlSprawdzian(int i){
        textViewPrzedmiot.setText(sprawdziany.get(i).getPrzedmiot());
        textViewZakres.setText(sprawdziany.get(i).getZakres());
        int rok = sprawdziany.get(i).getData().get(Calendar.YEAR);
        int miesiac = sprawdziany.get(i).getData().get(Calendar.MONTH);
        int dzien = sprawdziany.get(i).getData().get(Calendar.DAY_OF_MONTH);

        datePicker.updateDate(rok, miesiac, dzien);
        textViewData.setText(sprawdziany.get(i).wypiszLadnieDate());
    }

}