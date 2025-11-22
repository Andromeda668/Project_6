package com.example.project6;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.*;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    EditText etNumber;
    Spinner spinnerType;
    Button btnSave;
    RecyclerView rvHistory;

    ArrayList<String> data = new ArrayList<>();
    HistoryAdapter adapter;

    String[] jenis = {"Rumah", "Sekolah", "Kantor", "Keluarga", "Pribadi"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etNumber = findViewById(R.id.etNumber);
        spinnerType = findViewById(R.id.spinnerType);
        btnSave = findViewById(R.id.btnSave);
        rvHistory = findViewById(R.id.rvHistory);

        // spinner
        ArrayAdapter<String> sp = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, jenis);
        spinnerType.setAdapter(sp);

        // RecyclerView
        adapter = new HistoryAdapter(data);
        rvHistory.setLayoutManager(new LinearLayoutManager(this));
        rvHistory.setAdapter(adapter);

        // Save button
        btnSave.setOnClickListener(v -> {
            String num = etNumber.getText().toString().trim();
            String type = spinnerType.getSelectedItem().toString();

            if (num.isEmpty()) {
                Toast.makeText(this, "Nomor tidak boleh kosong!", Toast.LENGTH_SHORT).show();
                return;
            }

            data.add(num + " (" + type + ")");
            adapter.notifyDataSetChanged();
            etNumber.setText("");
        });
    }

    // ALERT KETIKA KELUAR
    @Override
    public void onBackPressed() {
        showExitDialog();
    }

    private void showExitDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Keluar Aplikasi")
                .setMessage("Yakin ingin keluar?")
                .setPositiveButton("Ya", (d, w) -> finish())
                .setNegativeButton("Tidak", null)
                .show();
    }
}
