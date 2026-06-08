package com.indivaragroup.jdt17.exam.challenge.additional;

public class BlueBallProblem {

    public void solution() {
        int totalBalls = 200;
        int blueBalls = 198;
        int nonBlueBalls = 2;

        int x = 0;

        /*
            Selama persentase bola biru masih lebih besar dari 98%,
            variabel x terus ditambah untuk menghitung jumlah
            bola biru yang harus diambil.
         */
        while((double) (blueBalls - x) / (totalBalls - x) > 0.98 ) {
            x++;
        }

        System.out.println("Blue balls to remove: " + x);
        System.out.println("Remaining blue balls: " + (blueBalls - x));
        System.out.println("Remaining non-blue balls: " + nonBlueBalls);
        System.out.println("Remaining total balls: " + (totalBalls - x));

        double percentage = ((double) (blueBalls - x) / (totalBalls - x) * 100);
        System.out.println("Blue percentage : " + percentage +  " %");
    }
}
