package edu.ensign.cs335.careerconnection.intro;

/**
 * Represents a holiday message.
 */
public final class HolidayMessage {

    /**
     * The name of the holiday.
     */
    private final String holidayName;

    /**
     * The recipient of the holiday message.
     */
    private final String recipient;

    /**
     * Constructor for creating a holiday message.
     *
     * @param holidayNameInput the name of the holiday
     * @param recipientInput   the recipient of the message
     */
    public HolidayMessage(final String holidayNameInput,
                          final String recipientInput) {
        this.holidayName = holidayNameInput;
        this.recipient = recipientInput;
    }

    /**
     * Gets the name of the holiday.
     *
     * @return the holiday name
     */
    public String getHolidayName() {
        return holidayName;
    }

    /**
     * Gets the recipient of the message.
     *
     * @return the recipient name
     */
    public String getRecipient() {
        return recipient;
    }
}
