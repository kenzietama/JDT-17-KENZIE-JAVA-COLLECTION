package com.indivaragroup.services;

import com.indivaragroup.services.dto.Film;

import java.util.*;
import java.time.LocalDate;

public class JavCollection {
    private Scanner input = new Scanner(System.in);
    List<Film> filmList = new ArrayList<>();
    Map<String, Map<String, Map<String, Map<String, List<Film>>>>> nestedCategoryMap = new HashMap<>();

    public JavCollection() {
        init();
    }

    public void print(List<Film> films, String targetCategory) {
        System.out.println("\n=== DATA FILM: " + targetCategory + " ===");
        System.out.println("+----+---------------+----------+----------------+----------+------------------+");
        System.out.printf("| %-2s | %-13s | %-8s | %-14s | %-8s | %-16s |\n", "No", "NAMA_ARTIST", "KODE_AV", "TGL_RELEASE", "CATEGORY", "SUB_CATEGORY");
        System.out.println("+----+---------------+----------+----------------+----------+------------------+");

        int no = 1;
        for (Film film : films) {
            System.out.printf("| %-2d | %-13s | %-8s | %-14s | %-8s | %-16s |\n",
                    no++,
                    film.getActressName(),
                    film.getAvCode(),
                    film.getReleaseDate().toString(),
                    film.getCategory(),
                    film.getSubCategory());
        }
        System.out.println("+----+---------------+----------+----------------+----------+------------------+");
    }

