package android.marianainacio.etimpamiimarianainaciologinmvc.view;

import android.marianainacio.etimpamiimarianainaciologinmvc.R;
import android.marianainacio.etimpamiimarianainaciologinmvc.controller.UsuarioController;
import android.marianainacio.etimpamiimarianainaciologinmvc.model.Usuario;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class CadastroActivity extends AppCompatActivity {
    Usuario usuario;
    UsuarioController usuarioController;
    EditText nomeInsert,senhaInsert,emailInsert;
    Button cadastrar, entrar;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);

        initComponents();

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        entrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(CadastroActivity.this, LoginActivity.class);
                startActivity(intent);
            }
        });

        cadastrar.setOnClickListener(view->{
            if (validarCampos()){
                usuario = new Usuario();
                String email = emailInsert.getText().toString();
                String senha = senhaInsert.getText().toString();
                String nome = nomeInsert.getText().toString();

                usuario.setNome(nome);
                usuario.setEmail(email);
                usuario.setSenha(senha);

                usuarioController = new UsuarioController(this);

                boolean isCheckUser = usuarioController.checaUsuario(email);
                if (isCheckUser){
                    Toast.makeText(CadastroActivity.this,"Esse usuario ja existe, tente entrar", Toast.LENGTH_LONG).show();
                }else{
                    boolean cadastrado = usuarioController.incluir(usuario);
                    if (cadastrado){
                        Toast.makeText(CadastroActivity.this,"Usuario cadastrado com sucesso", Toast.LENGTH_LONG).show();
                        Intent login = new Intent(CadastroActivity.this, HomeActivity.class);
                        startActivity(login);
                        finish();
                    }else {
                        Toast.makeText(CadastroActivity.this,"Erro ao cadastrar usuario, tente novamente mais tarde", Toast.LENGTH_LONG).show();
                    }
                }
            }
        });


    }
    private boolean validarCampos(){
        boolean validar = false;
        if ( nomeInsert.getText().toString().isEmpty() ||
             emailInsert.getText().toString().isEmpty() ||
             senhaInsert.getText().toString().isEmpty()){
             validar = false;
        }else {
            validar = true;
        }
        return validar;
    }
    private void initComponents(){
        nomeInsert = findViewById(R.id.nomeInsert);
        emailInsert = findViewById(R.id.emailInsert);
        senhaInsert = findViewById(R.id.passwordInsert);
        cadastrar = findViewById(R.id.cadastrar);
        entrar = findViewById(R.id.entrar);
    }
}