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

public class LoginActivity extends AppCompatActivity {
    Usuario usuario;
    UsuarioController usuarioController;
    EditText nomeInsert,senhaInsert,emailInsert;
    Button cadastrar, login;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);

        initComponents();

        cadastrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view){
                Intent intent = new Intent(LoginActivity.this, CadastroActivity.class);
                startActivity(intent);
            }
        });

        login.setOnClickListener(view->{
            if (validarCampos()){
                usuario = new Usuario();
                String email = emailInsert.getText().toString();
                String senha = senhaInsert.getText().toString();

                usuario.setEmail(email);
                usuario.setSenha(senha);

                usuarioController = new UsuarioController(this);

                boolean isCheckSenha = usuarioController.checaSenha(email,senha);
                boolean isCheckUser = usuarioController.checaUsuario(email);
                if(!isCheckUser){
                    Toast.makeText(LoginActivity.this,"Usuario ainda não cadastrado", Toast.LENGTH_LONG).show();
                }else {
                    if(!isCheckSenha){
                        Toast.makeText(LoginActivity.this,"Email ou senha incorretos", Toast.LENGTH_LONG).show();

                    }else {
                        Toast.makeText(LoginActivity.this,"Logado com sucesso", Toast.LENGTH_LONG).show();
                        Intent home = new Intent(LoginActivity.this, HomeActivity.class);
                        startActivity(home);
                    }
                }
            }else{
                Toast.makeText(LoginActivity.this,"Preencha todos os campos", Toast.LENGTH_LONG).show();
            }
        });




    }
    private boolean validarCampos(){
        boolean validar = false;
        if (nomeInsert.getText().toString().isEmpty()
                || emailInsert.getText().toString().isEmpty()
                || senhaInsert.getText().toString().isEmpty()
        ){
            validar = false;
        }else {
            validar = true;
        }
        return validar;
    }
    private void initComponents(){
        emailInsert = findViewById(R.id.emailInsert);
        senhaInsert = findViewById(R.id.passwordInsert);
        cadastrar = findViewById(R.id.cadastar_login);
        login = findViewById(R.id.login);
    }
}