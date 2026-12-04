package server;

import compute.Compute;
import compute.Task;

public class ComputeEngine implements Compute{
    @Override
    public <T> T executeTask(Task<T> task) {
        return task.execute();
    }
}
