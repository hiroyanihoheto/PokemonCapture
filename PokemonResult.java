package com.example.demo;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class PokemonResult {

    @Id
    private String name;
    private int result;

    public PokemonResult() {}

    public PokemonResult(String name, int result) {
        this.name = name;
        this.result = result;
    }

    public String getName() {
        return name;
    }

    public int getResult() {
        return result;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setResult(int result) {
        this.result = result;
    }
}
