package com.example.client;

import java.util.ArrayDeque;
import java.util.Deque;

public class CrystalCounter {
    private static final Deque<Long> hits = new ArrayDeque<>();

    public static void onHit() {
        hits.add(System.currentTimeMillis());
    }

    public static int perSecond() {
        long now = System.currentTimeMillis();
        while (!hits.isEmpty() && now - hits.peek() > 1000) hits.poll();
        return hits.size();
    }
}
