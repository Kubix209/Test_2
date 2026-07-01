package org.example;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {
    public static void main(String[] args) {

        List<Mama> mamy = new ArrayList<>();
        Pattern patternMamy = Pattern.compile("(\\d+)\\s([A-Za-z]+)\\s(\\d+)");

        try (BufferedReader reader = new BufferedReader(new FileReader("mamy.txt"))) {
            String line = reader.readLine();

            while (line != null) {
                Matcher matcher = patternMamy.matcher(line);

                if (matcher.matches()) {
                    int id = Integer.parseInt(matcher.group(1));
                    String name = matcher.group(2);
                    int age = Integer.parseInt(matcher.group(3));
                    mamy.add(new Mama(id, name, age, new ArrayList<>()));
                }

                line = reader.readLine();
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        List<Dziecko> dzieci = new ArrayList<>();
        Pattern patternDzieci = Pattern.compile("(\\d+)\\s(\\w)\\s([A-Za-z]+)\\s(\\d+-\\d+-\\d+)\\s(\\d+)\\s(\\d+)\\s(\\d+)");
        Map<Integer, Integer> powiazanie = new HashMap<>();

        try (BufferedReader reader = new BufferedReader(new FileReader("noworodki.txt"))) {
            String line = reader.readLine();

            while (line != null) {
                Matcher matcher = patternDzieci.matcher(line);

                if (matcher.matches()) {
                    int id = Integer.parseInt(matcher.group(1));
                    String sex = matcher.group(2);
                    String name = matcher.group(3);
                    String birthDate = matcher.group(4);
                    int weight = Integer.parseInt(matcher.group(5));
                    int height = Integer.parseInt(matcher.group(6));
                    int idMatki = Integer.parseInt(matcher.group(7));
                    dzieci.add(new Dziecko(id, sex, name, birthDate, weight, height, null));
                    powiazanie.put(id, idMatki);
                }

                line = reader.readLine();
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        for (Dziecko dziecko : dzieci) {
            int idMatki = powiazanie.get(dziecko.getId());
            for (Mama mama : mamy) {
                if (mama.getId() == idMatki) {
                    mama.dodajDziecko(dziecko);
                }
            }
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
        System.out.println("Wzrost najwyższej córki to : " + najwyzszaCorka);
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
                for (Dziecko dziecko : mama.getDzieci()) {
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
                System.out.println(dziecko.getName() +" " + dziecko.getBirthDate());
            }
        }

        //Podaj daty, w których urodziły się bliźnięta.
        System.out.println();

        for (Mama mama : mamy) {
            Map<String, Integer> bliznieta = new HashMap<>();

            for (Dziecko dziecko : mama.getDzieci()) {
                if (bliznieta.containsKey(dziecko.getBirthDate())) {
                    int counter = bliznieta.get(dziecko.getBirthDate());
                    bliznieta.put(dziecko.getBirthDate(), counter + 1);
                }
                else {
                    bliznieta.put(dziecko.getBirthDate(), 1);
                }
            }

            for (Map.Entry<String, Integer> para : bliznieta.entrySet()) {
                if (para.getValue() > 1) {
                    System.out.println(para.getKey());
                }
            }
        }

    }
}