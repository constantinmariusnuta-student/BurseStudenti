package org.example;

import org.example.entities.Bursa;
import org.example.entities.Participare;
import org.example.entities.Student;

import java.util.List;
import java.util.Map;

public class Main{
    public static <list> void main(String[] args){
        List<Student> listaStudenti= List.of();
        List<Participare> listaParticipari = List.of();
        List<Bursa> listaBurse = null;
        Map<Student, Bursa> rezultat = algoritmBurse(
                listaStudenti,
                listaParticipari,
                listaBurse
        );
        outputRezultat(rezultat);
    }

    private static Map<Student, Bursa> algoritmBurse(List<Student> listaStudenti, List<Participare> listaParticipari, List<Bursa> listaBurse) {
        return Map.of();
    }

    private static void outputRezultat(Map<Student, Bursa> rezultat) {
    }


}