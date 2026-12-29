public class AppointmentDetails {
    private String date;
    private String time;
    private String room;

    public AppointmentDetails(String date, String time, String room) {
        if (isValidField(date)) {
            this.date = date.trim();
        } else {
            this.date = "Not assigned";
        }
        if (isValidField(time)) {
            this.time = time.trim();
        } else {
            this.time = "Not assigned";
        }
        if (isValidField(room)) {
            this.room = room.trim();
        } else {
            this.room = "Not assigned";
        }
    }

    private boolean isValidField(String value) {
        return value != null && !value.isBlank();
    }

    public String getDate() {
        return date;
    }

    public String getTime() {
        return time;
    }

    public String getRoom() {
        return room;
    }

    public boolean setDate(String date) {
        if (!isValidField(date)) {
            return false;
        }
        this.date = date.trim();
        return true;
    }

    public boolean setTime(String time) {
        if (!isValidField(time)) {
            return false;
        }
        this.time = time.trim();
        return true;
    }

    public boolean setRoom(String room) {
        if (!isValidField(room)) {
            return false;
        }
        this.room = room.trim();
        return true;
    }

    public void displayDetails() {
        System.out.println("  Details -> Date: " + date + ", Time: " + time + ", Room: " + room);
    }

    @Override
    public String toString() {
        return "AppointmentDetails [Date=" + date + ", Time=" + time + ", Room=" + room + "]";
    }
}
