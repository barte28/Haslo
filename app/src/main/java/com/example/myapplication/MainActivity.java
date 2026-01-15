package com.example.myapplication;

import androidx.annotation.ColorInt;
import androidx.appcompat.app.AppCompatActivity;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import java.util.Random;

public class MainActivity extends AppCompatActivity {
    EditText dlugosc;
    CheckBox maleLitery;
    CheckBox duzeLitery;
    CheckBox cyfry;
    CheckBox znakiSpecjalne;
    TextView mocHasla;
    TextView hasloText;
    Button generujHaslo
    ;@Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        dlugosc = findViewById(R.id.editTextNumberDlugosc);
        maleLitery = findViewById(R.id.checkBoxMaleLitery);
        duzeLitery = findViewById(R.id.checkBoxDuzeLitery);
        cyfry = findViewById(R.id.checkBoxCyfry);
        znakiSpecjalne = findViewById(R.id.checkBoxZnakiSpecjalne);
        mocHasla = findViewById(R.id.textViewMocHasla);
        hasloText = findViewById(R.id.textViewHaslo);
        generujHaslo = findViewById(R.id.buttonGeneruj);
        generujHaslo.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        boolean czyMaleLitery = maleLitery.isChecked();
                        boolean czyDuzeLitery = duzeLitery.isChecked();
                        boolean czyCyfry = cyfry.isChecked();
                        boolean czyZnaki = znakiSpecjalne.isChecked();
                        int dlugoscHasla = Integer.parseInt(dlugosc.getText().toString());
                        String haslo = generujHaslo(dlugoscHasla, czyMaleLitery, czyDuzeLitery, czyCyfry, czyZnaki);
                        haslo = fryfalnie(haslo);
                        hasloText.setText(haslo);
                        int liczbaSpelnionychWarunkow = 0;
                        if(czyMaleLitery){
                            liczbaSpelnionychWarunkow++;
                        }
                        if (czyDuzeLitery) {
                            liczbaSpelnionychWarunkow++;
                        }
                        if(czyCyfry){
                            liczbaSpelnionychWarunkow++;
                        }
                        if(czyZnaki){
                            liczbaSpelnionychWarunkow++;
                        }
                        if(liczbaSpelnionychWarunkow == 4 && haslo.length() >= 12){
                            mocHasla.setText("Moc hasła: Silne");
                            mocHasla.setTextColor(Color.GREEN);
                        }
                        else if (liczbaSpelnionychWarunkow >= 3 && haslo.length() > 8){
                            mocHasla.setText("Moc hasła: Średnie");
                            mocHasla.setTextColor(Color.YELLOW);
                        }
                        else{
                            mocHasla.setText("Moc hasła: Słabe");
                            mocHasla.setTextColor(Color.RED);
                        }
                    }
                }
        );
    }

    /**
     * Nazwa metody generujHaslo
     * opis - metoda służąca do generowania hasła o określonej długośći i o określonych warunkach
     *
     * parametry
     * liczbaLiter - liczba całkowita przechowująca długośc hasła
     * czymale - zmienna logiczna określająca czy hasło zawiera małe litery
     * czyduze - zmienna logiczna określająca czy hasło zawiera duże litery
     * czycyfry - zmienna logiczna określająca czy hasło zawiera cyfry
     * czyznakiSpecjalne - zmienna logiczna określająca czy hasło zawiera znaki specjalne
     *
     * zwraca wartość nam hasło typu String
     */
    private String generujHaslo(int liczbaLiter, boolean czymale, boolean czyduze, boolean czycyfry , boolean czyznakiSpecjalne){
        String haslo = "";
        String maleLitery = "qwertyuiopasdfghjklzxcvbnm";
        String duzeLitery = "QWERTYUIOPASDFGHJKLZXCVBNM";
        String cyfry = "1234567890";
        String wszystkieZnaki = "";
        String znakiSpejcalne = "!@#$%^&*()<>?:|{}|";
        Random random = new Random();

        if(czymale){
            int i = random.nextInt((maleLitery.length()));
            haslo+= maleLitery.charAt(i);
            wszystkieZnaki += maleLitery;
        }
        if(czycyfry){
            int i = random.nextInt((cyfry.length()));
            haslo+= cyfry.charAt(i);
            wszystkieZnaki += cyfry;
        }
        if(czyduze){
            int i = random.nextInt((duzeLitery.length()));
            haslo+= duzeLitery.charAt(i);
            wszystkieZnaki += duzeLitery;
        }
        if(czyznakiSpecjalne){
            int i = random.nextInt((znakiSpejcalne.length()));
            haslo+= znakiSpejcalne.charAt(i);
            wszystkieZnaki += znakiSpejcalne;
        }
        while(haslo.length() < liczbaLiter){
            int i = random.nextInt(liczbaLiter);
            haslo+= wszystkieZnaki.charAt(i);
        }
        Toast.makeText(this, haslo, Toast.LENGTH_SHORT).show();
        return haslo;
    }

    /**
     * Nazwa metody fryfalnie
     * opis - metoda służąca do przestawiania znaków w haśle
     *
     * parametry
     * slowo - zmienna tekstowa w któej będą mieszane znaki
     *
     * zwaraca wyfyrlane - tekst w którym są wymieszane znaki
     */
    private String fryfalnie(String haslo){
        String wyfyrlane = "";
        Random random = new Random();
        while(haslo.length()>2){
            int i = random.nextInt(haslo.length() - 2)+1;
            wyfyrlane += haslo.charAt(i);
            haslo = haslo.substring(0,i) + haslo.substring(i+1);
        }
        int index1 = random.nextInt( wyfyrlane.length());
        wyfyrlane = wyfyrlane.substring(0,index1) + haslo.charAt(0) + wyfyrlane.substring(index1,wyfyrlane.length());
        int index2 = random.nextInt( wyfyrlane.length());
        wyfyrlane = wyfyrlane.substring(0,index2) + haslo.charAt(1) + wyfyrlane.substring(index2,wyfyrlane.length());
        Toast.makeText(this, wyfyrlane, Toast.LENGTH_SHORT).show();
        return wyfyrlane;
    }
}