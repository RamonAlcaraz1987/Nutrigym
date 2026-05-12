package com.ulp.afinal.ui.alimentos;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.ulp.afinal.R;
import com.ulp.afinal.models.Alimento;

import java.util.List;

public class AlimentoBusquedaAdapter extends RecyclerView.Adapter<AlimentoBusquedaAdapter.ViewHolderAlimento> {

    private List<Alimento> listaAlimentos;
    private Context context;
    private LayoutInflater layoutInflater;
    private AlimentoSeleccionadoListener listener;

    public interface AlimentoSeleccionadoListener {
        void onAlimentoSeleccionado(Alimento alimento);
    }

    public AlimentoBusquedaAdapter(List<Alimento> listaAlimentos, Context context,
                                   LayoutInflater layoutInflater, AlimentoSeleccionadoListener listener) {
        this.listaAlimentos = listaAlimentos;
        this.context = context;
        this.layoutInflater = LayoutInflater.from(context);
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolderAlimento onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = layoutInflater.inflate(R.layout.item_alimento_busqueda, parent, false);
        return new ViewHolderAlimento(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolderAlimento holder, int position) {
        Alimento alimento = listaAlimentos.get(position);
        holder.tvNombre.setText(alimento.getNombre());
        holder.tvCalorias.setText(alimento.getCalorias() + " kcal/100g");

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                listener.onAlimentoSeleccionado(alimento);
            }
        });
    }

    @Override
    public int getItemCount() {
        return listaAlimentos.size();
    }

    public class ViewHolderAlimento extends RecyclerView.ViewHolder {

        private TextView tvNombre;
        private TextView tvCalorias;

        public ViewHolderAlimento(@NonNull View itemView) {
            super(itemView);
            tvNombre = itemView.findViewById(R.id.tvNombreAlimentoBusqueda);
            tvCalorias = itemView.findViewById(R.id.tvCaloriasBusqueda);
        }
    }
}