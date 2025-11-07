package com.example.trivien;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Collections;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "ArrayTask";

    private EditText edtNumbers, edtInputString;
    private Button btnProcess, btnReverse;
    private TextView tvResultString;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // ÁNH XẠ VIEW
        edtNumbers = findViewById(R.id.edtNumbers);
        btnProcess = findViewById(R.id.btnProcess);
        edtInputString = findViewById(R.id.edtInputString);
        btnReverse = findViewById(R.id.btnReverse);
        tvResultString = findViewById(R.id.tvResultString);

        // Nút xử lý dãy số (Bài 4)
        btnProcess.setOnClickListener(v -> processNumbers());

        // Nút đảo chuỗi (Bài 5)
        btnReverse.setOnClickListener(v -> reverseString());
    }

    /** Bài 4 – Xử lý nhập dãy số chẵn/lẻ: chỉ in ra Logcat */
    private void processNumbers() {
        String input = edtNumbers.getText().toString().trim();
        if (TextUtils.isEmpty(input)) {
            Log.w(TAG, "Vui lòng nhập dãy số (ngăn cách bởi dấu phẩy hoặc khoảng trắng)");
            return;
        }

        String[] parts = input.split("[,;\\s]+");
        ArrayList<Integer> numbers = new ArrayList<>();

        for (String p : parts) {
            if (p.isEmpty()) continue;
            try {
                numbers.add(Integer.parseInt(p));
            } catch (NumberFormatException e) {
                Log.w(TAG, "Bỏ qua token không hợp lệ: " + p);
            }
        }

        if (numbers.isEmpty()) {
            Log.d(TAG, "Không có số hợp lệ trong chuỗi nhập.");
            return;
        }

        StringBuilder evens = new StringBuilder();
        StringBuilder odds  = new StringBuilder();

        for (int n : numbers) {
            if (n % 2 == 0)
                evens.append(n).append(' ');
            else
                odds.append(n).append(' ');
        }

        Log.d(TAG, "Số đã nhập: " + input);
        Log.d(TAG, "Chẵn: " + (evens.length() > 0 ? evens.toString().trim() : "(none)"));
        Log.d(TAG, "Lẻ: " + (odds.length() > 0 ? odds.toString().trim() : "(none)"));
    }

    /** Bài 5 – Đảo ngược và in hoa chuỗi */
    private void reverseString() {
        String input = edtInputString.getText().toString().trim();
        if (TextUtils.isEmpty(input)) {
            Toast.makeText(this, "Vui lòng nhập chuỗi ký tự!", Toast.LENGTH_SHORT).show();
            return;
        }

        // Tách từ theo khoảng trắng, đảo ngược thứ tự
        String[] words = input.split("\\s+");
        ArrayList<String> wordList = new ArrayList<>();
        Collections.addAll(wordList, words);
        Collections.reverse(wordList);

        // Ghép lại và in hoa
        String reversed = TextUtils.join(" ", wordList).toUpperCase();

        // In ra View + Toast
        tvResultString.setText(reversed);
        Toast.makeText(this, reversed, Toast.LENGTH_SHORT).show();

        // In ra Logcat
        Log.d(TAG, "Chuỗi gốc: " + input);
        Log.d(TAG, "Chuỗi đảo ngược: " + reversed);
    }
}
