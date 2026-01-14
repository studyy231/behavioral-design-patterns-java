package org.example.patterns.iterator;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class NameCollection implements Iterable<String> {
    private String[] data = new String[3];
    private int size = 0;

    public void add(String name) {
        if (size == data.length) {
            String[] newData = new String[data.length * 2];
            System.arraycopy(data, 0, newData, 0, data.length);
            data = newData;
        }
        data[size++] = name;
    }

    @Override
    public Iterator<String> iterator() {
        return new NameIterator();
    }

    private class NameIterator implements Iterator<String> {
        private int index = 0;

        @Override
        public boolean hasNext() {
            return index < size;
        }

        @Override
        public String next() {
            if (!hasNext()) throw new NoSuchElementException();
            return data[index++];
        }
    }
}
