package edu.ensign.cs335.careerconnection.intro;

public class HolidayMessage {
    private String holidayName;
    private String recipient;

    public HolidayMessage(String holidayName, String recipient) {
        this.holidayName = holidayName;
        this.recipient = recipient;
    }

    // Getters
    public String getHolidayName() {
        return holidayName;
    }

    public String getRecipient() {
        return recipient;
    }
}