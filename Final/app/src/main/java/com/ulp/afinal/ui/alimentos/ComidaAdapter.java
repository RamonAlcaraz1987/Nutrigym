package com.ulp.afinal.ui.alimentos;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.ulp.afinal.R;
import com.ulp.afinal.models.Comida;

import java.util.List;

public class ComidaAdapter extends RecyclerView.Adapter<ComidaAdapter.ViewHolderComida> {

    private List<Comida> listaComidas;
    private Context context;
    private LayoutInflater layoutInflater;
    private ComidaEliminadaListener listener;

    public interface ComidaEliminadaListener {
        void onComidaEliminada(Comida comida);
    }

    public ComidaAdapter(List<Comida> listaComidas, Context context,
                         LayoutInflater layoutInflater, ComidaEliminadaListener listener) {
        this.listaComidas = listaComidas;
        this.context = context;
        this.layoutInflater = LayoutInflater.from(context);
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolderComida onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = layoutInflater.inflate(R.layout.item_comida, parent, false);
        return new ViewHolderComida(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolderComida holder, int position) {
        Comida comida = listaComidas.get(position);
        holder.tvNombreAlimento.setText(comida.getNombreAlimento());
        holder.tvGramos.setText(comida.getCantidadGramos() + "g");
        holder.tvCalorias.setText(comida.getCaloriasCalculadas() + " kcal");
        holder.tvProteinas.setText("P: " + comida.getProteinasCalculadas() + "g");
        holder.tvGrasas.setText("G: " + comida.getGrasasCalculadas() + "g");
        holder.tvCarbohidratos.setText("C: " + comida.getCarbohidratosCalculados() + "g");

        holder.itemView.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View view) {
                listener.onComidaEliminada(comida);
                return true;
            }
        });
    }

    @Override
    public int getItemCount() {
        return listaComidas.size();
    }

    public class ViewHolderComida extends RecyclerView.ViewHolder {

        private TextView tvNombreAlimento;
        private TextView tvGramos;
        private TextView tvCalorias;
        private TextView tvProteinas;
        private TextView tvGrasas;
        private TextView tvCarbohidratos;

        public ViewHolderComida(@NonNull View itemView) {
            super(itemView);
            tvNombreAlimento = itemView.findViewById(R.id.tvNombreAlimento);
            tvGramos = itemView.findViewById(R.id.tvGramos);
            tvCalorias = itemView.findViewById(R.id.tvCalorias);
            tvProteinas = itemView.findViewById(R.id.tvProteinas);
            tvGrasas = itemView.findViewById(R.id.tvGrasas);
            tvCarbohidratos = itemView.findViewById(R.id.tvCarbohidratos);
        }
    }
}