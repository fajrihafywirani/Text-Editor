package org.yourcompany.yourproject;

import java.util.Stack;

public class Main {
    // Stack untuk menampung riwayat teks (Undo)
    private Stack<String> undoStack = new Stack<>();
    // Stack untuk menampung teks yang di-undo (Redo)
    private Stack<String> redoStack = new Stack<>();
    // String untuk menyimpan keadaan teks saat ini
    private String currentText = "";

    public Main() {
        // Masukkan kondisi awal (teks kosong) ke dalam undoStack
        undoStack.push(currentText);
    }

    // Fungsi Write: Menambah teks baru
    public void write(String newText) {
        // Gabungkan teks lama dengan yang baru
        currentText += newText;
        // Simpan state terbaru ke undoStack
        undoStack.push(currentText);
        // Setiap ada penulisan baru, redoStack harus dikosongkan
        redoStack.clear();
        System.out.println("Menulis: \"" + newText + "\"");
    }

    // Fungsi Undo: Kembali ke isi sebelumnya
    public void undo() {
        if (undoStack.size() > 1) {
            // Ambil state saat ini dan pindahkan ke redoStack
            String popped = undoStack.pop();
            redoStack.push(popped);
            
            // Set teks sekarang ke state teratas di undoStack
            currentText = undoStack.peek();
            System.out.println("Undo berhasil.");
        } else {
            System.out.println("Tidak ada tindakan yang bisa di-undo.");
        }
    }

    // Fungsi Redo: Memulihkan teks yang baru saja di-undo
    public void redo() {
        if (!redoStack.isEmpty()) {
            // Ambil state dari redoStack
            String restored = redoStack.pop();
            // Masukkan kembali ke undoStack
            undoStack.push(restored);
            
            currentText = restored;
            System.out.println("Redo berhasil.");
        } else {
            System.out.println("Tidak ada tindakan yang bisa di-redo.");
        }
    }

    // Fungsi Show: Menampilkan isi teks saat ini
    public void show() {
        System.out.println("\n--- TAMPILAN TEXT EDITOR ---");
        System.out.println(currentText.isEmpty() ? "(Kosong)" : currentText);
        System.out.println("----------------------------\n");
    }

    public static void main(String[] args) {
        Main editor = new Main();

        // Simulasi penggunaan
        editor.write("Halo, ");
        editor.write("selamat datang ");
        editor.write("di pemrograman Java.");
        editor.show();

        editor.undo(); // Menghapus "di pemrograman Java."
        editor.show();

        editor.redo(); // Mengembalikan "di pemrograman Java."
        editor.show();

        editor.undo();
        editor.undo();
        editor.show(); // Kembali ke "Halo, "
    }
}