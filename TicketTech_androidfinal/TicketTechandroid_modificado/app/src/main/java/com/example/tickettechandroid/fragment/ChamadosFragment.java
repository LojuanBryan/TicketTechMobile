package com.example.tickettechandroid.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.tickettechandroid.R;
import com.example.tickettechandroid.adapter.ChamadoAdapter;
import com.example.tickettechandroid.helper.ChamadoDAO;
import com.example.tickettechandroid.helper.SessaoHelper;
import com.example.tickettechandroid.model.Chamado;
import java.util.List;

public class ChamadosFragment extends Fragment {

    private static final String ARG_STATUS = "status";

    private RecyclerView recyclerView;
    private TextView tvMensagemVazia;
    private ChamadoAdapter adapter;
    private ChamadoDAO chamadoDAO;
    private SessaoHelper sessao;
    private String status;

    public static ChamadosFragment newInstance(String status) {
        ChamadosFragment fragment = new ChamadosFragment();
        Bundle args = new Bundle();
        args.putString(ARG_STATUS, status);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            status = getArguments().getString(ARG_STATUS);
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_chamados, container, false);

        recyclerView = view.findViewById(R.id.recyclerViewChamados);
        tvMensagemVazia = view.findViewById(R.id.tvMensagemVazia);

        chamadoDAO = new ChamadoDAO(requireContext());
        sessao = new SessaoHelper(requireContext());

        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));

        carregarChamados();

        return view;
    }

    private void carregarChamados() {
        List<Chamado> lista = chamadoDAO.listarPorStatus(status);

        if (lista.isEmpty()) {
            recyclerView.setVisibility(View.GONE);
            tvMensagemVazia.setVisibility(View.VISIBLE);
            tvMensagemVazia.setText("Nenhum chamado " +
                    (status.equals("Em Andamento") ? "em andamento" : "resolvido"));
        } else {
            recyclerView.setVisibility(View.VISIBLE);
            tvMensagemVazia.setVisibility(View.GONE);

            adapter = new ChamadoAdapter(requireContext(), lista, new ChamadoAdapter.OnChamadoClickListener() {
                @Override
                public void onChamadoClick(Chamado chamado) {
                    // Abrir detalhes do chamado
                    Toast.makeText(requireContext(), "Chamado: " + chamado.getTitulo(), Toast.LENGTH_SHORT).show();
                }

                @Override
                public void onResolverClick(Chamado chamado) {
                    resolverChamado(chamado);
                }

                @Override
                public void onDeletarClick(Chamado chamado) {
                    deletarChamado(chamado);
                }
            }, sessao.isAdmin(), status.equals("Em Andamento"));

            recyclerView.setAdapter(adapter);
        }
    }

    private void resolverChamado(Chamado chamado) {
        new androidx.appcompat.app.AlertDialog.Builder(requireContext())
                .setTitle("Resolver Chamado")
                .setMessage("Marcar chamado \"" + chamado.getTitulo() + "\" como resolvido?")
                .setPositiveButton("Sim", (dialog, which) -> {
                    boolean sucesso = chamadoDAO.resolverChamado(chamado.getId());
                    if (sucesso) {
                        Toast.makeText(requireContext(), "Chamado resolvido!", Toast.LENGTH_SHORT).show();
                        carregarChamados();
                    } else {
                        Toast.makeText(requireContext(), "Erro ao resolver chamado", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Não", null)
                .show();
    }

    private void deletarChamado(Chamado chamado) {
        new androidx.appcompat.app.AlertDialog.Builder(requireContext())
                .setTitle("Confirmar exclusão")
                .setMessage("Deseja realmente excluir o chamado \"" + chamado.getTitulo() + "\"?")
                .setPositiveButton("Sim", (dialog, which) -> {
                    int result = chamadoDAO.deletar(chamado.getId());
                    if (result > 0) {
                        Toast.makeText(requireContext(), "Chamado excluído", Toast.LENGTH_SHORT).show();
                        carregarChamados();
                    } else {
                        Toast.makeText(requireContext(), "Erro ao excluir chamado", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Não", null)
                .show();
    }

    @Override
    public void onResume() {
        super.onResume();
        carregarChamados();
    }
}