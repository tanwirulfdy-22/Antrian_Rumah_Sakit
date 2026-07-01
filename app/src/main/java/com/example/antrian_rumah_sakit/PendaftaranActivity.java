package com.example.antrian_rumah_sakit;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class PendaftaranActivity extends AppCompatActivity {

    private Spinner spinnerPoli;
    private TextView tvJadwalDokter;
    private Button btnLanjutKeKamar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pendaftaran);

        spinnerPoli = findViewById(R.id.spinnerPoli);
        tvJadwalDokter = findViewById(R.id.tvJadwalDokter);
        btnLanjutKeKamar = findViewById(R.id.btnLanjutKeKamar);

        spinnerPoli.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String poliTerpilih = parent.getItemAtPosition(position).toString();

                if (position == 0) {
                    tvJadwalDokter.setText("Silakan pilih poli di atas untuk melihat dokter yang bertugas.");
                } else if (poliTerpilih.equals("Poli Umum")) {
                    tvJadwalDokter.setText("Dokter: dr. Andi Wijaya\nJam Praktik: 08:00 - 14:00 WIB\nStatus: Aktif");
                } else if (poliTerpilih.equals("Poli Anak (Pediatri)")) {
                    tvJadwalDokter.setText("Dokter: dr. Citra Amelia, Sp.A\nJam Praktik: 10:00 - 13:00 WIB\nStatus: Aktif");
                } else if (poliTerpilih.equals("Poli Gigi dan Mulut")) {
                    tvJadwalDokter.setText("Dokter: drg. Fajar Santoso\nJam Praktik: 14:00 - 18:00 WIB\nStatus: Aktif");
                } else if (poliTerpilih.equals("Poli Mata")) {
                    tvJadwalDokter.setText("Dokter: dr. Rian Utama, Sp.M\nJam Praktik: 09:00 - 12:00 WIB\nStatus: Ramai");
                } else {
                    tvJadwalDokter.setText("Dokter Spesialis: Bersiap Tatap Muka\nJam Praktik: 08:00 - 16:00 WIB\nStatus: Konfirmasi di Loket");
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });

        btnLanjutKeKamar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(PendaftaranActivity.this, KamarActivity.class);
                startActivity(intent);
            }
        });
    }
}