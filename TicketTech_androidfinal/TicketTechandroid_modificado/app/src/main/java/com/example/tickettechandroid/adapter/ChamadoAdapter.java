package com.example.tickettechandroid.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.example.tickettechandroid.R;
import com.example.tickettechandroid.model.Chamado;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class ChamadoAdapter extends RecyclerView.Adapter<ChamadoAdapter.ChamadoViewHolder> {

    private Context context;
    private List<Chamado> listaChamados;
    private OnChamadoClickListener listener;
    private boolean isAdmin;
    private boolean mostrarBotaoResolver;
    private SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
    private SimpleDateFormat outputFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault());

    public interface OnChamadoClickListener {
        void onChamadoClick(Chamado chamado);
        void onResolverClick(Chamado chamado);
        void onDeletarClick(Chamado chamado);
    }

    public ChamadoAdapter(Context context, List<Chamado> listaChamados,
                          OnChamadoClickListener listener, boolean isAdmin, boolean mostrarBotaoResolver) {
        this.context = context;
        this.listaChamados = listaChamados;
        this.listener = listener;
        this.isAdmin = isAdmin;
        this.mostrarBotaoResolver = mostrarBotaoResolver;
    }

    @NonNull
    @Override
    public ChamadoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_chamado, parent, false);
        return new ChamadoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ChamadoViewHolder holder, int position) {
        Chamado chamado = listaChamados.get(position);

        holder.tvTitulo.setText(chamado.getTitulo());
        holder.tvDescricao.setText(chamado.getDescricao());
        holder.tvUsuario.setText("Usuário: " + chamado.getNomeUsuario());
        holder.tvPrioridade.setText("Prioridade: " + chamado.getPrioridade());

        // Colorir prioridade
        switch (chamado.getPrioridade()) {
            case "Alta":
                holder.tvPrioridade.setTextColor(context.getResources().getColor(android.R.color.holo_red_dark));
                break;
            case "Média":
                holder.tvPrioridade.setTextColor(context.getResources().getColor(android.R.color.holo_orange_dark));
                break;
            case "Baixa":
                holder.tvPrioridade.setTextColor(context.getResources().getColor(android.R.color.holo_green_dark));
                break;
        }

        try {
            Date data = inputFormat.parse(chamado.getDataCriacao());
            holder.tvData.setText("Criado em: " + outputFormat.format(data));
        } catch (ParseException e) {
            holder.tvData.setText("Criado em: " + chamado.getDataCriacao());
        }

        holder.tvStatus.setText("Status: " + chamado.getStatus());

        // Botão resolver (apenas para chamados em andamento)
        if (mostrarBotaoResolver && isAdmin) {
            holder.btnResolver.setVisibility(View.VISIBLE);
            holder.btnResolver.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onResolverClick(chamado);
                }
            });
        } else {
            holder.btnResolver.setVisibility(View.GONE);
        }

        // Botão deletar (apenas admin)
        if (isAdmin) {
            holder.btnDeletar.setVisibility(View.VISIBLE);
            holder.btnDeletar.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onDeletarClick(chamado);
                }
            });
        } else {
            holder.btnDeletar.setVisibility(View.GONE);
        }

        holder.cardView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onChamadoClick(chamado);
            }
        });
    }

    @Override
    public int getItemCount() {
        return listaChamados.size();
    }

    static class ChamadoViewHolder extends RecyclerView.ViewHolder {
        CardView cardView;
        TextView tvTitulo, tvDescricao, tvUsuario, tvPrioridade, tvData, tvStatus;
        Button btnResolver;
        ImageButton btnDeletar;

        public ChamadoViewHolder(@NonNull View itemView) {
            super(itemView);
            cardView = itemView.findViewById(R.id.cardViewChamado);
            tvTitulo = itemView.findViewById(R.id.tvTituloChamado);
            tvDescricao = itemView.findViewById(R.id.tvDescricaoChamado);
            tvUsuario = itemView.findViewById(R.id.tvUsuarioChamado);
            tvPrioridade = itemView.findViewById(R.id.tvPrioridadeChamado);
            tvData = itemView.findViewById(R.id.tvDataChamado);
            tvStatus = itemView.findViewById(R.id.tvStatusChamado);
            btnResolver = itemView.findViewById(R.id.btnResolver);
            btnDeletar = itemView.findViewById(R.id.btnDeletarChamado);
        }
    }
}