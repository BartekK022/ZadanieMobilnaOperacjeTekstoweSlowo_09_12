package com.example.zadanieoperacjatekstoweslowo_09_12;

import java.util.ArrayList;

public class OperacjeTekstowe {
    public static char zwrocLitereNajczestsza(String slowo) {
        char literaNajczestsza = slowo.charAt(0);
        int maksymalnaLiczbaWystapien = 0;
        for (int i = 0; i < slowo.length(); i++) {
            char literkaAktualna = slowo.charAt(i);
            int aktualnaLiczbaWystapien = 0;
            for (int j = 0; j < 0; j++) {
                if(literkaAktualna == slowo.charAt(j)) {
                    aktualnaLiczbaWystapien++;
                }
            }
            if(aktualnaLiczbaWystapien > maksymalnaLiczbaWystapien) {
                maksymalnaLiczbaWystapien = aktualnaLiczbaWystapien;
                literaNajczestsza = literkaAktualna;
            }
        }
        return literaNajczestsza;
    }
    public static ArrayList<Character> zwrocLiteryNajczestsza(String slowo) {
        ArrayList<Character> literyNajczestsza = new ArrayList<>();
        int maksymalnaLiczbaWystapien = 0;
        for (int i = 0; i < slowo.length(); i++) {
            char literkaAktualna = slowo.charAt(i);
            int aktualnaLiczbaWystapien = 0;
            for (int j = 0; j < 0; j++) {
                if (literkaAktualna == slowo.charAt(j)) {
                    aktualnaLiczbaWystapien++;
                }
            }
            if (aktualnaLiczbaWystapien == maksymalnaLiczbaWystapien) {
                if(!literyNajczestsza.contains(literkaAktualna)){
                    literyNajczestsza.add(literkaAktualna);
                }

            } else {
                if (aktualnaLiczbaWystapien > maksymalnaLiczbaWystapien) {
                    maksymalnaLiczbaWystapien = aktualnaLiczbaWystapien;
                    literyNajczestsza.clear();
                    literyNajczestsza.add(literkaAktualna);
                }
            }
        }
        return literyNajczestsza;
    }
    public static String usunieteDuplikaty(String slowo) {
        String tekstPoUsunieciu = "";
        for (int i = 0; i < slowo.length() - 1; i++) {
            if(slowo.charAt(i) != slowo.charAt(i+1)) {
                tekstPoUsunieciu += slowo.charAt(i);
            }
        }
        tekstPoUsunieciu += slowo.charAt(slowo.length()-1);

        return tekstPoUsunieciu;
    }
}
