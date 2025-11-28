package Controller;


import static View.Calc_GUI.*;

public class Calculo_DAO {
    private static double altura,peso;

    public static void calcular(){
        altura = Double.parseDouble(Altura_txt.getText());
        peso = Double.parseDouble(Peso_txt.getText());

        double imc  = peso/((altura/100)*(altura/100));

        if (imc>40){
            resp_txt.setText("Pelo seu peso e sua altura\nvoce esta com obesidade de grau 3\ntendo um icm de aproximadamente:" + String.format("%.2f",imc));
            resp_txt.setVisible(true);
            Imagem_6.setVisible(true);
        } else if (imc>35) {
            resp_txt.setText("Pelo seu peso e sua altura, voce esta com obesidade de grau 2\n tendo um icm de aproximadamente:" + imc);
            Imagem_5.setVisible(true);
        } else if (imc>30) {
            resp_txt.setText("Pelo seu peso e sua altura, voce esta com obesidade de grau 1\n tendo um icm de aproximadamente:" + imc);
            Imagem_4.setVisible(true);
        } else if (imc>25) {
            resp_txt.setText("Pelo seu peso e sua altura, voce esta com sobrepeso\n tendo um icm de aproximadamente:" + imc);
            Imagem_3.setVisible(true);
        } else if (imc>18.6) {
            resp_txt.setText("Pelo seu peso e sua altura, voce esta dentro da normalidade\n tendo um icm de aproximadamente:" + imc);
            Imagem_2.setVisible(true);
        }else {
            resp_txt.setText("Pelo seu peso e sua altura, voce esta abixo do normal\n tendo um icm de aproximadamente:" + imc);
            Imagem_1.setVisible(true);
        }

    }

}
