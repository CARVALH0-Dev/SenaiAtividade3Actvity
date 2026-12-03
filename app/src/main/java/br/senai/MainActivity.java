package br.senai;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import br.senai.Second.SecondActivity;
import br.senai.third.R;
import br.senai.third.ThirdActivity;

public class MainActivity extends AppCompatActivity {

    private EditText Nome;
    private TextView RespostaSecond;
    private TextView RespostaThird;

    private final ActivityResultLauncher<Intent> thirdLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    String cor = result.getData().getStringExtra("cor");
                    RespostaThird.setText("Cor favorita: " + cor);
                } else if (result.getResultCode() == RESULT_CANCELED) {
                    RespostaThird.setText("Nenhuma cor escolhida");
                }
            }
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        Nome = findViewById(R.id.editNome);
        Button btsegundo1 = findViewById(R.id.buttonSecond);
        Button btterceiro1 = findViewById(R.id.buttonThird);
        RespostaSecond = findViewById(R.id.RespostaSecond);
        RespostaThird = findViewById(R.id.RespostaThird);

        Intent intentRecebido = getIntent();
        String cidade = intentRecebido.getStringExtra("cidade");
        if (cidade != null) {
            RespostaSecond.setText("Cidade informada: " + cidade);
        }

        btsegundo1.setOnClickListener(v -> {
            String nome = Nome.getText().toString();
            Intent intent = new Intent(MainActivity.this, SecondActivity.class);
            intent.putExtra("nome", nome);
            startActivity(intent);
        });

        btterceiro1.setOnClickListener(v -> {
            String nome = Nome.getText().toString();
            Intent intent = new Intent(MainActivity.this, ThirdActivity.class);
            intent.putExtra("nome", nome);
            thirdLauncher.launch(intent);
        });
    }
}
