package com.fernandocaluma.sorteadorteam;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.fernandocaluma.sorteadorteam.databinding.ActivityMainBinding;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        binding.btnSortear.setOnClickListener( view ->
                sortearEquipas()
        );

    }

    private void sortearEquipas() {

        String jogadores = binding.editJogadores.getText().toString().trim();
        String qtdEquipas = binding.editQtdEquipas.getText().toString().trim();

        boolean resultadoValidacao = validarCampos(jogadores, qtdEquipas);

    }

    private boolean validarCampos(String nomes, String qtdEquipas){

        binding.textInputJogadores.setError(null);
        binding.textInputQtdEquipas.setError(null);

        if(nomes.isEmpty()){
            binding.textInputJogadores.setError("Digite os nomes dos jogadores");
            return false;
        }else if(qtdEquipas.isEmpty()){
            binding.textInputQtdEquipas.setError("Digite a quantidade de equipas");
            return false;
        }else if(Integer.parseInt(qtdEquipas) < 2){
            binding.textInputQtdEquipas.setError("Digite uma quantidade maior");
            return false;
        }

        return true;

    }

}