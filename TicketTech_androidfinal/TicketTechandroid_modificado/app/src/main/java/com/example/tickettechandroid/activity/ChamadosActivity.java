package com.example.tickettechandroid.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;
import com.example.tickettechandroid.R;
import com.example.tickettechandroid.adapter.ChamadosViewPagerAdapter;
import com.example.tickettechandroid.helper.SessaoHelper;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

public class ChamadosActivity extends AppCompatActivity {

    private TabLayout tabLayout;
    private ViewPager2 viewPager;
    private FloatingActionButton fabNovoChamado;
    private SessaoHelper sessao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chamados);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Chamados");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        inicializarComponentes();
        configurarTabs();

        fabNovoChamado.setOnClickListener(v -> abrirNovoChamado());
    }

    private void inicializarComponentes() {
        tabLayout = findViewById(R.id.tabLayout);
        viewPager = findViewById(R.id.viewPager);
        fabNovoChamado = findViewById(R.id.fabNovoChamado);
        sessao = new SessaoHelper(this);
    }

    private void configurarTabs() {
        ChamadosViewPagerAdapter adapter = new ChamadosViewPagerAdapter(this);
        viewPager.setAdapter(adapter);

        new TabLayoutMediator(tabLayout, viewPager,
                (tab, position) -> {
                    switch (position) {
                        case 0:
                            tab.setText("Em Andamento");
                            break;
                        case 1:
                            tab.setText("Resolvidos");
                            break;
                    }
                }
        ).attach();
    }

    private void abrirNovoChamado() {
        Intent intent = new Intent(this, CadastroChamadoActivity.class);
        startActivity(intent);
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Recarregar dados ao voltar
        if (viewPager.getAdapter() != null) {
            viewPager.getAdapter().notifyDataSetChanged();
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}