package client;

import compute.Task;

import java.io.Serializable;

public class MultiplyTask implements Task<Integer>, Serializable {
    private static final long serialVersionUID = 1l;

    private final int a;
    private final int b;

    public MultiplyTask(int a, int b) {
        this.a = a;
        this.b = b;
    }

    @Override
    public Integer execute() {
        return Integer.valueOf(a*b);
    }
}
