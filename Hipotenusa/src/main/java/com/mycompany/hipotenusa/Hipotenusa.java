package com.mycompany.hipotenusa;

import javax.swing.JOptionPane;

public class Hipotenusa {
    
    public static void main(String[] args) {
    
        double BaseExemplo;
        double AlturaExemplo;
        double Resultado;
                
        BaseExemplo = Double.parseDouble(JOptionPane.showInputDialog(null, "Digite o valor da base:"));
        AlturaExemplo = Double.parseDouble(JOptionPane.showInputDialog(null, "Digite o valor da Altura:"));

        Resultado = hipotenusa(BaseExemplo, AlturaExemplo);
        JOptionPane.showMessageDialog(null, "O valor da hipotenusa é: " + Resultado);
    }
    
    static double hipotenusa(double BaseExemplo, double AlturaExemplo) {
        double h;
        h = Math.sqrt((BaseExemplo * BaseExemplo) + (AlturaExemplo * AlturaExemplo));
        return h;
    }
}