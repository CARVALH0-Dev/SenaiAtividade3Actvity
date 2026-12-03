package br.senai.Second;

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

import br.senai.MainActivity;
import br.senai.third.R;

public class SecondActivity extends AppCompatActivity {
    private EditText Cidade;
    private TextView saudacao;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_second);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Cidade = findViewById(R.id.editTextText2);
        saudacao = findViewById(R.id.textSecund);
        Button btsegundo2 = findViewById(R.id.buttonSecond2);

        String nome = getIntent().getStringExtra("nome");
        saudacao.setText("Olá, " + nome + "!");

        btsegundo2.setOnClickListener(v -> {
            String cidade = Cidade.getText().toString();
            Intent intent = new Intent(SecondActivity.this, MainActivity.class);
            intent.putExtra("cidade", cidade);
            startActivity(intent);
        });

    }
}