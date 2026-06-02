package com.indivaragroup.collection.map;

import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Map;

public class ContohIdentityHashmap {
    public static void main(String[] args) {
        String key1 = new String("kunci");
        String key2 = new String("kunci");

        Map<String, String> hashMap = new HashMap<>();
        hashMap.put(key1, "nilai1");
        hashMap.put(key2, "nilai2");

        Map<String, String> identityHasMap = new IdentityHashMap<>();
        identityHasMap.put(key1, "nilai1");
        identityHasMap.put(key2, "nilai2");

        System.out.println("HashMap size: " + hashMap.size());
        System.out.println("IdentityHashMap size: " + identityHasMap.size());
    }
}
