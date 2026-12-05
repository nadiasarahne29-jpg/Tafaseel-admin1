package com.example.tafaseel_admin1;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // تعريف عناصر الواجهة من ملف التصميم activity_main.xml
    private EditText etEmail, etPassword;
    private Button btnLogin;
    private TextView tvSignUp;
// jasgfdjhasgdjhasgd
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // ربط المتغيرات بالعناصر الموجودة في XML حسب الـ ID
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        tvSignUp = findViewById(R.id.tvSignUp);

        // برمجة الضغط على زر تسجيل الدخول (Log In)
        btnLogin.setOnClickListener(v -> {
            String email = etEmail.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            // التحقق من أن الحقول غير فارغة
            if (TextUtils.isEmpty(email)) {
                etEmail.setError("Email is required");
                return;
            }

            if (TextUtils.isEmpty(password)) {
                etPassword.setError("Password is required");
                return;
            }

            // رسالة مؤقتة لحين ربط Firebase والتحقق الفعلي من الحساب
            Toast.makeText(MainActivity.this, "Logging in: " + email, Toast.LENGTH_SHORT).show();
        });

        // برمجة الضغط على رابط إنشاء حساب جديد (Sign Up)
        tvSignUp.setOnClickListener(v -> {
            // الانتقال إلى شاشة SignUpActivity (سننشئها في الخطوة القادمة)
            Intent intent = new Intent(MainActivity.this, SignUpActivity.class);
            startActivity(intent);
        });
    }
}