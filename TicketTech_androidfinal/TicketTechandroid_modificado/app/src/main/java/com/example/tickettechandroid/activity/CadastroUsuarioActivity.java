package com.example.tickettechandroid.activity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.tickettechandroid.R;
import com.example.tickettechandroid.helper.UsuarioDAO;
import com.example.tickettechandroid.model.Usuario;

public class CadastroUsuarioActivity extends AppCompatActivity {

    private EditText etNome, etEmail, etSenha, etConfirmarSenha;
    private CheckBox cbLGPD;
    private Button btnCadastrar, btnVoltar;
    private UsuarioDAO usuarioDAO;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cadastro_usuario);

        inicializarComponentes();

        btnCadastrar.setOnClickListener(v -> cadastrarUsuario());
        btnVoltar.setOnClickListener(v -> finish());
    }

    private void inicializarComponentes() {
        etNome = findViewById(R.id.etNome);
        etEmail = findViewById(R.id.etEmail);
        etSenha = findViewById(R.id.etSenha);
        etConfirmarSenha = findViewById(R.id.etConfirmarSenha);
        cbLGPD = findViewById(R.id.cbLGPD);
        btnCadastrar = findViewById(R.id.btnCadastrar);
        btnVoltar = findViewById(R.id.btnVoltar);

        usuarioDAO = new UsuarioDAO(this);
    }

    private void cadastrarUsuario() {
        String nome = etNome.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String senha = etSenha.getText().toString().trim();
        String confirmarSenha = etConfirmarSenha.getText().toString().trim();

        // Validações
        if (nome.isEmpty() || email.isEmpty() || senha.isEmpty() || confirmarSenha.isEmpty()) {
            Toast.makeText(this, "Preencha todos os campos", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            Toast.makeText(this, "Email inválido", Toast.LENGTH_SHORT).show();
            return;
        }

        if (senha.length() < 6) {
            Toast.makeText(this, "Senha deve ter no mínimo 6 caracteres", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!senha.equals(confirmarSenha)) {
            Toast.makeText(this, "As senhas não coincidem", Toast.LENGTH_SHORT).show();
            return;
        }

        // Verificar aceitação dos termos LGPD
        if (!cbLGPD.isChecked()) {
            Toast.makeText(this, "Você deve aceitar os termos da LGPD para continuar", Toast.LENGTH_LONG).show();
            return;
        }

        // Verificar se email já existe
        if (usuarioDAO.emailExiste(email)) {
            Toast.makeText(this, "Este email já está cadastrado", Toast.LENGTH_SHORT).show();
            return;
        }

        // Criar usuário
        Usuario usuario = new Usuario(nome, email, senha, "Usuario");
        long id = usuarioDAO.cadastrarUsuario(usuario);

        if (id > 0) {
            Toast.makeText(this, "Cadastro realizado com sucesso!", Toast.LENGTH_SHORT).show();
            finish();
        } else {
            Toast.makeText(this, "Erro ao cadastrar usuário", Toast.LENGTH_SHORT).show();
        }
    }
}
