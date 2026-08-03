package com.example.splash;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText txtNota1;
    EditText txtNota2;
    EditText txtNota3;
    EditText txtNota4;
    EditText txtRsultMedia;
    EditText txtPresensa;

    Button btnConsultar;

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

        txtNota1= findViewById(R.id.txtNota1);
        txtNota2=findViewById(R.id.txtNota2);
        txtNota3=findViewById(R.id.txtNota3);
        txtNota4=findViewById(R.id.txtNota4);
        txtRsultMedia=findViewById(R.id.txtResultMedia);
        txtPresensa=findViewById(R.id.txtPresensa);
        btnConsultar=findViewById(R.id.btnConsutar);

        btnConsultar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double N1 = Double.parseDouble(txtNota1.getText().toString());
                double N2 = Double.parseDouble(txtNota2.getText().toString());
                double N3 = Double.parseDouble(txtNota3.getText().toString());
                double N4 = Double.parseDouble(txtNota4.getText().toString());
                double pre = Double.parseDouble(txtPresensa.getText().toString());
                double Media = (N1+N2+N3+N4)/4 ;

                if(pre<50){
                    txtRsultMedia.setText("Reprovado por falta ");
                } else if (Media<7) {
                    txtRsultMedia.setText("Reprovado por media:"+Media);
                }
                else {
                    txtRsultMedia.setText("Aprovado com media:"+Media);
                }
            }
        });



    }
}