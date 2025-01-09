package edu.ensign.cs335.careerconnection.intro;

/**
 * Name: Wan
 * Class: CS335
 * Implementation of the MessageGenerator interface.
 *
 * @param <T> This class generates a message based on the input type.
 */
public class MessageGeneratorImpl<T> implements MessageGenerator<T> {

    /**
     * Generates a message based on the input type.
     *
     * @param input the input type
     * @return the generated message
     */
    @Override
    public String generateMessage(final T input) {
        if (input instanceof BirthdayMessage) {
            BirthdayMessage birthdayMessage = (BirthdayMessage) input;
            return "Happy " + birthdayMessage.getAge() + "th birthday, " + birthdayMessage.getName() + "!";
        } else if (input instanceof HolidayMessage) {
            HolidayMessage holidayMessage = (HolidayMessage) input;
            return "Wishing you a wonderful " + holidayMessage.getHolidayName() + ", " + holidayMessage.getRecipient() + "!";
        } else {
            return "Message type not supported.";
        }
    }
}

