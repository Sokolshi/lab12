package com.b;

public class Cat extends Pet{
    public Cat(String name){
        super(name);
    }
    public String speak(){
        return getName()+"meow meow!";
    }
}
