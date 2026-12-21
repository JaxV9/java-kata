import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.time.format.TextStyle;

class AppointmentScheduler {
    private String getHourAndMinutes(LocalDateTime appointmentDate) {
        int hour = appointmentDate.getHour();
        String minutes = String.valueOf(appointmentDate.getMinute());
        String hourResult = "";
        String amPm = hour >= 12 ? "PM" : "AM";
        if(hour >12) {
            hourResult = String.valueOf(hour - 12);
        } else {
            hourResult = String.valueOf(hour);
        }
        minutes = minutes.length() == 1 ? "0" + minutes : minutes;
        return hourResult + ":" + minutes + " " + amPm;
    }
    
    public LocalDateTime schedule(String appointmentDateDescription) {
        DateTimeFormatter format = DateTimeFormatter.ofPattern("MM/dd/yyyy HH:mm:ss", Locale.US);
        return LocalDateTime.parse(appointmentDateDescription, format);
    }

    public boolean hasPassed(LocalDateTime appointmentDate) {
        LocalDateTime now = LocalDateTime.now();
        return appointmentDate.compareTo(now) < 0;
    }

    public boolean isAfternoonAppointment(LocalDateTime appointmentDate) {
        int hour = appointmentDate.getHour();
        return hour >= 12 && hour < 18;
    }

    public String getDescription(LocalDateTime appointmentDate) {
        String month = appointmentDate.getMonth().getDisplayName(TextStyle.FULL, Locale.US);
        String day = appointmentDate.getDayOfWeek().getDisplayName(TextStyle.FULL, Locale.US);

        String dayOfMonth = String.valueOf(appointmentDate.getDayOfMonth());
        String year = String.valueOf(appointmentDate.getYear());
        return "You have an appointment on " + day + ", " + month +" "+ dayOfMonth + ", " + year + ", at " + getHourAndMinutes(appointmentDate) + ".";
    }

    public LocalDate getAnniversaryDate() {
        LocalDate now = LocalDate.now();
        int year = now.getYear();
        
        return LocalDate.of(year, 9, 15);
    }
}
