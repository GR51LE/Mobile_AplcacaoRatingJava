package com.example.atividadeavaliativareale;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RatingBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class TelaInfoAvaliacao extends AppCompatActivity {
    TextView txtstatus;
    RatingBar rtbvotacao;
    Button btVoltar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_tela_info_avaliacao);
        txtstatus = (TextView) findViewById(R.id.txtstatus);
        rtbvotacao = (RatingBar) findViewById(R.id.rtbvotacao);
        btVoltar = (Button) findViewById(R.id.btVoltar);

        String status = getIntent().getStringExtra("status");
        float rating = getIntent().getFloatExtra("rating", 0);

        rtbvotacao.setRating(rating);
        rtbvotacao.setIsIndicator(true);
        txtstatus.setText(status);



        btVoltar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                TelaInfoAvaliacao.this.finish();

            }
        });
    }
}

