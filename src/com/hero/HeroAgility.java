package com.hero;

//Inheritance dari abstract class
public class HeroAgility extends Hero {
    public String name;

    public HeroAgility(String name){
        super(name);
    }

    @Override
    public void levelUp(){
        this.setLevel(2);
    }
}
