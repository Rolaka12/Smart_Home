package com.example.smart_home;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.os.SharedMemory;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.RadioButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    ListView lista;
    ArrayList<String> lista_tablicy;
    ImageView zdjecie_salon, zdjecie_kuchnia, zdjecie_sypialnia;
    Button przycisk_salon, przycisk_kuchnia, przycisk_sypialnia, zapisz_scene;
    RadioButton tryb_dzienny, tryb_wieczorny, tryb_nocny;
    String[] kolory = {"Biały", "Żółty", "Niebieski"};
    SharedPreferences zapisane_preferencje;
    String zaznaczony_radio_button = "Tryb Wieczorny";
    int Salon_index_koloru, Kuchnia_index_koloru, Sypialnia_index_koloru;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        zdjecie_salon = findViewById(R.id.zdjecie_salon);
        zdjecie_kuchnia = findViewById(R.id.zdjecie_kuchnia);
        zdjecie_sypialnia = findViewById(R.id.zdjecie_sypialnia);
        przycisk_salon = findViewById(R.id.przycisk_salon);
        przycisk_kuchnia = findViewById(R.id.przycisk_kuchnia);
        przycisk_sypialnia = findViewById(R.id.przycisk_sypialnia);
        tryb_dzienny = findViewById(R.id.tryb_dzienny);
        tryb_wieczorny = findViewById(R.id.tryb_wieczorny);
        tryb_nocny = findViewById(R.id.tryb_nocny);
        zapisz_scene = findViewById(R.id.zapisz_scene);
        lista = findViewById(R.id.lista_zapisanych_scen);
        lista_tablicy = new ArrayList<>();
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, lista_tablicy);
        lista.setAdapter(adapter);
        zapisane_preferencje = getSharedPreferences("zapisane_preferencje", Context.MODE_PRIVATE);
        Salon_index_koloru = zapisane_preferencje.getInt("Salon_index_koloru", 1);
        Kuchnia_index_koloru = zapisane_preferencje.getInt("Kuchnia_index_koloru", 1);
        Sypialnia_index_koloru = zapisane_preferencje.getInt("Sypialnia_index_koloru", 1);
        zaznaczony_radio_button = zapisane_preferencje.getString("zaznaczony_radio_button", "Tryb Wieczorny");

        przycisk_salon.setText("Salon: "+kolory[Salon_index_koloru]);
        przycisk_kuchnia.setText("Kuchnia: "+kolory[Kuchnia_index_koloru]);
        przycisk_sypialnia.setText("Sypialnia: "+kolory[Sypialnia_index_koloru]);

        if(Salon_index_koloru == 0){
            zdjecie_salon.setBackgroundColor(Color.WHITE);
        } else if (Salon_index_koloru == 1) {
            zdjecie_salon.setBackgroundColor(Color.YELLOW);
        }else{
            zdjecie_salon.setBackgroundColor(Color.BLUE);
        }

        if(Kuchnia_index_koloru == 0){
            zdjecie_kuchnia.setBackgroundColor(Color.WHITE);
        } else if (Kuchnia_index_koloru == 1) {
            zdjecie_kuchnia.setBackgroundColor(Color.YELLOW);
        }else{
            zdjecie_kuchnia.setBackgroundColor(Color.BLUE);
        }

        if(Sypialnia_index_koloru == 0){
            zdjecie_sypialnia.setBackgroundColor(Color.WHITE);
        } else if (Sypialnia_index_koloru == 1) {
            zdjecie_sypialnia.setBackgroundColor(Color.YELLOW);
        }else{
            zdjecie_sypialnia.setBackgroundColor(Color.BLUE);
        }
        adapter.insert(zaznaczony_radio_button + ": " + kolory[Salon_index_koloru] + ", " + kolory[Kuchnia_index_koloru] + ", " + kolory[Sypialnia_index_koloru], 0);
        zapisz_scene.setOnClickListener(v -> {
            adapter.insert(zaznaczony_radio_button + ": " + kolory[Salon_index_koloru] + ", " + kolory[Kuchnia_index_koloru] + ", " + kolory[Sypialnia_index_koloru], 0);
            adapter.notifyDataSetChanged();
            ZapiszPreferencje();
        });
    }
    public void ZmienTrybOswietlenia(View widok){
        RadioButton zaznaczony_przycisk_radio = (RadioButton) widok;

        if(zaznaczony_przycisk_radio.getId() == R.id.tryb_dzienny){
            Salon_index_koloru = 0;
            zdjecie_salon.setBackgroundColor(Color.WHITE);
            przycisk_salon.setText("Salon: "+kolory[Salon_index_koloru]);
            Kuchnia_index_koloru = 0;
            zdjecie_kuchnia.setBackgroundColor(Color.WHITE);
            przycisk_kuchnia.setText("Kuchnia: "+kolory[Kuchnia_index_koloru]);
            Sypialnia_index_koloru = 0;
            zdjecie_sypialnia.setBackgroundColor(Color.WHITE);
            przycisk_sypialnia.setText("Sypialnia: "+kolory[Sypialnia_index_koloru]);
            zaznaczony_radio_button = "Tryb Dzienny";
        } else if (zaznaczony_przycisk_radio.getId() == R.id.tryb_wieczorny) {
            Salon_index_koloru = 1;
            zdjecie_salon.setBackgroundColor(Color.YELLOW);
            przycisk_salon.setText("Salon: "+kolory[Salon_index_koloru]);
            Kuchnia_index_koloru = 1;
            zdjecie_kuchnia.setBackgroundColor(Color.YELLOW);
            przycisk_kuchnia.setText("Kuchnia: "+kolory[Kuchnia_index_koloru]);
            Sypialnia_index_koloru = 1;
            zdjecie_sypialnia.setBackgroundColor(Color.YELLOW);
            przycisk_sypialnia.setText("Sypialnia: "+kolory[Sypialnia_index_koloru]);
            zaznaczony_radio_button = "Tryb Wieczorny";
        }else{
            Salon_index_koloru = 2;
            zdjecie_salon.setBackgroundColor(Color.BLUE);
            przycisk_salon.setText("Salon: "+kolory[Salon_index_koloru]);
            Kuchnia_index_koloru = 2;
            zdjecie_kuchnia.setBackgroundColor(Color.BLUE);
            przycisk_kuchnia.setText("Kuchnia: "+kolory[Kuchnia_index_koloru]);
            Sypialnia_index_koloru = 2;
            zdjecie_sypialnia.setBackgroundColor(Color.BLUE);
            przycisk_sypialnia.setText("Sypialnia: "+kolory[Sypialnia_index_koloru]);
            zaznaczony_radio_button = "Tryb Nocny";
        }
    }
    public void ZmienKolorPomieszczenia(View widok){
        Button klikniety_przycisk = (Button) widok;

        if(klikniety_przycisk.getId() == R.id.przycisk_salon){
            Salon_index_koloru = (Salon_index_koloru + 1) % 3;
            klikniety_przycisk.setText("Salon: " + kolory[Salon_index_koloru]);
            if(Salon_index_koloru == 0){
                zdjecie_salon.setBackgroundColor(Color.WHITE);
            } else if (Salon_index_koloru == 1) {
                zdjecie_salon.setBackgroundColor(Color.YELLOW);
            }else{
                zdjecie_salon.setBackgroundColor(Color.BLUE);
            }
        }else if(klikniety_przycisk.getId() == R.id.przycisk_kuchnia){
            Kuchnia_index_koloru = (Kuchnia_index_koloru + 1) % 3;
            klikniety_przycisk.setText("Kuchnia: " + kolory[Kuchnia_index_koloru]);
            if(Kuchnia_index_koloru == 0){
                zdjecie_kuchnia.setBackgroundColor(Color.WHITE);
            } else if (Kuchnia_index_koloru == 1) {
                zdjecie_kuchnia.setBackgroundColor(Color.YELLOW);
            }else{
                zdjecie_kuchnia.setBackgroundColor(Color.BLUE);
            }
        }else{
            Sypialnia_index_koloru = (Sypialnia_index_koloru + 1) % 3;
            klikniety_przycisk.setText("Sypialnia: " + kolory[Sypialnia_index_koloru]);
            if(Sypialnia_index_koloru == 0){
                zdjecie_sypialnia.setBackgroundColor(Color.WHITE);
            } else if (Sypialnia_index_koloru == 1) {
                zdjecie_sypialnia.setBackgroundColor(Color.YELLOW);
            }else{
                zdjecie_sypialnia.setBackgroundColor(Color.BLUE);
            }
        }
    }
    public void ZapiszPreferencje(){
        SharedPreferences.Editor editor = zapisane_preferencje.edit();
        editor.putInt("Salon_index_koloru", Salon_index_koloru);
        editor.putInt("Kuchnia_index_koloru", Kuchnia_index_koloru);
        editor.putInt("Sypialnia_index_koloru", Sypialnia_index_koloru);
        editor.putString("zaznaczony_radio_button", zaznaczony_radio_button);
        editor.apply();
    }
}