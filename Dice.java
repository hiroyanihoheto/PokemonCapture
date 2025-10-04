package com.example.demo;

public class Dice {
    private String name; 
    
    public Dice(String name) {
        this.name = name; // コンストラクタでnameを設定
    }

    public String getName() { 
        return name; // nameのゲッター
    }
}
