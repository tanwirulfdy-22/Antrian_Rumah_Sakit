package com.example.antrian_rumah_sakit;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

import com.example.antrian_rumah_sakit.TiketActivity;

public class KamarActivity extends AppCompatActivity {

    // 1. Deklarasikan kedua tombol pilih kamar
    private Button btnPilihVIP;
    private Button btnPilihKelas1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pilih_poli);
        // 2. Hubungkan variabel dengan ID yang ada di XML activity_kamar.xml
        btnPilihVIP = findViewById(R.id.btnPilihVIP);
        btnPilihKelas1 = findViewById(R.id.btnPilihKelas1);

        // 3. Aksi ketika tombol Kamar VIP diklik
        btnPilihVIP.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Pindah ke halaman TiketActivity
                Intent intent = new Intent(KamarActivity.this, TiketActivity.class);
                startActivity(intent);
            }
        });

        // 4. Aksi ketika tombol Kamar Kelas 1 diklik
        btnPilihKelas1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Pindah ke halaman TiketActivity
                Intent intent = new Intent(KamarActivity.this, TiketActivity.class);
                startActivity(intent);
            }
        });
    }
}