package com.example.vrumvrum;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // 1. Criando as variáveis de controle com base nas suas regras
    boolean isLigado = false;
    boolean temCombustivel = false;
    int velocidade = 0;

    // 2. Declarando os componentes da tela
    TextView txtStatus, txtCombustivel, txtVelocidade;
    Button btnAbastecer, btnLigar, btnDesligar, btnAumentar, btnReduzir;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 3. Vinculando as variáveis aos IDs do XML
        txtStatus = findViewById(R.id.txtStatus);
        txtCombustivel = findViewById(R.id.txtCombustivel);
        txtVelocidade = findViewById(R.id.txtVelocidade);

        btnAbastecer = findViewById(R.id.btnAbastecer);
        btnLigar = findViewById(R.id.btnLigar);
        btnDesligar = findViewById(R.id.btnDesligar);
        btnAumentar = findViewById(R.id.btnAumentar);
        btnReduzir = findViewById(R.id.btnReduzir);

        // --- LÓGICA DOS BOTÕES ---

        // Ação: Abastecer Carro
        btnAbastecer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                temCombustivel = true;
                txtCombustivel.setText("Combustível: Cheio");
                Toast.makeText(MainActivity.this, "Carro abastecido!", Toast.LENGTH_SHORT).show();
            }
        });

        // Ação: Ligar o Carro
        // Regra: Só pode ligar se tiver combustível.
        btnLigar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (temCombustivel) {
                    isLigado = true;
                    txtStatus.setText("Carro: LIGADO");
                } else {
                    Toast.makeText(MainActivity.this, "Erro: Sem combustível! Abasteça primeiro.", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Ação: Aumentar Velocidade
        // Regra: Só aumenta se estiver ligado, com combustível e velocidade máxima de 150. Aumenta de 10 em 10.
        btnAumentar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (isLigado && temCombustivel) {
                    if (velocidade < 150) {
                        velocidade += 10;
                        atualizarVelocidadeNaTela();
                    } else {
                        Toast.makeText(MainActivity.this, "Velocidade máxima atingida (150 km/h)!", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(MainActivity.this, "Erro: O carro precisa estar LIGADO e com combustível!", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Ação: Reduzir Velocidade
        // Regra: Só reduz se a velocidade estiver acima de zero.
        btnReduzir.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (velocidade > 0) {
                    velocidade -= 10;
                    atualizarVelocidadeNaTela();
                } else {
                    Toast.makeText(MainActivity.this, "O carro já está totalmente parado!", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Ação: Desligar o Carro
        // Regra: Só desliga se estiver ligado E a velocidade for estritamente ZERO.
        btnDesligar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (isLigado) {
                    if (velocidade == 0) {
                        isLigado = false;
                        txtStatus.setText("Carro: DESLIGADO");
                    } else {
                        Toast.makeText(MainActivity.this, "Erro: Reduza a velocidade para 0 km/h antes de desligar!", Toast.LENGTH_LONG).show();
                    }
                }
            }
        });
    }

    // Função de apoio para evitar repetição de código ao atualizar o texto da velocidade
    private void atualizarVelocidadeNaTela() {
        txtVelocidade.setText("Velocidade: " + velocidade + " km/h");
    }
}