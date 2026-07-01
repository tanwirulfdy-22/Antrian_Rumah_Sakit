package com.example.antrian_rumah_sakit;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // 1. Deklarasi variabel tombol
    private Button btnDarurat;
    private Button btnDaftarReguler;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 2. Hubungkan variabel dengan ID yang ada di XML
        btnDarurat = findViewById(R.id.btnDarurat);
        btnDaftarReguler = findViewById(R.id.btnDaftarReguler);

        // 3. Aksi saat Tombol Reguler diklik
        btnDaftarReguler.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Berpindah dari MainActivity ke PendaftaranActivity
                Intent intent = new Intent(MainActivity.this, PendaftaranActivity.class);
            }
        });

        // 4. Aksi saat Tombol Darurat diklik (Jalur Cepat langsung ke Tiket)
        btnDarurat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Berpindah dari MainActivity langsung ke TiketActivity
                Intent intent = new Intent(MainActivity.this, com.example.antrian_rumah_sakit.TiketActivity.class);
                startActivity(intent);
            }
        });
    }
}