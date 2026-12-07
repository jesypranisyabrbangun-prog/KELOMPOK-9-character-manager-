package com.unpri.charactermanager.model;

public class ModelCheck {

    private static int passed = 0;
    private static int failed = 0;

    private static void check(String description, boolean result) {
        if (result) {
            System.out.println("[LULUS] " + description);
            passed++;
        } else {
            System.out.println("[GAGAL] " + description);
            failed++;
        }
    }

    public static void main(String[] args) {

        CharacterManager manager = new CharacterManager();

        check("Rata-rata kosong adalah 0",
                manager.getAverageLevel() == 0);

        Character arjuna =
                new Character("Arjuna", CharacterType.WARRIOR, 10);

        check("Karakter berhasil ditambahkan",
                manager.addCharacter(arjuna));

        check("Nama duplikat ditolak",
                !manager.addCharacter(
                        new Character("Arjuna", CharacterType.MAGE, 20)));

        check("Data null ditolak",
                !manager.addCharacter(null));

        check("Jumlah karakter adalah 1",
                manager.getTotalCharacters() == 1);

        check("Daftar karakter berisi 1 data",
                manager.getAllCharacters().size() == 1);

        Character merlin =
                new Character("Merlin", CharacterType.MAGE, 20);

        manager.addCharacter(merlin);

        check("Rata-rata level adalah 15",
                manager.getAverageLevel() == 15.0);

        System.out.println("-------------------------");
        System.out.println("LULUS: " + passed);
        System.out.println("GAGAL: " + failed);
    }
}
