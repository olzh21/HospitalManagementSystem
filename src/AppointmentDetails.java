public class AppointmentDetails {
    private final String date;
    private final String time;
    private final String room;

    public AppointmentDetails(String date, String time, String room) {
        this.date = validate(date);
        this.time = validate(time);
        this.room = validate(room);
    }

    private String validate(String value) {
        return value != null && !value.isBlank() ? value : "Not assigned";
    }

    @Override
    public String toString() { return "Date: " + date + ", time: " + time + ", room: " + room; }
}
