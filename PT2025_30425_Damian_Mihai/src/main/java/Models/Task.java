package Models;

import java.io.Serializable;

sealed public abstract class Task implements Serializable permits SimpleTask, ComplexTask  {
    String name;
    String status;
    int id;

    public abstract int estimateDuration();

    public Task(String name, int id, String status) {
        this.name = name;
        this.id = id;
        this.status = status;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

}
