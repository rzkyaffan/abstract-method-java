package com.hero;

//Inheritance dari abstrac class
public class HeroIntel extends Hero{
    public HeroIntel(String name){
        super(name);
    }

    @Override
    public void levelUp(){
        this.setLevel(1);
    }
}
