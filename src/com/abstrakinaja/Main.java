//Abstrak class berfungsi untuk memaksa seluruh subclass dari superclass untuk mengimplementasikan method tsbt
package com.abstrakinaja;
import com.hero.HeroAgility;
import com.hero.HeroIntel;

public class Main{
    public static void main(String[] args){
        //Bikin dari class non-abstrak 
        HeroIntel hero1 = new HeroIntel("Jajang");
        hero1.display();

        HeroAgility hero2 = new HeroAgility("Ucup");
        hero2.display();
        System.out.println();

        hero1.levelUp();
        hero1.display();
    }
}