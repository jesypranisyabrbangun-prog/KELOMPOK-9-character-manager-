
package com.unpri.charactermanager.model;

import java.util.ArrayList;

/**
 * Mengelola koleksi Character: tambah, cari, hapus, dan statistik dasar.
 * Menerapkan Composition: CharacterManager memiliki ArrayList<Character>.
 */
public class CharacterManager {

    private final ArrayList<Character> characterList;

    public CharacterManager() {
        this.characterList = new ArrayList<>();
    }

    /**
     * Menambahkan karakter baru.
     * Menolak nama duplikat tanpa membedakan huruf besar/kecil.
     *
     * @return true jika berhasil, false jika gagal.
     */
    public boolean addCharacter(Character character) {
        if (character == null || isNameTaken(character.getName())) {
            System.out.println("Gagal: karakter sudah ada atau data kosong!");
            return false;
        }

        characterList.add(character);
        System.out.println("Karakter '" + character.getName() + "' berhasil ditambahkan.");
        return true;
    }

    /**
     * Mencari karakter berdasarkan nama.
     */
    public Character findByName(String name) {
        if (name == null) {
            return null;
        }

        for (Character c : characterList) {
            if (c.getName().equals(name)) {
                return c;
            }
        }

        return null;
    }

    /**
     * Memeriksa apakah nama sudah digunakan.
     * Tidak membedakan huruf besar dan kecil.
     */
    public boolean isNameTaken(String name) {
        if (name == null) {
            return false;
        }

        for (Character c : characterList) {
            if (c.getName().equalsIgnoreCase(name)) {
                return true;
            }
        }

        return false;
    }

    /**
     * Menghapus karakter berdasarkan nama.
     */
    public boolean removeCharacter(String name) {
        Character target = findByName(name);

        if (target == null) {
            System.out.println("Gagal hapus: karakter '" + name + "' tidak ditemukan.");
            return false;
        }

        characterList.remove(target);
        System.out.println("Karakter '" + name + "' berhasil dihapus.");
        return true;
    }

    /**
     * Menghitung jumlah karakter.
     */
    public int getTotalCharacters() {
        return characterList.size();
    }

    /**
     * Mengembalikan salinan daftar karakter.
     */
    public ArrayList<Character> getAllCharacters() {
        return new ArrayList<>(characterList);
    }

    /**
     * Menghitung rata-rata level karakter.
     */
    public double getAverageLevel() {
        if (characterList.isEmpty()) {
            return 0;
        }

        double totalLevel = 0;

        for (Character c : characterList) {
            totalLevel += c.getLevel();
        }

        return totalLevel / characterList.size();
    }

    /**
     * Mencari karakter berdasarkan tipe.
     */
    public ArrayList<Character> findByType(CharacterType type) {
        ArrayList<Character> hasilFilter = new ArrayList<>();

        for (Character c : characterList) {
            if (c.getType() == type) {
                hasilFilter.add(c);
            }
        }

        return hasilFilter;
    }

    /**
     * Mencari karakter dengan attack power tertinggi.
     */
    public Character findStrongest() {
        if (characterList.isEmpty()) {
            return null;
        }

        Character strongest = characterList.get(0);

        for (Character c : characterList) {
            if (c.getAttackPower() > strongest.getAttackPower()) {
                strongest = c;
            }
        }

        return strongest;
    }
}
