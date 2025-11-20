package com.example.tickettechandroid.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import com.example.tickettechandroid.R;
import com.example.tickettechandroid.helper.SessaoHelper;
import com.example.tickettechandroid.helper.ChamadoDAO;

public class HomeActivity extends AppCompatActivity {

    private TextView tvBemVindo, tvTotalChamados;
    private CardView cardVerChamados, cardNovoChamado;
    private SessaoHelper sessao;
    private ChamadoDAO chamadoDAO;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        inicializarComponentes();
        verificarSessao();
        carregarDados();
        configurarCliques();
    }

    private void inicializarComponentes() {
        tvBemVindo = findViewById(R.id.tvBemVindo);
        tvTotalChamados = findViewById(R.id.tvTotalChamados);
        cardVerChamados = findViewById(R.id.cardVerChamados);
        cardNovoChamado = findViewById(R.id.cardNovoChamado);

        sessao = new SessaoHelper(this);
        chamadoDAO = new ChamadoDAO(this);
    }

    private void verificarSessao() {
        if (!sessao.isLoggedIn()) {
            Intent intent = new Intent(this, LoginActivity.class);
            startActivity(intent);
            finish();
            return;
        }
    }

    private void carregarDados() {
        tvBemVindo.setText("Olá, " + sessao.getUsuarioNome() + "!");

        int totalChamados = chamadoDAO.listarPorUsuario(sessao.getUsuarioId()).size();
        tvTotalChamados.setText(totalChamados + " chamados");
    }

    private void configurarCliques() {
        cardVerChamados.setOnClickListener(v -> {
            Intent intent = new Intent(this, ChamadosActivity.class);
            startActivity(intent);
        });

        cardNovoChamado.setOnClickListener(v -> {
            Intent intent = new Intent(this, CadastroChamadoActivity.class);
            startActivity(intent);
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_home, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.menu_logout) {
            sessao.removerSessao();
            Intent intent = new Intent(this, LoginActivity.class);
            startActivity(intent);
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    protected void onResume() {
        super.onResume();
        carregarDados(); // Atualizar dados ao voltar para a tela
    }
}
