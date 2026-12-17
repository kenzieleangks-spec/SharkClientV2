package com.shark.client.module.impl;

import com.shark.client.module.Category;
import com.shark.client.module.Module;
import java.util.ArrayDeque;
import java.util.Deque;

public class CpsCounterModule extends Module {
    private final Deque<Long> leftClicks = new ArrayDeque<>();
    private final Deque<Long> rightClicks = new ArrayDeque<>();

    public CpsCounterModule() {
        super("CPS", Category.HUD);
    }

    public void onLeftClick() {
        leftClicks.addLast(System.currentTimeMillis());
    }

    public void onRightClick() {
        rightClicks.addLast(System.currentTimeMillis());
    }

    public int getLeftCps() {
        long now = System.currentTimeMillis();
        while (!leftClicks.isEmpty() && now - leftClicks.peekFirst() > 1000) {
            leftClicks.pollFirst();
        }
        return leftClicks.size();
    }

    public int getRightCps() {
        long now = System.currentTimeMillis();
        while (!rightClicks.isEmpty() && now - rightClicks.peekFirst() > 1000) {
            rightClicks.pollFirst();
        }
        return rightClicks.size();
    }
}
