package com.example.atividadeavaliativareale;

import android.content.Intent;
import android.os.Bundle;
import android.widget.RatingBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    TextView txtstatus;
    RatingBar rtbvotacao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        txtstatus = (TextView) findViewById(R.id.txtstatus);
        rtbvotacao = (RatingBar) findViewById(R.id.rtbvotacao);
        txtstatus.setText("Status: Ruim");

        AlertDialog.Builder dialogo = new AlertDialog.Builder(MainActivity.this);
        dialogo.setTitle("Status");

        rtbvotacao.setOnRatingBarChangeListener(new RatingBar.OnRatingBarChangeListener() {
            @Override
            public void onRatingChanged(RatingBar ratingBar, float rating, boolean fromUser) {
                if (rating == 1) {
                    txtstatus.setText("Status: Regular");
                    dialogo.setMessage("Regular");
                    dialogo.show();
                }
                else if (rating == 2){
                    txtstatus.setText("Status: Bom");
                    dialogo.setMessage("Bom");
                    dialogo.show();
                }
                else if (rating == 3){
                    txtstatus.setText("Status: Ótimo");
                    dialogo.setMessage("Ótimo");
                    dialogo.show();
                }
                else if (rating == 4){
                    txtstatus.setText("Status: Excelente");
                    dialogo.setMessage("Excelente");
                    dialogo.show();
                }
                else if (rating == 5){
                    txtstatus.setText("Status: Espetacular");
                    dialogo.setMessage("Espetacular");
                    dialogo.show();
                }

            }
        });

        dialogo.setNeutralButton("OK", (dialog, which) -> {
            Intent intent = new Intent(MainActivity.this, TelaInfoAvaliacao.class);
            intent.putExtra("rating", rtbvotacao.getRating());

            if (rtbvotacao.getRating() == 1) {
                intent.putExtra("status", "Status: Regular");
            }
            else if (rtbvotacao.getRating() == 2){
                intent.putExtra("status", "Status: Bom");
            }
            else if (rtbvotacao.getRating() == 3){
                intent.putExtra("status", "Status: Ótimo");
            }
            else if (rtbvotacao.getRating() == 4){
                intent.putExtra("status", "Status: Excelente");
            }
            else if (rtbvotacao.getRating() == 5) {
                intent.putExtra("status", "Status: Espetacular");
            }
            startActivity(intent);
        });






    }
}