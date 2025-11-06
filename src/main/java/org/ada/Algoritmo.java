package org.ada;


import java.util.*;


public final class Algoritmo {

    private Algoritmo() {}


    public static boolean par(int n) {
        if (n <= 0) throw new IllegalArgumentException("n deve ser inteiro positivo e não nulo");
        return (n & 1) == 0;
    }


    public static boolean primo(int n) {
        if (n <= 1) return false;
        if (n == 2) return true;
        if ((n & 1) == 0) return false;
        int r = (int) Math.sqrt(n);
        for (int i = 3; i <= r; i += 2) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public static long fatorial(int n) {
        if (n <= 0) throw new IllegalArgumentException("n deve ser inteiro positivo e não nulo");
        if (n > 20) throw new IllegalArgumentException("n não deve ser maior que 20 (overflow de long)");
        long res = 1L;
        for (int i = 2; i <= n; i++) res *= i;
        return res;
    }

    public static int ocorrencias(int[] arr, int value) {
        Objects.requireNonNull(arr, "vetor não pode ser nulo");
        int count = 0;
        for (int v : arr) if (v == value) count++;
        return count;
    }

    public static OptionalInt buscaLinear(int[] arr, int target) {
        Objects.requireNonNull(arr, "vetor não pode ser nulo");
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) return OptionalInt.of(i);
        }
        return OptionalInt.empty();
    }

    public static String inverterString(String s) {
        Objects.requireNonNull(s, "String não pode ser nula");
        return new StringBuilder(s).reverse().toString();
    }

    public static boolean anagrama(String a, String b) {
        Objects.requireNonNull(a, "String a não pode ser nula");
        Objects.requireNonNull(b, "String b não pode ser nula");
        String x = a.replaceAll("\\s+", "").toLowerCase(Locale.ROOT);
        String y = b.replaceAll("\\s+", "").toLowerCase(Locale.ROOT);
        if (x.length() != y.length()) return false;
        char[] cx = x.toCharArray();
        char[] cy = y.toCharArray();
        Arrays.sort(cx);
        Arrays.sort(cy);
        return Arrays.equals(cx, cy);
    }

    public static double media(double[] arr) {
        Objects.requireNonNull(arr, "vetor não pode ser nulo");
        if (arr.length == 0) throw new IllegalArgumentException("vetor não pode ser vazio");
        double sum = 0.0;
        for (double v : arr) sum += v;
        return sum / arr.length;
    }


    public static int segundoMaior(int[] arr) {
        Objects.requireNonNull(arr, "vetor não pode ser nulo");
        if (arr.length < 2) throw new IllegalArgumentException("lista deve conter pelo menos 2 elementos");

        int max = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;
        boolean foundSecond = false;

        for (int v : arr) {
            if (v > max) {
                second = max;
                max = v;
            } else if (v > second && v < max) {
                second = v;
                foundSecond = true;
            }
        }

        if (!foundSecond) throw new IllegalArgumentException("não existe segundo maior (todos os elementos iguais)");
        return second;
    }


    public static Optional<int[]> somaDoisIndices(int[] arr, int target) {
        Objects.requireNonNull(arr, "vetor não pode ser nulo");
        Map<Integer, Integer> seen = new HashMap<>(Math.max(16, arr.length));
        for (int i = 0; i < arr.length; i++) {
            int complement = target - arr[i];
            Integer j = seen.get(complement);
            if (j != null) {
                return Optional.of(new int[]{ j, i });
            }
            seen.putIfAbsent(arr[i], i);
        }
        return Optional.empty();
    }


    public static boolean palindromo(String s) {
        Objects.requireNonNull(s, "String não pode ser nula");
        String cleaned = s.replaceAll("[^A-Za-z0-9]", "").toLowerCase(Locale.ROOT);
        int i = 0, j = cleaned.length() - 1;
        while (i < j) {
            if (cleaned.charAt(i) != cleaned.charAt(j)) return false;
            i++; j--;
        }
        return true;
    }


    public static int numeroDesaparecido(int[] arr, int n) {
        Objects.requireNonNull(arr, "vetor não pode ser nulo");
        if (arr.length != n) {
            throw new IllegalArgumentException("vetor deve conter exatamente n elementos quando um número em [0,n] está faltando");
        }
        int xor = 0;
        for (int i = 0; i <= n; i++) xor ^= i;
        for (int v : arr) xor ^= v;
        return xor;
    }
}
