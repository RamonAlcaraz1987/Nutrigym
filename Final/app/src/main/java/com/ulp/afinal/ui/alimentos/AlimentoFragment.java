package com.ulp.afinal.ui.alimentos;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.ulp.afinal.databinding.FragmentAlimentoBinding;
import com.ulp.afinal.models.Comida;
import com.ulp.afinal.models.HistorialPeso;
import com.ulp.afinal.models.TipoComidaItem;
import com.ulp.afinal.models.Usuario;
import java.text.SimpleDateFormat;
import java.util.Locale;

import java.util.ArrayList;
import java.util.List;

public class AlimentoFragment extends Fragment {

    private FragmentAlimentoBinding binding;
    private AlimentoFragmentViewModel viewModel;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        viewModel = new ViewModelProvider(this, ViewModelProvider.AndroidViewModelFactory
                .getInstance(requireActivity().getApplication()))
                .get(AlimentoFragmentViewModel.class);
    }

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentAlimentoBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        viewModel.getFecha().observe(getViewLifecycleOwner(), new Observer<String>() {
            @Override
            public void onChanged(String fecha) {
                binding.tvFecha.setText(fecha);
            }
        });

        viewModel.getUsuario().observe(getViewLifecycleOwner(), new Observer<Usuario>() {
            @Override
            public void onChanged(Usuario usuario) {
                binding.tvCaloriasMeta.setText("Meta: " + usuario.getCaloriasDiarias() + " kcal");
            }
        });

        viewModel.getTotalCalorias().observe(getViewLifecycleOwner(), new Observer<Integer>() {
            @Override
            public void onChanged(Integer total) {
                binding.tvCaloriasConsumidas.setText(String.valueOf(total));
            }
        });

        viewModel.getTotalProteinas().observe(getViewLifecycleOwner(), new Observer<Integer>() {
            @Override
            public void onChanged(Integer total) {
                binding.tvProteinas.setText("Proteínas: " + total + "g");
            }
        });

        viewModel.getTotalCarbohidratos().observe(getViewLifecycleOwner(), new Observer<Integer>() {
            @Override
            public void onChanged(Integer total) {
                binding.tvCarbohidratos.setText("Carbohidratos: " + total + "g");
            }
        });

        viewModel.getTotalGrasas().observe(getViewLifecycleOwner(), new Observer<Integer>() {
            @Override
            public void onChanged(Integer total) {
                binding.tvGrasas.setText("Grasas: " + total + "g");
            }
        });

        viewModel.getColorCalorias().observe(getViewLifecycleOwner(), new Observer<Integer>() {
            @Override
            public void onChanged(Integer color) {
                binding.tvCaloriasConsumidas.setTextColor(color);
            }
        });

        viewModel.getTipos().observe(getViewLifecycleOwner(), new Observer<List<TipoComidaItem>>() {
            @Override
            public void onChanged(List<TipoComidaItem> tipos) {
                TipoComidaAdapter adapter = new TipoComidaAdapter(tipos, getContext(), getLayoutInflater(),
                        comida -> viewModel.pedirConfirmacionEliminar(comida));
                LinearLayoutManager llm = new LinearLayoutManager(getContext());
                binding.rvComidas.setLayoutManager(llm);
                binding.rvComidas.setAdapter(adapter);
            }
        });

        viewModel.getConfirmarEliminar().observe(getViewLifecycleOwner(), new Observer<Comida>() {
            @Override
            public void onChanged(Comida comida) {
                new AlertDialog.Builder(requireContext())
                        .setTitle("Eliminar")
                        .setMessage("¿Eliminar " + comida.getNombreAlimento() + "?")
                        .setPositiveButton("Sí", (dialog, which) -> {
                            viewModel.eliminarComida(comida.getIdComida());
                        })
                        .setNegativeButton("No", null)
                        .show();
            }
        });

        viewModel.getHistorialPeso().observe(getViewLifecycleOwner(), new Observer<List<HistorialPeso>>() {
            @Override
            public void onChanged(List<HistorialPeso> historial) {
                List<Entry> entradas = new ArrayList<>();
                for (int i = 0; i < historial.size(); i++) {
                    HistorialPeso h = historial.get(historial.size() - 1 - i);
                    entradas.add(new Entry(i, h.getPeso()));
                }
                LineDataSet dataSet = new LineDataSet(entradas, "");
                dataSet.setColor(android.graphics.Color.BLUE);
                dataSet.setValueTextColor(android.graphics.Color.BLACK);
                dataSet.setCircleColor(android.graphics.Color.BLUE);
                dataSet.setLineWidth(2f);
                dataSet.setValueTextSize(10f);

                LineData lineData = new LineData(dataSet);
                binding.lineChart.setData(lineData);
                binding.lineChart.getDescription().setEnabled(false);
                binding.lineChart.getLegend().setEnabled(false);
                binding.lineChart.getXAxis().setEnabled(false);
                binding.lineChart.getAxisRight().setEnabled(false);
                binding.lineChart.getAxisLeft().setGranularity(1f);
                binding.lineChart.getAxisLeft().setTextSize(12f);
                binding.lineChart.invalidate();
            }
        });

        viewModel.getError().observe(getViewLifecycleOwner(), new Observer<String>() {
            @Override
            public void onChanged(String s) {
                Toast.makeText(requireContext(), s, Toast.LENGTH_SHORT).show();
            }
        });

        binding.btnDiaAnterior.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                viewModel.diaAnterior();
            }
        });

        binding.btnDiaSiguiente.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                viewModel.diaSiguiente();
            }
        });

        viewModel.cargarUsuario();
        viewModel.cargarHistorialPeso();

        return root;
    }

    @Override
    public void onResume() {
        super.onResume();
        viewModel.cargarComidas();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}