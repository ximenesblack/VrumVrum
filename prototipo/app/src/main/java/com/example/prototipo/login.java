package com.example.prototipo;

import static android.app.ProgressDialog.show;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class login extends AppCompatActivity {
    EditText txtNome,pswSenha;
    Button btnLogin;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        txtNome = findViewById(R.id.txtNome);
        pswSenha = findViewById(R.id.pswSenha);
        btnLogin = findViewById(R.id.btnLogin);

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nome = txtNome.getText().toString();
                String senha = pswSenha.getText().toString();


                if (nome.equals("Italo Ximenes Melo") && senha.equals("Melo@18143")) {
                    // Se o nome E a senha estiverem corretos, faz a troca de tela
                    Intent telaApp = new Intent(login.this, MainActivity.class);
                    startActivity(telaApp);
                    finish();
                } else {
                    // Se estiverem incorretos, exibe uma mensagem de erro na tela
                    Toast.makeText(login.this, "Usuário ou senha incorretos.", Toast.LENGTH_SHORT).show();

                    // Opcional: Limpar o campo de senha após errar
                    // pswSenha.setText("");
                }
            }
        });




    }
}