package Form;

public class WorkerManager {
    static WorkerManager workerManager;

    private WorkerManager() {
    }

    public static WorkerManager getInstance(){
        if (workerManager == null)
            workerManager = new WorkerManager();
        return workerManager;
    }
}
