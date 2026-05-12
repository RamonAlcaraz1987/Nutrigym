package com.ulp.afinal.ui.ejercicios;

import android.app.DatePickerDialog;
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
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.ulp.afinal.R;
import com.ulp.afinal.databinding.FragmentEjercicioBinding;
import com.ulp.afinal.models.RegistroEjercicio;

import java.util.Calendar;
import java.util.List;

public class EjercicioFragment extends Fragment {

    private FragmentEjercicioBinding binding;
    private EjercicioFragmentViewModel viewModel;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        viewModel = new ViewModelProvider(this, ViewModelProvider.AndroidViewModelFactory
                .getInstance(requireActivity().getApplication()))
                .get(EjercicioFragmentViewModel.class);
    }

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentEjercicioBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        viewModel.getFecha().observe(getViewLifecycleOwner(), new Observer<String>() {
            @Override
            public void onChanged(String fecha) {
                binding.tvFecha.setText(fecha);
            }
        });

        viewModel.getRegistros().observe(getViewLifecycleOwner(), new Observer<List<RegistroEjercicio>>() {
            @Override
            public void onChanged(List<RegistroEjercicio> registros) {
                EjercicioAdapter adapter = new EjercicioAdapter(registros, getContext(),
                        getLayoutInflater(), registro -> viewModel.pedirConfirmacionEliminar(registro));
                LinearLayoutManager llm = new LinearLayoutManager(getContext());
                binding.rvEjercicios.setLayoutManager(llm);
                binding.rvEjercicios.setAdapter(adapter);
            }
        });

        viewModel.getConfirmarEliminar().observe(getViewLifecycleOwner(), new Observer<RegistroEjercicio>() {
            @Override
            public void onChanged(RegistroEjercicio registro) {
                new AlertDialog.Builder(requireContext())
                        .setTitle("Eliminar")
                        .setMessage("¿Eliminar " + (registro.getEjercicio() != null ?
                                registro.getEjercicio().getNombre() : "este ejercicio") + "?")
                        .setPositiveButton("Sí", (dialog, which) -> {
                            viewModel.eliminarRegistro(registro.getIdRegistro());
                        })
                        .setNegativeButton("No", null)
                        .show();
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

        binding.btnCalendario.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Calendar cal = Calendar.getInstance();
                DatePickerDialog dialog = new DatePickerDialog(requireContext(),
                        (datePicker, year, month, day) -> viewModel.cambiarFecha(year, month, day),
                        cal.get(Calendar.YEAR),
                        cal.get(Calendar.MONTH),
                        cal.get(Calendar.DAY_OF_MONTH));
                dialog.show();
            }
        });

        binding.btnAgregarEjercicio.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Navigation.findNavController(view)
                        .navigate(R.id.action_nav_ejercicio_to_nav_agregar_ejercicio);
            }
        });

        return root;
    }

    @Override
    public void onResume() {
        super.onResume();
        viewModel.cargarRegistros();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}