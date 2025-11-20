package com.example.tickettechandroid.activity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.tickettechandroid.R;
import com.example.tickettechandroid.helper.SessaoHelper;
import com.example.tickettechandroid.helper.UsuarioDAO;
import com.example.tickettechandroid.model.Usuario;

public class LoginActivity extends AppCompatActivity {

    private EditText etEmail, etSenha;
    private Button btnLogin;
    private TextView tvCadastro;
    private UsuarioDAO usuarioDAO;
    private SessaoHelper sessao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        inicializarComponentes();

        // Verificar se já está logado
        if (sessao.isLoggedIn()) {
            irParaHome();
            return;
        }

        btnLogin.setOnClickListener(v -> fazerLogin());
        tvCadastro.setOnClickListener(v -> irParaCadastro());
    }

    private void inicializarComponentes() {
        etEmail = findViewById(R.id.etEmail);
        etSenha = findViewById(R.id.etSenha);
        btnLogin = findViewById(R.id.btnLogin);
        tvCadastro = findViewById(R.id.tvCadastro);

        usuarioDAO = new UsuarioDAO(this);
        sessao = new SessaoHelper(this);
    }

    private void fazerLogin() {
        String email = etEmail.getText().toString().trim();
        String senha = etSenha.getText().toString().trim();

        if (email.isEmpty() || senha.isEmpty()) {
            Toast.makeText(this, "Preencha todos os campos", Toast.LENGTH_SHORT).show();
            return;
        }

        Usuario usuario = usuarioDAO.validarLogin(email, senha);

        if (usuario != null) {
            sessao.criarSessaoLogin(usuario);
            Toast.makeText(this, "Bem-vindo, " + usuario.getNome() + "!", Toast.LENGTH_SHORT).show();
            irParaHome();
        } else {
            Toast.makeText(this, "Email ou senha incorretos", Toast.LENGTH_SHORT).show();
        }
    }

    private void irParaHome() {
        Intent intent = new Intent(this, HomeActivity.class);
        startActivity(intent);
        finish();
    }

    private void irParaCadastro() {
        Intent intent = new Intent(this, CadastroUsuarioActivity.class);
        startActivity(intent);
    }
}