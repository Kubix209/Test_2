package org.example;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {

        List<Mama> mamy = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader("mamy.txt"))) {
            String line = reader.readLine();
            while (line != null) {
                String[] parts = line.split(" ");
                mamy.add(new Mama(Integer.parseInt(parts[0]), parts[1], Integer.parseInt(parts[2]), new ArrayList<>()));
                line = reader.readLine();
            }

        } catch (Exception e) {
            System.out.println("Wyjątek");
            System.out.println(e.getMessage());
        }

        List<Dziecko> dzieci = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader("noworodki.txt"))) {
            String line = reader.readLine();
            while (line != null) {
                String[] parts = line.split(" ");
                for (Mama mama : mamy) {
                    if (Integer.parseInt(parts[6]) == mama.getId()) {
                        dzieci.add(new Dziecko(Integer.parseInt(parts[0]), parts[1], parts[2], parts[3], Integer.parseInt(parts[4]), Integer.parseInt(parts[5]), mama));
                    }
                }
                line = reader.readLine();
            }
        } catch (Exception e) {
            System.out.println("Wyjątek");
            System.out.println(e.getMessage());
        }

        for (Dziecko dziecko : dzieci) {
            dziecko.getMama().getDziecko().add(dziecko);
        }

        //Podaj imię i wzrost najwyższego chłopca oraz imię i wzrost najwyższej dziewczynki.
        //Uwaga: Jest tylko jeden taki chłopiec i tylko jedna taka dziewczynka.

        int najwyzszaCorka = 0;
        int najwyzszySyn = 0;
        String najwyzszaCorkaImie = null;
        String najwyzszySynImie = null;

        for (Dziecko dziecko : dzieci) {

            if (dziecko.getSex().equals("c")) {
                if (dziecko.getHeight() > najwyzszaCorka) {
                    najwyzszaCorka = dziecko.getHeight();
                    najwyzszaCorkaImie = dziecko.getName();
                }
            }

            if (dziecko.getSex().equals("s")) {
                if (dziecko.getHeight() > najwyzszySyn) {
                    najwyzszySyn = dziecko.getHeight();
                    najwyzszySynImie = dziecko.getName();
                }
            }

        }

        System.out.println("Imię najwyższej córki to : " + najwyzszaCorkaImie);
        System.out.println("Wzorst najwyższej córki to : " + najwyzszaCorka);
        System.out.println();
        System.out.println("Imię najwyższego syna to : " + najwyzszySynImie);
        System.out.println("Wzrost najwyższego syna to : " + najwyzszySyn);

        //W którym dniu urodziło się najwięcej dzieci? Podaj datę i liczbę dzieci.
        //Uwaga: Jest tylko jeden taki dzień.
        System.out.println();

        Map<String, Integer> wystapienia = new HashMap<>();
        for (Dziecko dziecko : dzieci) {
            if (wystapienia.containsKey(dziecko.getBirthDate())) {
                int licznik = wystapienia.get(dziecko.getBirthDate());
                wystapienia.put(dziecko.getBirthDate(), licznik + 1);
            } else {
                wystapienia.put(dziecko.getBirthDate(), 1);
            }
        }

        Integer licznik = null;
        String data = null;

        for (Map.Entry<String, Integer> para : wystapienia.entrySet()) {
            if (licznik == null) {
                licznik = para.getValue();
                data = para.getKey();
            } else if (para.getValue() > licznik) {
                licznik = para.getValue();
                data = para.getKey();
            }
        }

        System.out.println("Najczęstsza data urodzeń : " + data);
        System.out.println("Ilość dzieci : " + licznik);


        //Podaj imiona kobiet w wieku poniżej 25 lat, które urodziły dzieci o wadze powyżej 4000 g
        System.out.println();

        for (Mama mama : mamy) {
            if (mama.getAge() < 25) {
                for (Dziecko dziecko : mama.getDziecko()) {
                    if (dziecko.getWeight() > 4000) {
                        System.out.println(mama.getName());
                    }
                }
            }
        }

        //Podaj imiona i daty urodzenia dziewczynek, które odziedziczyły imię po matce.
        System.out.println();

        for (Dziecko dziecko : dzieci) {
            if (dziecko.getSex().equals("c") && dziecko.getMama().getName().equals(dziecko.getName())) {
                System.out.println(dziecko.getName() + dziecko.getBirthDate());
            }
        }

        //Podaj daty, w których urodziły się bliźnięta.
        System.out.println();

        for (int i = 0; i < dzieci.size() - 1; i++) {
            for (int indeks = i + 1; indeks < dzieci.size(); indeks++) {
                if (dzieci.get(i).getBirthDate().equals(dzieci.get(indeks).getBirthDate()) && dzieci.get(i).getMama() == dzieci.get(indeks).getMama()) {
                    System.out.println(dzieci.get(i).getBirthDate());
                }
            }

        }


    }
}