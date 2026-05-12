package com.ulp.afinal.ui.alimentos;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.ulp.afinal.R;
import com.ulp.afinal.databinding.FragmentAgregarComidaBinding;
import com.ulp.afinal.models.Alimento;

import java.util.List;

public class AgregarComidaFragment extends Fragment {

    private FragmentAgregarComidaBinding binding;
    private AgregarComidaFragmentViewModel viewModel;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentAgregarComidaBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        viewModel = new ViewModelProvider(this, ViewModelProvider.AndroidViewModelFactory
                .getInstance(requireActivity().getApplication()))
                .get(AgregarComidaFragmentViewModel.class);

        if (getArguments() != null) {
            viewModel.recibirArgumentos(
                    getArguments().getInt("idTipoComida"),
                    getArguments().getString("nombreTipo")
            );
        }

        viewModel.getNombreTipo().observe(getViewLifecycleOwner(), new Observer<String>() {
            @Override
            public void onChanged(String nombre) {
                binding.tvTipoComida.setText(nombre);
            }
        });

        viewModel.getAlimentos().observe(getViewLifecycleOwner(), new Observer<List<Alimento>>() {
            @Override
            public void onChanged(List<Alimento> alimentos) {
                AlimentoBusquedaAdapter adapter = new AlimentoBusquedaAdapter(
                        alimentos, getContext(), getLayoutInflater(),
                        alimento -> viewModel.seleccionarAlimento(alimento));
                LinearLayoutManager llm = new LinearLayoutManager(getContext());
                binding.rvResultados.setLayoutManager(llm);
                binding.rvResultados.setAdapter(adapter);
            }
        });

        viewModel.getAlimentoSeleccionado().observe(getViewLifecycleOwner(), new Observer<Alimento>() {
            @Override
            public void onChanged(Alimento alimento) {
                binding.etBuscarAlimento.setText(alimento.getNombre());
            }
        });

        viewModel.getInfoAlimento().observe(getViewLifecycleOwner(), new Observer<String>() {
            @Override
            public void onChanged(String info) {
                binding.tvInfoAlimento.setVisibility(View.VISIBLE);
                binding.tvInfoAlimento.setText(info);
            }
        });

        viewModel.getAgregadoExitoso().observe(getViewLifecycleOwner(), new Observer<Boolean>() {
            @Override
            public void onChanged(Boolean exitoso) {
                Navigation.findNavController(root).navigate(R.id.nav_alimento);
            }
        });

        viewModel.getError().observe(getViewLifecycleOwner(), new Observer<String>() {
            @Override
            public void onChanged(String s) {
                Toast.makeText(requireContext(), s, Toast.LENGTH_SHORT).show();
            }
        });

        binding.etBuscarAlimento.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                viewModel.buscarAlimentos(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        binding.etGramos.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                viewModel.calcularInfo(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        binding.btnAgregar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                viewModel.agregarComida(binding.etGramos.getText().toString());
            }
        });

        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}