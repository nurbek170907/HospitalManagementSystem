public final class AppointmentDetails {
    private final String date;
    private final String time;
    private final String room;
    public AppointmentDetails(String date, String time, String room) {
        this.date = require(date, "date"); this.time = require(time, "time"); this.room = require(room, "room");
    }
    private String require(String value, String field) {
        if (value == null || value.isBlank()) throw new IllegalArgumentException(field + " cannot be blank");
        return value.trim();
    }
    @Override public String toString() { return "date=" + date + ", time=" + time + ", room=" + room; }
}
