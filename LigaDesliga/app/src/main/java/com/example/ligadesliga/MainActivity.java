package com.example.ligadesliga;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Switch;
import android.widget.ToggleButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.ligadesliga.R;

public class MainActivity extends AppCompatActivity {
    ToggleButton situacao2;
    Switch situacao;
    RadioButton aberto, fechado;
    EditText resultado;
    String situacao3 = "Nada marcado"; //Criação da variavel para receber os dados do RadioButton

    @SuppressLint({"MissingInflatedId", "WrongViewCast"})
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //FindViewById
        situacao = findViewById(R.id.situacao);
        situacao2 = findViewById(R.id.situacao2);
        aberto = findViewById(R.id.aberto);
        fechado = findViewById(R.id.fechado);
        resultado = findViewById(R.id.resultado);
        resultado.setEnabled(false);

        //Função:
        atualizar_resultado();

        //ToggleButton evento da View:
        situacao.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(situacao.isChecked()==true){ //Verificar se ele está ativado
                    atualizar_resultado(); //Função
                }else if(situacao.isChecked()==false){//Verificar se ele está desativado
                    atualizar_resultado();//Função
                }
            }
        });

        //Switch envento da View
        situacao2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(situacao2.isChecked()==true){ //Verificar se ele está ativado
                    situacao2.setText("LIGADO"); //Alterar o texto da View para Ligado
                    atualizar_resultado(); //Função
                }else if(situacao2.isChecked()==false){//Verificar se ele está desativado
                    situacao2.setText("DESLIGADO"); //Alterar o texto da View para desligado
                    atualizar_resultado();//Função
                }
            }
        });

        //RadioButton Aberto e Fechado
        aberto.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                situacao3 = aberto.getText().toString(); // Passando os dados para a variavel criada
                atualizar_resultado(); // Função
            }
        });

        fechado.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                situacao3 = fechado.getText().toString(); // Passando os dados para a variavel criada
                atualizar_resultado();// Função
            }
        });

    }
    //Criando a função
    @SuppressLint("SetTextI18n")
    public void atualizar_resultado(){// Inicio da Função
        resultado.setText("Situação 1 = "+situacao.getText().toString()+"\n"
                +"Situação 2 = "+situacao2.getText().toString()+"\n"
                +"Situação 3 = "+situacao3);
    } //Fim da Função
}