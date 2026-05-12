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
import com.ulp.afinal.models.Ejercicio;

import java.util.List;

public class EjercicioBusquedaAdapter extends RecyclerView.Adapter<EjercicioBusquedaAdapter.ViewHolderEjercicio> {

    private List<Ejercicio> listaEjercicios;
    private Context context;
    private LayoutInflater layoutInflater;
    private EjercicioSeleccionadoListener listener;

    public interface EjercicioSeleccionadoListener {
        void onEjercicioSeleccionado(Ejercicio ejercicio);
    }

    public EjercicioBusquedaAdapter(List<Ejercicio> listaEjercicios, Context context,
                                    LayoutInflater layoutInflater,
                                    EjercicioSeleccionadoListener listener) {
        this.listaEjercicios = listaEjercicios;
        this.context = context;
        this.layoutInflater = LayoutInflater.from(context);
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolderEjercicio onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = layoutInflater.inflate(R.layout.item_ejercicio_busqueda, parent, false);
        return new ViewHolderEjercicio(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolderEjercicio holder, int position) {
        Ejercicio ejercicio = listaEjercicios.get(position);
        holder.tvNombre.setText(ejercicio.getNombre());
        holder.ivEjercicio.setImageResource(ejercicio.getImagenResId(context));

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                listener.onEjercicioSeleccionado(ejercicio);
            }
        });
    }

    @Override
    public int getItemCount() {
        return listaEjercicios.size();
    }

    public class ViewHolderEjercicio extends RecyclerView.ViewHolder {

        private ImageView ivEjercicio;
        private TextView tvNombre;

        public ViewHolderEjercicio(@NonNull View itemView) {
            super(itemView);
            ivEjercicio = itemView.findViewById(R.id.ivEjercicioBusqueda);
            tvNombre = itemView.findViewById(R.id.tvNombreEjercicioBusqueda);
        }
    }
}