package com.example.myapplication;

import java.util.Calendar;
import java.util.Date;

public class Sprawdzian {

    private String przedmiot;
    private String zakres;
    private Calendar data;

    public Sprawdzian(String przedmiot, String zakres) {
        this.przedmiot = przedmiot;
        this.zakres = zakres;
        data = Calendar.getInstance();

    }

    public void ustawdate (int rok, int miesiac, int dzien){

    }

    public String wypiszLadnieDate(){
        int rok = data.get(Calendar.YEAR);
        int miesiac = data.get(Calendar.MONTH)+1;
        int dzien = data.get(Calendar.DAY_OF_MONTH);


        return String.format("%02d.%02d.%04d", dzien, miesiac, rok);
    }

    public Calendar getData() {
        return data;
    }

    public void setData(Calendar data) {
        this.data = data;
    }

    public String getPrzedmiot() {
        return przedmiot;
    }

    public void setPrzedmiot(String przedmiot) {
        this.przedmiot = przedmiot;
    }

    public String getZakres() {
        return zakres;
    }

    public void setZakres(String zakres) {
        this.zakres = zakres;
    }


}
