package com.example.tugas_pemrograman_mobile_pt13;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText txtKodeBuku, txtJudulBuku, txtPenulis;
    private Button btnSimpan, btnTampil, btnUpdate, btnHapus;
    private TextView txtHasil;
    private DatabaseHelper helper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        helper = new DatabaseHelper(this);

        txtKodeBuku = findViewById(R.id.txtKodeBuku);
        txtJudulBuku = findViewById(R.id.txtJudulBuku);
        txtPenulis = findViewById(R.id.txtPenulis);
        btnSimpan = findViewById(R.id.btnSimpan);
        btnTampil = findViewById(R.id.btnTampil);
        btnUpdate = findViewById(R.id.btnUpdate);
        btnHapus = findViewById(R.id.btnHapus);
        txtHasil = findViewById(R.id.txtHasil);

        btnSimpan.setOnClickListener(v -> simpanData());
        btnTampil.setOnClickListener(v -> tampilkanData());
        btnUpdate.setOnClickListener(v -> updateData());
        btnHapus.setOnClickListener(v -> hapusData());
    }

    private void simpanData() {
        String kode = txtKodeBuku.getText().toString().trim();
        String judul = txtJudulBuku.getText().toString().trim();
        String penulis = txtPenulis.getText().toString().trim();

        if (kode.isEmpty() || judul.isEmpty() || penulis.isEmpty()) {
            Toast.makeText(this, "Semua field harus diisi", Toast.LENGTH_SHORT).show();
            return;
        }

        SQLiteDatabase db = helper.getWritableDatabase();
        db.execSQL("INSERT INTO buku_perpustakaan VALUES('" + kode + "','" + judul + "','" + penulis + "')");
        Toast.makeText(this, "Data berhasil disimpan", Toast.LENGTH_SHORT).show();
        clearInput();
    }

    private void tampilkanData() {
        SQLiteDatabase db = helper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM buku_perpustakaan", null);

        StringBuilder hasil = new StringBuilder();
        while (cursor.moveToNext()) {
            hasil.append(cursor.getString(0)).append(" - ")
                    .append(cursor.getString(1)).append(" - ")
                    .append(cursor.getString(2)).append("\n");
        }
        cursor.close();

        if (hasil.length() == 0) {
            txtHasil.setText("Belum ada data");
        } else {
            txtHasil.setText(hasil.toString());
        }
    }

    private void updateData() {
        String kode = txtKodeBuku.getText().toString().trim();
        String judul = txtJudulBuku.getText().toString().trim();
        String penulis = txtPenulis.getText().toString().trim();

        if (kode.isEmpty()) {
            Toast.makeText(this, "Kode buku harus diisi", Toast.LENGTH_SHORT).show();
            return;
        }

        SQLiteDatabase db = helper.getWritableDatabase();
        db.execSQL("UPDATE buku_perpustakaan SET judul_buku='" + judul + "', penulis='" + penulis + "' WHERE kode_buku='" + kode + "'");
        Toast.makeText(this, "Data berhasil diupdate", Toast.LENGTH_SHORT).show();
        clearInput();
    }

    private void hapusData() {
        String kode = txtKodeBuku.getText().toString().trim();

        if (kode.isEmpty()) {
            Toast.makeText(this, "Kode buku harus diisi", Toast.LENGTH_SHORT).show();
            return;
        }

        SQLiteDatabase db = helper.getWritableDatabase();
        db.execSQL("DELETE FROM buku_perpustakaan WHERE kode_buku='" + kode + "'");
        Toast.makeText(this, "Data berhasil dihapus", Toast.LENGTH_SHORT).show();
        clearInput();
    }

    private void clearInput() {
        txtKodeBuku.setText("");
        txtJudulBuku.setText("");
        txtPenulis.setText("");
    }
}
