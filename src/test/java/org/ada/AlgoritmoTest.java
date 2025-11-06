package org.ada;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.Optional;
import java.util.OptionalInt;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Testes para a classe Algoritmo")
class AlgoritmoTest {

    // 1 - par
    @ParameterizedTest
    @ValueSource(ints = {2, 4, 100, 1024})
    @DisplayName("par(): números pares retornam true")
    void testParTrue(int value) {
        assertTrue(Algoritmo.par(value));
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 3, 99})
    @DisplayName("par(): números ímpares retornam false")
    void testParFalse(int value) {
        assertFalse(Algoritmo.par(value));
    }

    @Test
    @DisplayName("par(): argumentos inválidos (<=0) lançam IllegalArgumentException")
    void testParInvalid() {
        assertThrows(IllegalArgumentException.class, () -> Algoritmo.par(0));
        assertThrows(IllegalArgumentException.class, () -> Algoritmo.par(-5));
    }

    // 2 - primo
    @ParameterizedTest
    @ValueSource(ints = {2, 3, 5, 17, 97})
    @DisplayName("primo(): números primos")
    void testPrimoTrue(int n) {
        assertTrue(Algoritmo.primo(n));
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 1, 4, 9, 100})
    @DisplayName("primo(): não primos e menores que 2")
    void testPrimoFalse(int n) {
        assertFalse(Algoritmo.primo(n));
    }

    // 3 - fatorial
    @Test
    @DisplayName("fatorial(): valores conhecidos")
    void testFatorial() {
        assertEquals(1L, Algoritmo.fatorial(1));
        assertEquals(120L, Algoritmo.fatorial(5));
        assertEquals(2432902008176640000L, Algoritmo.fatorial(20)); // 20!
    }

    @Test
    @DisplayName("fatorial(): argumentos inválidos lançam IllegalArgumentException")
    void testFatorialInvalid() {
        assertThrows(IllegalArgumentException.class, () -> Algoritmo.fatorial(0));
        assertThrows(IllegalArgumentException.class, () -> Algoritmo.fatorial(-3));
        assertThrows(IllegalArgumentException.class, () -> Algoritmo.fatorial(21)); // overflow guard
    }

    // 4 - ocorrencias
    @Test
    @DisplayName("ocorrencias(): conta corretamente")
    void testOcorrencias() {
        int[] arr = {1, 2, 2, 3, 2};
        assertEquals(3, Algoritmo.ocorrencias(arr, 2));
        assertEquals(0, Algoritmo.ocorrencias(arr, 99));
    }

    @Test
    @DisplayName("ocorrencias(): vetor nulo lança NullPointerException")
    void testOcorrenciasNull() {
        assertThrows(NullPointerException.class, () -> Algoritmo.ocorrencias(null, 1));
    }

    // 5 - buscaLinear
    @Test
    @DisplayName("buscaLinear(): retorna índice quando encontra")
    void testBuscaLinearFound() {
        int[] arr = {5, 6, 7};
        OptionalInt idx = Algoritmo.buscaLinear(arr, 6);
        assertTrue(idx.isPresent());
        assertEquals(1, idx.getAsInt());
    }

    @Test
    @DisplayName("buscaLinear(): retorna vazio quando não encontra")
    void testBuscaLinearNotFound() {
        int[] arr = {5, 6, 7};
        OptionalInt idx = Algoritmo.buscaLinear(arr, 10);
        assertFalse(idx.isPresent());
    }

    @Test
    @DisplayName("buscaLinear(): vetor nulo lança NullPointerException")
    void testBuscaLinearNull() {
        assertThrows(NullPointerException.class, () -> Algoritmo.buscaLinear(null, 1));
    }

    // 6 - inverterString
    @Test
    @DisplayName("inverterString(): inverte corretamente")
    void testInverterString() {
        assertEquals("cba", Algoritmo.inverterString("abc"));
        assertEquals("", Algoritmo.inverterString(""));
    }

    @Test
    @DisplayName("inverterString(): nulo lança NullPointerException")
    void testInverterStringNull() {
        assertThrows(NullPointerException.class, () -> Algoritmo.inverterString(null));
    }

    // 7 - anagrama
    @Test
    @DisplayName("anagrama(): detecta anagramas ignorando espaços e case")
    void testAnagramaTrue() {
        assertTrue(Algoritmo.anagrama("Roma", "Amor"));
        assertTrue(Algoritmo.anagrama("Dormitory", "Dirty room"));
    }

    @Test
    @DisplayName("anagrama(): não anagramas")
    void testAnagramaFalse() {
        assertFalse(Algoritmo.anagrama("abc", "abx"));
    }

    @Test
    @DisplayName("anagrama(): nulos lançam NullPointerException")
    void testAnagramaNull() {
        assertThrows(NullPointerException.class, () -> Algoritmo.anagrama(null, "x"));
        assertThrows(NullPointerException.class, () -> Algoritmo.anagrama("x", null));
    }

    // 8 - media
    @Test
    @DisplayName("media(): cálculo correto")
    void testMedia() {
        double[] arr = {1.0, 2.0, 3.0};
        assertEquals(2.0, Algoritmo.media(arr), 1e-9);
    }

    @Test
    @DisplayName("media(): vetor vazio lança IllegalArgumentException")
    void testMediaEmpty() {
        assertThrows(IllegalArgumentException.class, () -> Algoritmo.media(new double[0]));
    }

    @Test
    @DisplayName("media(): vetor nulo lança NullPointerException")
    void testMediaNull() {
        assertThrows(NullPointerException.class, () -> Algoritmo.media(null));
    }

    // 9 - segundoMaior
    @Test
    @DisplayName("segundoMaior(): encontra corretamente")
    void testSegundoMaior() {
        assertEquals(4, Algoritmo.segundoMaior(new int[]{5, 1, 4, 3}));
        assertEquals(4, Algoritmo.segundoMaior(new int[]{5, 5, 4, 4}));
    }

    @Test
    @DisplayName("segundoMaior(): lista pequena lança IllegalArgumentException")
    void testSegundoMaiorTooSmall() {
        assertThrows(IllegalArgumentException.class, () -> Algoritmo.segundoMaior(new int[]{1}));
    }

    @Test
    @DisplayName("segundoMaior(): todos iguais lança IllegalArgumentException")
    void testSegundoMaiorAllEqual() {
        assertThrows(IllegalArgumentException.class, () -> Algoritmo.segundoMaior(new int[]{3, 3, 3}));
    }

    @Test
    @DisplayName("segundoMaior(): vetor nulo lança NullPointerException")
    void testSegundoMaiorNull() {
        assertThrows(NullPointerException.class, () -> Algoritmo.segundoMaior(null));
    }

    // 10 - somaDoisIndices
    @Test
    @DisplayName("somaDoisIndices(): encontra pares de índices quando há solução")
    void testSomaDoisIndicesFound() {
        Optional<int[]> res = Algoritmo.somaDoisIndices(new int[]{2,7,11,15}, 9);
        assertTrue(res.isPresent());
        assertArrayEquals(new int[]{0,1}, res.get());
    }

    @Test
    @DisplayName("somaDoisIndices(): retorna vazio quando não há solução")
    void testSomaDoisIndicesNotFound() {
        Optional<int[]> res = Algoritmo.somaDoisIndices(new int[]{1,2,3}, 100);
        assertFalse(res.isPresent());
    }

    @Test
    @DisplayName("somaDoisIndices(): vetor nulo lança NullPointerException")
    void testSomaDoisIndicesNull() {
        assertThrows(NullPointerException.class, () -> Algoritmo.somaDoisIndices(null, 5));
    }

    // 11 - palindromo
    @Test
    @DisplayName("palindromo(): detecta palíndromos ignorando pontuação e case")
    void testPalindromoTrue() {
        assertTrue(Algoritmo.palindromo("A man, a plan, a canal: Panama"));
        assertTrue(Algoritmo.palindromo("RaceCar"));
    }

    @Test
    @DisplayName("palindromo(): detecta não palíndromo")
    void testPalindromoFalse() {
        assertFalse(Algoritmo.palindromo("abc"));
    }

    @Test
    @DisplayName("palindromo(): nulo lança NullPointerException")
    void testPalindromoNull() {
        assertThrows(NullPointerException.class, () -> Algoritmo.palindromo(null));
    }

    // 12 - numeroDesaparecido
    @Test
    @DisplayName("numeroDesaparecido(): encontra número faltante")
    void testNumeroDesaparecido() {
        assertEquals(2, Algoritmo.numeroDesaparecido(new int[]{3,0,1}, 3));
        assertEquals(0, Algoritmo.numeroDesaparecido(new int[]{1,2,3,4}, 4)); // faltando 0
    }

    @Test
    @DisplayName("numeroDesaparecido(): vetor nulo lança NullPointerException")
    void testNumeroDesaparecidoNull() {
        assertThrows(NullPointerException.class, () -> Algoritmo.numeroDesaparecido(null, 3));
    }

    @Test
    @DisplayName("numeroDesaparecido(): tamanho incorreto lança IllegalArgumentException")
    void testNumeroDesaparecidoInvalidLength() {
        // quando n=3, espera arr.length == 3 (um número em [0..3] está faltando)
        assertThrows(IllegalArgumentException.class, () -> Algoritmo.numeroDesaparecido(new int[]{0,1}, 3));
    }
}