    public void input() {
        while (true) {
            System.out.println("\n=== MAIN MENU ===");
            System.out.println("1. Lihat Kategori Film (Drill-down 4 Level)");
            System.out.println("2. Keluar");
            System.out.print("Pilih menu: ");
            String menuChoice = input.next();

            if (!menuChoice.matches("\\d+")) {
                System.out.println("Pilihan harus berupa angka!");
                continue;
            }

            int menu = Integer.parseInt(menuChoice);
            if (menu == 2) {
                System.out.println("Terima kasih!");
                break;
            }

            try {
                switch (menu) {
                    case 1:
                        executeDrillDown();
                        break;
                    default:
                        System.out.println("Menu tidak tersedia.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private void executeDrillDown() {
        // LEVEL 1
        System.out.println("\n=== FILM CATEGORY ===");
        List<String> l1Keys = new ArrayList<>(nestedCategoryMap.keySet());
        for (int i = 0; i < l1Keys.size(); i++) {
            System.out.println((i + 1) + ". " + l1Keys.get(i));
        }
        String l1Sel = validateAndGetChoice(l1Keys, "Pilih kategori: ");
        Map<String, Map<String, Map<String, List<Film>>>> l2Map = nestedCategoryMap.get(l1Sel);

        // LEVEL 2
        System.out.println("\n=== SUB CATEGORY: " + l1Sel + " ===");
        List<String> l2Keys = new ArrayList<>(l2Map.keySet());
        for (int i = 0; i < l2Keys.size(); i++) {
            System.out.println((i + 1) + ". " + l2Keys.get(i));
        }
        String l2Sel = validateAndGetChoice(l2Keys, "Pilih sub kategori: ");
        Map<String, Map<String, List<Film>>> l3Map = l2Map.get(l2Sel);

        // LEVEL 3
        System.out.println("\n=== SUB SUB CATEGORY: " + l2Sel + " ===");
        List<String> l3Keys = new ArrayList<>(l3Map.keySet());
        for (int i = 0; i < l3Keys.size(); i++) {
            System.out.println((i + 1) + ". " + l3Keys.get(i));
        }
        String l3Sel = validateAndGetChoice(l3Keys, "Pilih sub sub kategori: ");
        Map<String, List<Film>> l4Map = l3Map.get(l3Sel);

        // LEVEL 4
        System.out.println("\n=== LEVEL 4: " + l3Sel + " ===");
        List<String> l4Keys = new ArrayList<>(l4Map.keySet());
        for (int i = 0; i < l4Keys.size(); i++) {
            System.out.println((i + 1) + ". " + l4Keys.get(i));
        }
        String l4Sel = validateAndGetChoice(l4Keys, "Pilih: ");

        // PRINT
        List<Film> targetFilms = l4Map.get(l4Sel);
        print(targetFilms, l4Sel);
    }

    private String validateAndGetChoice(List<String> keys, String promptText) {
        while (true) {
            System.out.print(promptText);
            String choiceString = input.next();

            if (!choiceString.matches("\\d+")) {
                System.out.println("Input harus berupa angka indeks pilihan!");
                continue;
            }

            int index = Integer.parseInt(choiceString) - 1;
            if (index < 0 || index >= keys.size()) {
                System.out.println("Pilihan di luar jangkauan indeks.");
                continue;
            }
            return keys.get(index);
        }
    }

    public void mapCategory(String l1, String l2, String l3, String l4, Film film) {
        nestedCategoryMap
                .computeIfAbsent(l1, k -> new HashMap<>())
                .computeIfAbsent(l2, k -> new HashMap<>())
                .computeIfAbsent(l3, k -> new HashMap<>())
                .computeIfAbsent(l4, k -> new ArrayList<>())
                .add(film);
    }

    public void init() {
        mapCategory("TEEN YO", "SCHOOL GIRL", "UNIFORM", "SUMMER EDITION",
                new Film("Artist A", "ABX-001", LocalDate.of(2026, 1, 15), "TEEN YO", "SUMMER EDITION"));
        mapCategory("TEEN YO", "SCHOOL GIRL", "UNIFORM", "SUMMER EDITION",
                new Film("Artist B", "ABX-002", LocalDate.of(2026, 2, 20), "TEEN YO", "SUMMER EDITION"));

        mapCategory("TEEN YO", "SCHOOL GIRL", "CASUAL", "WEEKEND EDITION",
                new Film("Artist C", "ABX-003", LocalDate.of(2026, 3, 5), "TEEN YO", "WEEKEND EDITION"));
        mapCategory("TEEN YO", "SCHOOL GIRL", "CASUAL", "WEEKEND EDITION",
                new Film("Artist D", "ABX-004", LocalDate.of(2026, 3, 12), "TEEN YO", "WEEKEND EDITION"));

        mapCategory("TEEN YO", "COLLEGE", "FRESHMAN", "DEBUT 2026",
                new Film("Artist E", "ABX-005", LocalDate.of(2026, 4, 1), "TEEN YO", "DEBUT 2026"));
        mapCategory("TEEN YO", "COLLEGE", "FRESHMAN", "DEBUT 2026",
                new Film("Artist F", "ABX-006", LocalDate.of(2026, 4, 10), "TEEN YO", "DEBUT 2026"));

        mapCategory("TEEN YO", "COLLEGE", "SENIOR", "GRADUATION SPECIAL",
                new Film("Artist G", "ABX-007", LocalDate.of(2026, 5, 2), "TEEN YO", "GRADUATION SPECIAL"));
        mapCategory("TEEN YO", "COLLEGE", "SENIOR", "GRADUATION SPECIAL",
                new Film("Artist H", "ABX-008", LocalDate.of(2026, 5, 15), "TEEN YO", "GRADUATION SPECIAL"));

        mapCategory("BEAUTIFUL GIRL", "MODEL", "PROFESSIONAL", "STUDIO SHOOT",
                new Film("Artist I", "ABX-009", LocalDate.of(2026, 4, 5), "BEAUTIFUL GIRL", "STUDIO SHOOT"));
        mapCategory("BEAUTIFUL GIRL", "MODEL", "PROFESSIONAL", "STUDIO SHOOT",
                new Film("Artist J", "ABX-010", LocalDate.of(2026, 4, 7), "BEAUTIFUL GIRL", "STUDIO SHOOT"));

        mapCategory("BEAUTIFUL GIRL", "LIFESTYLE", "TRAVEL", "BEACH VIBES",
                new Film("Artist K", "ABX-011", LocalDate.of(2026, 4, 15), "BEAUTIFUL GIRL", "BEACH VIBES"));
        mapCategory("BEAUTIFUL GIRL", "LIFESTYLE", "TRAVEL", "BEACH VIBES",
                new Film("Artist L", "ABX-012", LocalDate.of(2026, 4, 17), "BEAUTIFUL GIRL", "BEACH VIBES"));

        mapCategory("NEW COMER 2026", "TALENT", "IDOL", "FIRST STAGE",
                new Film("Artist M", "ABX-013", LocalDate.of(2026, 5, 1), "NEW COMER 2026", "FIRST STAGE"));
        mapCategory("NEW COMER 2026", "TALENT", "IDOL", "FIRST STAGE",
                new Film("Artist N", "ABX-014", LocalDate.of(2026, 5, 2), "NEW COMER 2026", "FIRST STAGE"));

        mapCategory("NEW COMER 2026", "ACTRESS", "DRAMA", "BREAKTHROUGH",
                new Film("Artist O", "ABX-015", LocalDate.of(2026, 5, 5), "NEW COMER 2026", "BREAKTHROUGH"));
        mapCategory("NEW COMER 2026", "ACTRESS", "DRAMA", "BREAKTHROUGH",
                new Film("Artist P", "ABX-016", LocalDate.of(2026, 5, 6), "NEW COMER 2026", "BREAKTHROUGH"));
    }
}

