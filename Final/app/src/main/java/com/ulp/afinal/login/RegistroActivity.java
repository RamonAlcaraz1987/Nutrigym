package com.ulp.afinal.login;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import com.ulp.afinal.R;
import com.ulp.afinal.databinding.ActivityRegistroBinding;

public class RegistroActivity extends AppCompatActivity {

    private ActivityRegistroBinding binding;
    private RegistroActivityViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityRegistroBinding.inflate(getLayoutInflater());
        viewModel = new ViewModelProvider(this, ViewModelProvider.AndroidViewModelFactory
                .getInstance(getApplication())).get(RegistroActivityViewModel.class);
        setContentView(binding.getRoot());

        ArrayAdapter<String> adapterGenero = new ArrayAdapter<>(this,
                R.layout.spinner_item,
                new String[]{"Masculino", "Femenino"});
        adapterGenero.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.spinnerGenero.setAdapter(adapterGenero);

        ArrayAdapter<String> adapterNivel = new ArrayAdapter<>(this,
                R.layout.spinner_item,
                new String[]{"Sedentario", "Ligero", "Moderado", "Intenso", "Atleta"});
        adapterNivel.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.spinnerNivelActividad.setAdapter(adapterNivel);

        ArrayAdapter<String> adapterObjetivo = new ArrayAdapter<>(this,
                R.layout.spinner_item,
                new String[]{"Mantener", "Bajar", "Subir"});
        adapterObjetivo.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.spinnerObjetivo.setAdapter(adapterObjetivo);

        binding.btnCalcular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (binding.etEdad.getText().toString().isEmpty() ||
                        binding.etPeso.getText().toString().isEmpty() ||
                        binding.etAltura.getText().toString().isEmpty()) {
                    Toast.makeText(RegistroActivity.this, "Completá edad, peso y altura para calcular", Toast.LENGTH_SHORT).show();
                    return;
                }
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

        binding.btnRegistrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                viewModel.registrar(
                        binding.etNombreUsuario.getText().toString(),
                        binding.etContrasena.getText().toString(),
                        binding.etContrasenaConfirmar.getText().toString(),
                        binding.etNombre.getText().toString(),
                        binding.etApellido.getText().toString(),
                        binding.spinnerGenero.getSelectedItemPosition() + 1,
                        Integer.parseInt(binding.etEdad.getText().toString().isEmpty() ? "0" : binding.etEdad.getText().toString()),
                        Integer.parseInt(binding.etPeso.getText().toString().isEmpty() ? "0" : binding.etPeso.getText().toString()),
                        Integer.parseInt(binding.etAltura.getText().toString().isEmpty() ? "0" : binding.etAltura.getText().toString()),
                        binding.spinnerNivelActividad.getSelectedItemPosition() + 1,
                        binding.spinnerObjetivo.getSelectedItemPosition() + 1
                );
            }
        });

        viewModel.getResultado().observe(this, new Observer<String>() {
            @Override
            public void onChanged(String resultado) {
                binding.tvResultado.setVisibility(View.VISIBLE);
                binding.tvResultado.setText(resultado);
            }
        });

        viewModel.getError().observe(this, new Observer<String>() {
            @Override
            public void onChanged(String s) {
                Toast.makeText(RegistroActivity.this, s, Toast.LENGTH_SHORT).show();
            }
        });
    }
}