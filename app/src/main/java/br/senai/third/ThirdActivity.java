package br.senai.third;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class ThirdActivity extends AppCompatActivity {

    private EditText Cor;
    private TextView saudacao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_third);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Cor = findViewById(R.id.editTextText3);
        saudacao = findViewById(R.id.textSecund2);
        Button btthird2 = findViewById(R.id.buttonThird2);

        String nome = getIntent().getStringExtra("nome");
        saudacao.setText("Olá, " + nome + "!");

        btthird2.setOnClickListener(v -> {
            String cor = Cor.getText().toString();
            Intent resultIntent = new Intent();
            resultIntent.putExtra("cor", cor);
            setResult(RESULT_OK, resultIntent);
            finish();
        });
    }
}