
package com.example;

import com.google.gson.Gson;

public class App {

    public static void main(String[] args) {

        Produto eletrico = new Produto("Teclado", 150.00, 10);

        Gson gson = new Gson();

        String json = gson.toJson(eletrico);

        System.out.println(json);

        Produto produtoConvertido = gson.fromJson(json, Produto.class);

        System.out.println(produtoConvertido);
    }

    public record Produto(String name, Double price, int amount) {
    }
}
