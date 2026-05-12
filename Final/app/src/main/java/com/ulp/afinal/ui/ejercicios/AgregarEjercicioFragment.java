package com.ulp.afinal.ui.ejercicios;
import com.ulp.afinal.ui.ejercicios.EjercicioBusquedaAdapter;
import com.ulp.afinal.models.Ejercicio;
import java.util.List;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SeekBar;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.ulp.afinal.R;
import com.ulp.afinal.databinding.FragmentAgregarEjercicioBinding;
import com.ulp.afinal.models.Ejercicio;

import java.util.List;

public class AgregarEjercicioFragment extends Fragment {

    private FragmentAgregarEjercicioBinding binding;
    private AgregarEjercicioFragmentViewModel viewModel;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentAgregarEjercicioBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        viewModel = new ViewModelProvider(this, ViewModelProvider.AndroidViewModelFactory
                .getInstance(requireActivity().getApplication()))
                .get(AgregarEjercicioFragmentViewModel.class);

        viewModel.getEjercicios().observe(getViewLifecycleOwner(), new Observer<List<Ejercicio>>() {
            @Override
            public void onChanged(List<Ejercicio> ejercicios) {
                EjercicioBusquedaAdapter adapter = new EjercicioBusquedaAdapter(
                        ejercicios, getContext(), getLayoutInflater(),
                        ejercicio -> viewModel.seleccionarEjercicio(ejercicio));
                LinearLayoutManager llm = new LinearLayoutManager(getContext());
                binding.rvResultadosEjercicio.setLayoutManager(llm);
                binding.rvResultadosEjercicio.setAdapter(adapter);
            }
        });

        viewModel.getEjercicioSeleccionado().observe(getViewLifecycleOwner(), new Observer<Ejercicio>() {
            @Override
            public void onChanged(Ejercicio ejercicio) {
                binding.tvEjercicioSeleccionado.setVisibility(View.VISIBLE);
                binding.tvEjercicioSeleccionado.setText("Seleccionado: " + ejercicio.getNombre());
                binding.etBuscarEjercicio.setText(ejercicio.getNombre());
            }
        });

        viewModel.getTextoPeso().observe(getViewLifecycleOwner(), new Observer<String>() {
            @Override
            public void onChanged(String texto) {
                binding.tvPesoSeleccionado.setText(texto);
            }
        });

        viewModel.getAgregadoExitoso().observe(getViewLifecycleOwner(), new Observer<Boolean>() {
            @Override
            public void onChanged(Boolean exitoso) {
                Navigation.findNavController(root).navigate(R.id.nav_ejercicio);
            }
        });

        viewModel.getError().observe(getViewLifecycleOwner(), new Observer<String>() {
            @Override
            public void onChanged(String s) {
                Toast.makeText(requireContext(), s, Toast.LENGTH_SHORT).show();
            }
        });

        binding.etBuscarEjercicio.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                viewModel.buscarEjercicios(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        binding.seekBarPeso.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                viewModel.actualizarPeso(progress);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });

        binding.btnAgregar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                viewModel.agregarRegistro(
                        binding.etSeries.getText().toString(),
                        binding.etRepeticiones.getText().toString(),
                        binding.seekBarPeso.getProgress()
                );
            }
        });

        viewModel.buscarEjercicios("");

        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}