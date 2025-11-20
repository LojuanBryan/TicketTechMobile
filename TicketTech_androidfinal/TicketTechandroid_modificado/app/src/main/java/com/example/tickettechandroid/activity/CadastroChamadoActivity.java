package com.example.tickettechandroid.activity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.tickettechandroid.R;
import com.example.tickettechandroid.helper.ChamadoDAO;
import com.example.tickettechandroid.helper.SessaoHelper;
import com.example.tickettechandroid.model.Chamado;

public class CadastroChamadoActivity extends AppCompatActivity {

    private EditText etTitulo, etDescricao;
    private RadioGroup rgPrioridade;
    private RadioButton rbBaixa, rbMedia, rbAlta;
    private Button btnCriar, btnCancelar;
    private ChamadoDAO chamadoDAO;
    private SessaoHelper sessao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cadastro_chamado);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Novo Chamado");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        inicializarComponentes();

        btnCriar.setOnClickListener(v -> criarChamado());
        btnCancelar.setOnClickListener(v -> finish());
    }

    private void inicializarComponentes() {
        etTitulo = findViewById(R.id.etTituloChamado);
        etDescricao = findViewById(R.id.etDescricaoChamado);
        rgPrioridade = findViewById(R.id.rgPrioridade);
        rbBaixa = findViewById(R.id.rbBaixa);
        rbMedia = findViewById(R.id.rbMedia);
        rbAlta = findViewById(R.id.rbAlta);
        btnCriar = findViewById(R.id.btnCriarChamado);
        btnCancelar = findViewById(R.id.btnCancelarChamado);

        chamadoDAO = new ChamadoDAO(this);
        sessao = new SessaoHelper(this);
    }

    private void criarChamado() {
        String titulo = etTitulo.getText().toString().trim();
        String descricao = etDescricao.getText().toString().trim();

        if (titulo.isEmpty() || descricao.isEmpty()) {
            Toast.makeText(this, "Preencha todos os campos obrigatórios", Toast.LENGTH_SHORT).show();
            return;
        }

        String prioridade = "Média";
        int selectedId = rgPrioridade.getCheckedRadioButtonId();
        if (selectedId == R.id.rbBaixa) {
            prioridade = "Baixa";
        } else if (selectedId == R.id.rbAlta) {
            prioridade = "Alta";
        }

        Chamado chamado = new Chamado(titulo, descricao, sessao.getUsuarioId(), "Em Andamento", prioridade);
        long id = chamadoDAO.inserir(chamado);

        if (id > 0) {
            Toast.makeText(this, "Chamado criado com sucesso!", Toast.LENGTH_SHORT).show();
            finish();
        } else {
            Toast.makeText(this, "Erro ao criar chamado", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}