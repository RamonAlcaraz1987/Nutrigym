package com.ulp.afinal.ui.perfil;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;

import com.ulp.afinal.R;
import com.ulp.afinal.databinding.FragmentPerfilBinding;
import com.ulp.afinal.models.Usuario;

public class PerfilFragment extends Fragment {

    private FragmentPerfilBinding binding;
    private PerfilFragmentViewModel viewModel;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentPerfilBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        viewModel = new ViewModelProvider(this, ViewModelProvider.AndroidViewModelFactory
                .getInstance(requireActivity().getApplication()))
                .get(PerfilFragmentViewModel.class);

        ArrayAdapter<String> adapterGenero = new ArrayAdapter<>(requireContext(),
                R.layout.spinner_item,
                new String[]{"Masculino", "Femenino"});
        adapterGenero.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.spinnerGenero.setAdapter(adapterGenero);

        ArrayAdapter<String> adapterNivel = new ArrayAdapter<>(requireContext(),
                R.layout.spinner_item,
                new String[]{"Sedentario", "Ligero", "Moderado", "Intenso", "Atleta"});
        adapterNivel.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.spinnerNivelActividad.setAdapter(adapterNivel);

        ArrayAdapter<String> adapterObjetivo = new ArrayAdapter<>(requireContext(),
                R.layout.spinner_item,
                new String[]{"Mantener", "Bajar", "Subir"});
        adapterObjetivo.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.spinnerObjetivo.setAdapter(adapterObjetivo);

        viewModel.getUsuario().observe(getViewLifecycleOwner(), new Observer<Usuario>() {
            @Override
            public void onChanged(Usuario usuario) {
                binding.etNombre.setText(usuario.getNombre());
                binding.etApellido.setText(usuario.getApellido());
                binding.etEdad.setText(String.valueOf(usuario.getEdad()));
                binding.etPeso.setText(String.valueOf(usuario.getIdPeso()));
                binding.etAltura.setText(String.valueOf(usuario.getAltura()));
                binding.spinnerGenero.setSelection(usuario.getIdGenero() - 1);
                binding.spinnerNivelActividad.setSelection(usuario.getIdNivelActividad() - 1);
                binding.spinnerObjetivo.setSelection(usuario.getIdObjetivo() - 1);
            }
        });

        viewModel.getResultado().observe(getViewLifecycleOwner(), new Observer<String>() {
            @Override
            public void onChanged(String resultado) {
                binding.tvResultado.setVisibility(View.VISIBLE);
                binding.tvResultado.setText(resultado);
            }
        });

        viewModel.getError().observe(getViewLifecycleOwner(), new Observer<String>() {
            @Override
            public void onChanged(String s) {
                Toast.makeText(requireContext(), s, Toast.LENGTH_SHORT).show();
            }
        });

        viewModel.getGuardadoExitoso().observe(getViewLifecycleOwner(), new Observer<Boolean>() {
            @Override
            public void onChanged(Boolean guardadoExitoso) {
                Navigation.findNavController(root).navigate(R.id.action_nav_perfil_to_nav_alimento);
            }
        });

        viewModel.getVisibilidadContrasena().observe(getViewLifecycleOwner(), new Observer<Integer>() {
            @Override
            public void onChanged(Integer visibilidad) {
                binding.etContrasena.setVisibility(visibilidad);
                binding.etContrasenaConfirmar.setVisibility(visibilidad);
            }
        });

        viewModel.getVisibilidadCancelar().observe(getViewLifecycleOwner(), new Observer<Integer>() {
            @Override
            public void onChanged(Integer visibilidad) {
                binding.btnCancelar.setVisibility(visibilidad);
            }
        });

        binding.btnCalcular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                viewModel.calcular(
                        binding.spinnerGenero.getSelectedItemPosition() + 1,
                        Integer.parseInt(binding.etEdad.getText().toString()),
                        Integer.parseInt(binding.etPeso.getText().toString()),
                        Integer.parseInt(binding.etAltura.getText().toString()),
                        binding.spinnerNivelActividad.getSelectedItemPosition() + 1,
                        binding.spinnerObjetivo.getSelectedItemPosition() + 1
                );
            }
        });

        binding.btnAceptar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                viewModel.guardar(
                        binding.etNombre.getText().toString(),
                        binding.etApellido.getText().toString(),
                        binding.etContrasena.getText().toString(),
                        binding.etContrasenaConfirmar.getText().toString(),
                        binding.spinnerGenero.getSelectedItemPosition() + 1,
                        Integer.parseInt(binding.etEdad.getText().toString()),
                        Integer.parseInt(binding.etPeso.getText().toString()),
                        Integer.parseInt(binding.etAltura.getText().toString()),
                        binding.spinnerNivelActividad.getSelectedItemPosition() + 1,
                        binding.spinnerObjetivo.getSelectedItemPosition() + 1
                );
            }
        });

        binding.btnCancelar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Navigation.findNavController(root).navigate(R.id.nav_alimento);
            }
        });

        viewModel.cargarUsuario();

        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}