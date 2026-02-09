package org.example;
/*
Função Hash (bem simples)

Uma função hash é só uma regrinha que transforma um texto (ou número) em um número pequeno, para dizer onde guardar o dado.

Imagine um armário com 5 gavetas, numeradas de 0 a 4.
Você precisa decidir em qual gaveta guardar cada nome.
A função hash é a regra que escolhe a gaveta.

Vamos usar esta regra:

Gaveta = tamanho do nome % 5

(% é o resto da divisão)

Nome	Tamanho	Conta	Gaveta
Ana	          3	3 % 5	3
Leo	          3	3 % 5	3
Maria	      5	5 % 5	0

Repare:

Ana e Leo caíram na mesma gavetaå
Isso é uma colisão

 */
public class HashBasico {
    static int indice(String chave, int capacidade) {
        int h = chave.hashCode();
        h = h & 0x7fffffff; // deixa positivo
        return h % capacidade;
    }

    public static void main(String[] args) {
        int capacidade = 5;

        String[] chaves = {"Ana", "Leo", "Maria", "Joao", "Pedro"};

        for (String c : chaves) {
            System.out.println(c + " -> indice " + indice(c, capacidade));
        }
    }
}
