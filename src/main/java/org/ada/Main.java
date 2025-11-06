package org.ada;

import java.util.Arrays;
import java.util.Optional;
import java.util.OptionalInt;

public class Main {
    public static void main(String[] args) {
        System.out.println("par(4) = " + Algoritmo.par(4));
        System.out.println("primo(17) = " + Algoritmo.primo(17));
        System.out.println("fatorial(10) = " + Algoritmo.fatorial(10));

        int[] arr = {3, 7, 2, 7, 4, 7};
        System.out.println("ocorrencias(...,7) = " + Algoritmo.ocorrencias(arr, 7));

        OptionalInt idx = Algoritmo.buscaLinear(arr, 4);
        System.out.println("buscaLinear(...,4) = " + (idx.isPresent() ? idx.getAsInt() : "não encontrado"));

        System.out.println("inverterString(\"abc\") = " + Algoritmo.inverterString("abc"));
        System.out.println("anagrama(\"Roma\",\"Amor\") = " + Algoritmo.anagrama("Roma", "Amor"));
        double[] darr = {1.0, 2.0, 3.5};
        System.out.println("media = " + Algoritmo.media(darr));
        System.out.println("segundoMaior = " + Algoritmo.segundoMaior(new int[]{5, 1, 5, 3}));

        Optional<int[]> dois = Algoritmo.somaDoisIndices(new int[]{2,7,11,15}, 9);
        System.out.println("somaDoisIndices = " + (dois.map(Arrays::toString).orElse("sem solução")));

        System.out.println("palindromo(\"A man, a plan, a canal: Panama\") = " +
                Algoritmo.palindromo("A man, a plan, a canal: Panama"));

        System.out.println("numeroDesaparecido = " + Algoritmo.numeroDesaparecido(new int[]{3,0,1}, 3)); // faltando 2
    }
}
