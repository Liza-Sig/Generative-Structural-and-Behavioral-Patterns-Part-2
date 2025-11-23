package ru.netology;

import java.util.Iterator;
import java.util.Random;

public class RandomIterator implements Iterator<Integer> {
    protected int min;
    protected int max;
    protected Random random;

    public RandomIterator(int min, int max, Random random) {
        this.min = min;
        this.max = max;
        this.random = random;
    }

    @Override
    public boolean hasNext() {
        return true;
    }

    @Override
    public Integer next() {
        return random.nextInt(max - min + 1) + min;
    }
}
