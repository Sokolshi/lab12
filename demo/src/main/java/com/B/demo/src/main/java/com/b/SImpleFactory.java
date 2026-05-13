package com.b;

public class SImpleFactory {
    public static Pet createPet(String type, String name) {
        if ("dog".equals(type))  return new Dog(name);
        if ("cat".equals(type))  return new Cat(name);
        if ("bird".equals(type)) return new Bird(name);
        throw new IllegalArgumentException("Unknown type: " + type);
    }
}