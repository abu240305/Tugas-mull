package com.example.tugas1mull;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.textfield.TextInputEditText;

public class MainActivity extends AppCompatActivity {

    // Deklarasi Komponen/Widget
    TextInputEditText edtNama, edtNim, edtKelas;
    Spinner spinnerJurusan;
    RadioGroup rgJk;
    RadioButton rbLaki, rbPerempuan;
    RatingBar ratingBar;
    Button btnSimpan;
    TextView tvHasil;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Inisialisasi ID Komponen dari XML
        edtNama = findViewById(R.id.edtNama);
        edtNim = findViewById(R.id.edtNim);
        edtKelas = findViewById(R.id.edtKelas);
        spinnerJurusan = findViewById(R.id.spinnerJurusan);
        rgJk = findViewById(R.id.rgJk);
        rbLaki = findViewById(R.id.rbLaki);
        rbPerempuan = findViewById(R.id.rbPerempuan);
        ratingBar = findViewById(R.id.ratingBar);
        btnSimpan = findViewById(R.id.btnSimpan);
        tvHasil = findViewById(R.id.tvHasil);

        // Logika ketika tombol Simpan ditekan
        btnSimpan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 1. Mengambil data teks dari form
                String nama = edtNama.getText().toString().trim();
                String nim = edtNim.getText().toString().trim();
                String kelas = edtKelas.getText().toString().trim();

                // 2. Mengambil data dari Spinner Jurusan
                String jurusan = spinnerJurusan.getSelectedItem() != null ?
                        spinnerJurusan.getSelectedItem().toString() : "-";

                // 3. Mengambil data dari RadioButton Jenis Kelamin
                String jenisKelamin = "";
                int selectedJkId = rgJk.getCheckedRadioButtonId();
                if (selectedJkId == R.id.rbLaki) {
                    jenisKelamin = "Laki-laki";
                } else if (selectedJkId == R.id.rbPerempuan) {
                    jenisKelamin = "Perempuan";
                }

                // 4. Mengambil nilai rating bintang (format float, misal 4.0)
                float nilaiRating = ratingBar.getRating();

                // Validasi agar form tidak kosong saat disimpan
                if (nama.isEmpty() || nim.isEmpty() || kelas.isEmpty() || jenisKelamin.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Harap lengkapi semua data!", Toast.LENGTH_SHORT).show();
                    return;
                }

                // Menampilkan hasil inputan ke TextView bagian bawah
                String hasil = "Nama : " + nama + "\n" +
                        "NIM : " + nim + "\n" +
                        "Kelas : " + kelas + "\n" +
                        "Jurusan : " + jurusan + "\n" +
                        "Jenis Kelamin : " + jenisKelamin + "\n" +
                        "Rating Aplikasi : " + nilaiRating;
                tvHasil.setText(hasil);

                // 5. Berpindah halaman ke ProfilActivity sambil MEMBAWA DATA
                Intent intent = new Intent(MainActivity.this, ProfilActivity.class);
                intent.putExtra("DATA_NAMA", nama);
                intent.putExtra("DATA_RATING", nilaiRating); // Mengirim nilai bintang
                startActivity(intent);
            }
        });
    }
}