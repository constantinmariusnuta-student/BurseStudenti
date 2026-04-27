package org.example;
import org.example.entities.Bursa;
import org.example.entities.Participare;
import org.example.entities.Student;

import java.util.*;
public class Materie {
    String nume;
    int semestru;
    int numarCredite;
}
public class Main {
    public static void main(String[] args) {
        List<Materie> materii = new ArrayList<>();
        List<Participare> participari = new ArrayList<>();
        List<Bursa> burse = new ArrayList<>();
    }
}

Map<Student>

private static void outputRezultat(Map<Student, Bursa> rezultat) {
    for (Map.Entry<Student, Bursa> entry : rezultat.entrySet()) {
        Student student = entry.getKey();
        Bursa bursa = new Bursa();
        System.out.println(student + " " + bursa);
    }
}

private static Map<Student, Bursa> algoritmBurse(
        List<Student> listaStudenti,
        List<Participare> listaParticipari,
        List<Bursa> listaBurse) {
    Map<Student, Bursa> rezultat = new HashMap<>();
    rezultat.put(new Student(), new Bursa());
    return rezultat;
}