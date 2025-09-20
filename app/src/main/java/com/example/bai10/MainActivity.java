package com.example.bai10;

import android.os.Bundle;

import com.google.android.material.snackbar.Snackbar;

import androidx.appcompat.app.AppCompatActivity;

import android.view.View;

import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.bai10.databinding.ActivityMainBinding;

import android.view.Menu;
import android.view.MenuItem;
import android.widget.EditText;
import android.widget.Toast;

import java.util.ArrayList;
public class MainActivity extends AppCompatActivity {
    private EditText edtTenChuHo123, edtSoNha123, edtMaCongTo123, edtChiSoCu123, edtChiSoMoi123;
    private RecyclerView recyclerView123;
    private BienLaiAdapter adapter123;
    private QuanLy ql123;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtTenChuHo123 = findViewById(R.id.edtTenChuHo123);
        edtSoNha123 = findViewById(R.id.edtSoNha123);
        edtMaCongTo123 = findViewById(R.id.edtMaCongTo123);
        edtChiSoCu123 = findViewById(R.id.edtChiSoCu123);
        edtChiSoMoi123 = findViewById(R.id.edtChiSoMoi123);
        recyclerView123 = findViewById(R.id.recyclerView123);
        recyclerView123.setLayoutManager(new LinearLayoutManager(this));
        ql123 = new QuanLy();
        findViewById(R.id.btnThem123).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v123) {
                themBienLai123();
            }
        });
        findViewById(R.id.btnHienThiAll123).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v123) {
                adapter123 = new BienLaiAdapter(new ArrayList<>(ql123.getAll123()));
                recyclerView123.setAdapter(adapter123);
            }
        });
    }
    private void themBienLai123() {
        try {
            String tenChuHo = edtTenChuHo123.getText().toString();
            int soNha = Integer.parseInt(edtSoNha123.getText().toString());
            String maCongTo = edtMaCongTo123.getText().toString();
            int chiSoCu = Integer.parseInt(edtChiSoCu123.getText().toString());
            int chiSoMoi = Integer.parseInt(edtChiSoMoi123.getText().toString());
            BienLai bl123 = new BienLai(tenChuHo, soNha, maCongTo, chiSoMoi, chiSoCu);
            ql123.themBienLai123(bl123);
            Toast.makeText(this, "Đã thêm biên lai", Toast.LENGTH_SHORT).show();
            edtTenChuHo123.setText(""); edtSoNha123.setText("");
            edtMaCongTo123.setText(""); edtChiSoCu123.setText(""); edtChiSoMoi123.setText("");
        } catch (Exception e) {
            Toast.makeText(this, "Lỗi nhập liệu", Toast.LENGTH_SHORT).show();
        }
    }
}