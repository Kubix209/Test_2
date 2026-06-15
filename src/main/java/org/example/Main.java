package org.example;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {

        //Podaj imię i wzrost najwyższego chłopca oraz imię i wzrost najwyższej dziewczynki.
        //Uwaga: Jest tylko jeden taki chłopiec i tylko jedna taka dziewczynka.

        try (BufferedReader reader = new BufferedReader(new FileReader("noworodki.txt"))) {

            String line = reader.readLine();
            int maxWzrostCorka = 0;
            int maxWzrostSyn = 0;
            String maxImieCorka = null;
            String maxImieSyn = null;

            while (line != null) {

                String[] parts = line.split(" ");

                if (parts[1].equals("c")) {
                    if (Integer.parseInt(parts[5]) > maxWzrostCorka) {
                        maxWzrostCorka = Integer.parseInt(parts[5]);
                        maxImieCorka = parts[2];
                    }
                }

                if (parts[1].equals("s")) {
                    if (Integer.parseInt(parts[5]) > maxWzrostSyn) {
                        maxWzrostSyn = Integer.parseInt(parts[5]);
                        maxImieSyn = parts[2];
                    }
                }

                line = reader.readLine();

            }

            System.out.println("Imię najwyższej córki to : " + maxImieCorka);
            System.out.println("Wzorst najwyższej córki to : " + maxWzrostCorka);
            System.out.println();
            System.out.println("Imię najwyższego syna to : " + maxImieSyn);
            System.out.println("Wzrost najwyższego syna to : " + maxWzrostSyn);

        } catch (IOException e) {
            System.out.println("Wyjątek");
            System.out.println(e.getMessage());
        }

        //W którym dniu urodziło się najwięcej dzieci? Podaj datę i liczbę dzieci.
        //Uwaga: Jest tylko jeden taki dzień.
        System.out.println();

        try (BufferedReader reader = new BufferedReader(new FileReader("noworodki.txt"))) {

            String line = reader.readLine();
            Map<String, Integer> wystąpienia = new HashMap<>();

            while (line != null) {
                String[] parts = line.split(" ");
                if (wystąpienia.containsKey(parts[3])) {
                    Integer licznik = wystąpienia.get(parts[3]);
                    wystąpienia.put(parts[3], licznik + 1);
                } else {
                    wystąpienia.put(parts[3], 1);
                }

                line = reader.readLine();
            }

            String maxKey = null;
            Integer maxValue = null;

            for (Map.Entry<String, Integer> para : wystąpienia.entrySet()) {
                if (maxValue == null) {
                    maxValue = para.getValue();
                    maxKey = para.getKey();
                } else if (para.getValue() > maxValue) {
                    maxValue = para.getValue();
                    maxKey = para.getKey();
                }
            }

            System.out.println("Najczęstsza data urodzeń : " + maxKey);
            System.out.println("Ilość dzieci : " + maxValue);

        } catch (Exception e) {
            System.out.println("Wyjątek");
            System.out.println(e.getMessage());
        }

        //Podaj imiona kobiet w wieku poniżej 25 lat, które urodziły dzieci o wadze powyżej 4000 g
        System.out.println();

        try (BufferedReader readerNoworodki = new BufferedReader(new FileReader("noworodki.txt"));
             BufferedReader readerMamy = new BufferedReader(new FileReader("mamy.txt"))) {

            String lineNoworodki = readerNoworodki.readLine();
            String lineMamy = readerMamy.readLine();
            Map<String, String> wybraneMamy = new HashMap<>();
            List<String> finalneMamy = new ArrayList<>();

            while (lineMamy != null) {
                String[] parts = lineMamy.split(" ");
                int age = Integer.parseInt(parts[2]);
                if (age < 25) {
                    wybraneMamy.put(parts[0], parts[1]);
                }
                lineMamy = readerMamy.readLine();
            }


            while (lineNoworodki != null) {
                String[] parts = lineNoworodki.split(" ");
                int weight = Integer.parseInt(parts[4]);
                if (weight > 4000 && wybraneMamy.containsKey(parts[6])) {
                    finalneMamy.add(wybraneMamy.get(parts[6]));
                }
                lineNoworodki = readerNoworodki.readLine();
            }

            System.out.println(finalneMamy);


        } catch (IOException e) {
            System.out.println("Wyjątek");
            System.out.println(e.getMessage());
        }

        //Podaj imiona i daty urodzenia dziewczynek, które odziedziczyły imię po matce.
        System.out.println();

        try (BufferedReader readerNoworodki = new BufferedReader(new FileReader("noworodki.txt"));
             BufferedReader readerMamy = new BufferedReader(new FileReader("mamy.txt"))) {

            String lineNoworodki = readerNoworodki.readLine();
            String lineMamy = readerMamy.readLine();
            Map<String, String> mamy = new HashMap<>();
            List<String> odziedziczone = new ArrayList<>();

            while (lineMamy != null) {
                String[] parts = lineMamy.split(" ");
                mamy.put(parts[0], parts[1]);
                lineMamy = readerMamy.readLine();
            }

            while (lineNoworodki != null) {
                String[] parts = lineNoworodki.split(" ");
                if (parts[1].equals("c") && mamy.containsKey(parts[6]) && parts[2].equals(mamy.get(parts[6]))) {
                    odziedziczone.add("Imię oraz data urodzenia : " + parts[2] + " " + parts[3]);
                }
                lineNoworodki = readerNoworodki.readLine();
            }

            System.out.println(odziedziczone);

        } catch (Exception e) {
            System.out.println("Wyjątek");
            System.out.println(e.getMessage());
        }

        //Podaj daty, w których urodziły się bliźnięta.
        System.out.println();

        try (BufferedReader reader = new BufferedReader(new FileReader("noworodki.txt"))) {

            String line = reader.readLine();
            Map<String, String> blizniaki = new HashMap<>();

            while (line != null) {
                String[] parts = line.split(" ");
                if (blizniaki.containsKey(parts[6] + parts[3])) {
                    System.out.println(parts[3]);
                } else {
                    blizniaki.put(parts[6] + parts[3], parts[2]);
                }
                line = reader.readLine();
            }


        } catch (Exception e) {
            System.out.println("Wyjątek");
            System.out.println(e.getMessage());
        }



    }
}