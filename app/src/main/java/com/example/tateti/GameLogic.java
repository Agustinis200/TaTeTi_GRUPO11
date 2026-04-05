package com.example.tateti;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GameLogic {

    String[][] tablero = new String[3][3];

    public boolean estaVacio(int i, int j){
        return tablero[i][j] == null;
    }

    public void marcar(int i, int j, String simbolo){
        tablero[i][j] = simbolo;
    }

    public void reiniciar() {
        tablero = new String[3][3];
    }

    public int[] movimientoMaquina(){
        List<int[]> libres = new ArrayList<>();

        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                if(tablero[i][j] == null){
                    libres.add(new int[]{i,j});
                }
            }
        }

        Random r = new Random();
        return libres.get(r.nextInt(libres.size()));
    }

    public String verificarGanador(){

        // filas y columnas
        for(int i=0;i<3;i++){
            if(tablero[i][0] != null &&
                    tablero[i][0].equals(tablero[i][1]) &&
                    tablero[i][1].equals(tablero[i][2])){
                return tablero[i][0];
            }

            if(tablero[0][i] != null &&
                    tablero[0][i].equals(tablero[1][i]) &&
                    tablero[1][i].equals(tablero[2][i])){
                return tablero[0][i];
            }
        }

        // diagonales
        if(tablero[0][0] != null &&
                tablero[0][0].equals(tablero[1][1]) &&
                tablero[1][1].equals(tablero[2][2])){
            return tablero[0][0];
        }

        if(tablero[0][2] != null &&
                tablero[0][2].equals(tablero[1][1]) &&
                tablero[1][1].equals(tablero[2][0])){
            return tablero[0][2];
        }

        // empate
        boolean lleno = true;
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                if(tablero[i][j] == null){
                    lleno = false;
                }
            }
        }

        if(lleno) return "EMPATE";

        return null;
    }
}