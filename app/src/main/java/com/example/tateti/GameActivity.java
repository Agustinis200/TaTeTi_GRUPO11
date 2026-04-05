package com.example.tateti;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.*;

public class GameActivity extends AppCompatActivity {

    TextView tvInfo;
    Button btnReiniciar;
    Button[][] botones = new Button[3][3];
    boolean turnoJugador = true;

    String jugador;
    String simboloJugador;
    String simboloMaquina;

    GameLogic game;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        tvInfo = findViewById(R.id.tvInfo);
        btnReiniciar = findViewById(R.id.btnReiniciar);

        jugador = getIntent().getStringExtra("nombre");
        simboloJugador = getIntent().getStringExtra("simbolo");
        simboloMaquina = simboloJugador.equals("X") ? "O" : "X";

        tvInfo.setText("Jugador: " + jugador + " (" + simboloJugador + ")");

        game = new GameLogic();

        cargarBotones();

        btnReiniciar.setOnClickListener(v -> reiniciarJuego());
    }

    private void cargarBotones(){
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                String id = "btn" + i + j;
                int resID = getResources().getIdentifier(id,"id",getPackageName());
                botones[i][j] = findViewById(resID);

                int finalI = i;
                int finalJ = j;

                botones[i][j].setOnClickListener(v -> jugar(finalI, finalJ));
            }
        }
    }

    private void jugar(int i, int j){
        if(!game.estaVacio(i,j)) return;

        if(turnoJugador){
            botones[i][j].setText(simboloJugador);
            game.marcar(i,j,simboloJugador);

            if(verificarFin()) return;

            turnoJugador = false;
            turnoMaquina();
        }
    }

    private void turnoMaquina(){
        int[] mov = game.movimientoMaquina();

        botones[mov[0]][mov[1]].setText(simboloMaquina);
        game.marcar(mov[0],mov[1],simboloMaquina);

        verificarFin();

        turnoJugador = true;
    }

    private boolean verificarFin(){
        String ganador = game.verificarGanador();

        if(ganador != null){
            if(ganador.equals(simboloJugador)){
                tvInfo.setText("Ganó " + jugador);
            }else if(ganador.equals(simboloMaquina)){
                tvInfo.setText("Ganó la máquina");
            }else{
                tvInfo.setText("Empate");
            }
            bloquearTablero();
            btnReiniciar.setVisibility(View.VISIBLE);
            return true;
        }
        return false;
    }

    private void reiniciarJuego(){
        game.reiniciar();
        turnoJugador = true;
        tvInfo.setText("Jugador: " + jugador + " (" + simboloJugador + ")");
        btnReiniciar.setVisibility(View.GONE);

        for(int i=0; i<3; i++){
            for(int j=0; j<3; j++){
                botones[i][j].setText("");
                botones[i][j].setEnabled(true);
            }
        }
    }

    private void bloquearTablero(){
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                botones[i][j].setEnabled(false);
            }
        }
    }
}