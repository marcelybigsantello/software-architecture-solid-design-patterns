package com.masantello.designpatterns.structuralpatterns.flyweight;

import java.util.HashMap;
import java.util.Map;

public class BulletFactory {

    private static Map<String, BulletType> bulletMap = new HashMap<>();

    public static BulletType getBulletType(String texture, int speed, int size) {
        String key = texture + speed + size;

        if (!bulletMap.containsKey(key)) {
            bulletMap.put(key, new BulletType(texture, speed, size));
            System.out.println("Created new Bullet Type: " + key);
        }

        return bulletMap.get(key);
    }

}
