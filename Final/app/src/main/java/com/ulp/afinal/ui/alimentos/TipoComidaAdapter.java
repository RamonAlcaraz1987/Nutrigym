package com.ulp.afinal.ui.alimentos;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.ulp.afinal.R;
import com.ulp.afinal.models.Comida;
import com.ulp.afinal.models.TipoComidaItem;

import java.util.List;

public class TipoComidaAdapter extends RecyclerView.Adapter<TipoComidaAdapter.ViewHolderTipo> {

    private List<TipoComidaItem> listaTipos;
    private Context context;
    private LayoutInflater layoutInflater;
    private ComidaAdapter.ComidaEliminadaListener listener;

    public TipoComidaAdapter(List<TipoComidaItem> listaTipos, Context context,
                             LayoutInflater layoutInflater,
                             ComidaAdapter.ComidaEliminadaListener listener) {
        this.listaTipos = listaTipos;
        this.context = context;
        this.layoutInflater = LayoutInflater.from(context);
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolderTipo onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = layoutInflater.inflate(R.layout.item_tipo_comida, parent, false);
        return new ViewHolderTipo(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolderTipo holder, int position) {
        TipoComidaItem tipo = listaTipos.get(position);
        holder.tvTipoComida.setText(tipo.getNombre());
        holder.tvCaloriasTipo.setText(tipo.getTotalCalorias() + " kcal");

        ComidaAdapter adapter = new ComidaAdapter(tipo.getComidas(), context, layoutInflater, listener);
        LinearLayoutManager llm = new LinearLayoutManager(context);
        holder.rvAlimentosTipo.setLayoutManager(llm);
        holder.rvAlimentosTipo.setAdapter(adapter);

        holder.btnAgregarComida.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Bundle bundle = new Bundle();
                bundle.putInt("idTipoComida", tipo.getIdTipoComida());
                bundle.putString("nombreTipo", tipo.getNombre());
                Navigation.findNavController((Activity) context, R.id.nav_host_fragment_content_main)
                        .navigate(R.id.action_nav_alimento_to_nav_agregar_comida, bundle);
            }
        });
    }

    @Override
    public int getItemCount() {
        return listaTipos.size();
    }

    public class ViewHolderTipo extends RecyclerView.ViewHolder {

        private TextView tvTipoComida;
        private TextView tvCaloriasTipo;
        private RecyclerView rvAlimentosTipo;
        private Button btnAgregarComida;

        public ViewHolderTipo(@NonNull View itemView) {
            super(itemView);
            tvTipoComida = itemView.findViewById(R.id.tvTipoComida);
            tvCaloriasTipo = itemView.findViewById(R.id.tvCaloriasTipo);
            rvAlimentosTipo = itemView.findViewById(R.id.rvAlimentosTipo);
            btnAgregarComida = itemView.findViewById(R.id.btnAgregarComida);
        }
    }
}