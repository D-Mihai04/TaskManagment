package Models;

public final class SimpleTask extends Task {
    int startHour;
    int endHour;

    public SimpleTask(String name, int id, String status, int startHour, int endHour) {
        super(name, id, status);
        this.startHour = startHour;
        this.endHour = endHour;
    }

    public int getStartHour() {
        return startHour;
    }

    public void setStartHour(int startHour) {
        this.startHour = startHour;
    }

    public int getEndHour() {
        return endHour;
    }

    public void setEndHour(int endHour) {
        this.endHour = endHour;
    }

    public int estimateDuration(){
        return endHour - startHour;
    }

}
