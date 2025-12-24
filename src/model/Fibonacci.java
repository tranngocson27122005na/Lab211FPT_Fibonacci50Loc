package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;

public class Fibonacci {

    private List<Long> list;

    public Fibonacci() {
        list = new ArrayList<>();
    }

    public List<Long> getList() {
        return list;
    }

    public long fibonacci(int n) {

        if (n <= 1) {
            return n;
        }
        long a = 0, b = 1;
        for (int i = 2; i <= n; i++) {
            long temp = a + b;
            a = b;
            b = temp;
        }
        return b;
    }

    public void createFibonacciList(int n) {
        for (int i = 0; i < n; i++) {
            list.add(fibonacci(i));
        }
    }

}