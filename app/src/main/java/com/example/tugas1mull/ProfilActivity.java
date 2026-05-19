package com.example.tugas1mull;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ProfilActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profil);

        // Inisialisasi Komponen Tampilan Profil
        TextView tvNamaProfil = findViewById(R.id.tvNamaProfil);
        RatingBar ratingProfil = findViewById(R.id.ratingProfil);

        ImageButton btnPesan = findViewById(R.id.btnPesan);
        ImageButton btnTelepon = findViewById(R.id.btnTelepon);
        ImageButton btnEmail = findViewById(R.id.btnEmail);

        // Menangkap data kiriman dari MainActivity
        String namaKiriman = getIntent().getStringExtra("DATA_NAMA");
        // Mengambil data rating bintang (jika kosong, otomatis diberi nilai 0)
        float ratingKiriman = getIntent().getFloatExtra("DATA_RATING", 0f);

        // Pasang nama kiriman ke teks nama profil
        if (namaKiriman != null && !namaKiriman.isEmpty()) {
            tvNamaProfil.setText(namaKiriman);
        }

        // AKSI UTAMA: Mengubah bintang di halaman profil agar sama dengan form utama
        ratingProfil.setRating(ratingKiriman);

        // Logika klik tombol ikon di bagian bawah profil (Optional & Pelengkap Tugas)
        btnPesan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(ProfilActivity.this, "Membuka Fitur Pesan...", Toast.LENGTH_SHORT).show();
            }
        });

        btnTelepon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(ProfilActivity.this, "Memulai Panggilan Telepon...", Toast.LENGTH_SHORT).show();
            }
        });

        btnEmail.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(ProfilActivity.this, "Membuka Kontak Email...", Toast.LENGTH_SHORT).show();
            }
        });
    }
}