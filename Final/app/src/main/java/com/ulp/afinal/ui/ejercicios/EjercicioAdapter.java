package com.ulp.afinal.ui.ejercicios;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.ulp.afinal.R;
import com.ulp.afinal.models.RegistroEjercicio;

import java.util.List;

public class EjercicioAdapter extends RecyclerView.Adapter<EjercicioAdapter.ViewHolderEjercicio> {

    private List<RegistroEjercicio> listaRegistros;
    private Context context;
    private LayoutInflater layoutInflater;
    private RegistroEliminadoListener listener;

    public interface RegistroEliminadoListener {
        void onRegistroEliminado(RegistroEjercicio registro);
    }

    public EjercicioAdapter(List<RegistroEjercicio> listaRegistros, Context context,
                            LayoutInflater layoutInflater, RegistroEliminadoListener listener) {
        this.listaRegistros = listaRegistros;
        this.context = context;
        this.layoutInflater = LayoutInflater.from(context);
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolderEjercicio onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = layoutInflater.inflate(R.layout.item_ejercicio, parent, false);
        return new ViewHolderEjercicio(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolderEjercicio holder, int position) {
        RegistroEjercicio registro = listaRegistros.get(position);
        holder.tvNombreEjercicio.setText(registro.getNombreEjercicio());
        holder.tvSeries.setText("Series: " + registro.getSeries());
        holder.tvRepeticiones.setText("Reps: " + registro.getRepeticiones());
        holder.tvPeso.setText("Peso: " + registro.getPeso() + "kg");
        holder.ivEjercicio.setImageResource(registro.getImagenResId(context));

        holder.itemView.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View view) {
                listener.onRegistroEliminado(registro);
                return true;
            }
        });
    }

    @Override
    public int getItemCount() {
        return listaRegistros.size();
    }

    public class ViewHolderEjercicio extends RecyclerView.ViewHolder {

        private ImageView ivEjercicio;
        private TextView tvNombreEjercicio;
        private TextView tvSeries;
        private TextView tvRepeticiones;
        private TextView tvPeso;

        public ViewHolderEjercicio(@NonNull View itemView) {
            super(itemView);
            ivEjercicio = itemView.findViewById(R.id.ivEjercicio);
            tvNombreEjercicio = itemView.findViewById(R.id.tvNombreEjercicio);
            tvSeries = itemView.findViewById(R.id.tvSeries);
            tvRepeticiones = itemView.findViewById(R.id.tvRepeticiones);
            tvPeso = itemView.findViewById(R.id.tvPeso);
        }
    }
}