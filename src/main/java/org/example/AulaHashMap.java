package org.example;

import java.util.HashMap;
import java.util.Map;

//HashMap na prática (o “jeito real” que o mercado usa)
//O HashMap já implementa tabela hash por baixo (hash + colisões).

public class AulaHashMap {
    public static void main(String[] args) {
        Map<String, Integer> notas = new HashMap<>();

        // put: inserir/atualizar
        notas.put("Ana", 8);
        notas.put("Joao", 6);
        notas.put("Maria", 10);

        // get: buscar
        System.out.println("Nota da Maria: " + notas.get("Maria"));

        // containsKey: existe?
        System.out.println("Tem Ana? " + notas.containsKey("Ana"));

        // atualizar (mesma chave)
        notas.put("Joao", 7);
        System.out.println("Nota do Joao (atualizada): " + notas.get("Joao"));

        // remover
        notas.remove("Ana");
        System.out.println("Tem Ana agora? " + notas.containsKey("Ana"));

        // mostrar tudo
        System.out.println("Tudo no HashMap: " + notas);
    }
}