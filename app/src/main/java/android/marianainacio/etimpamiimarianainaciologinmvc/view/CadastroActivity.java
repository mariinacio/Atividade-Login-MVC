package android.marianainacio.etimpamiimarianainaciologinmvc.view;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.marianainacio.etimpamiimarianainaciologinmvc.R;
import android.widget.Button;
import android.widget.EditText;

public class CadastroActivity extends AppCompatActivity {
    EditText nome, email, senha;
    Button cadastrar;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_cadastro);

        initComponents();

        validaCampos();

        cadastrar.setOnClickListener(view->{


            Intent intent = new Intent(CadastroActivity.this, HomeActivity.class);
        }

    }

    private void validaCampos() {

    }

    private void initComponents() {
        nome = findViewById(R.id.nomeInsert);
        email = findViewById(R.id.emailInsert);
        senha = findViewById(R.id.passwordInsert);
        cadastrar = findViewById(R.id.cadastrar);
    }


}

