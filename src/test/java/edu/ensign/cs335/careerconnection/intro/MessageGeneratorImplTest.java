package edu.ensign.cs335.careerconnection.intro;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * Unit tests to validate the MessageGeneratorImpl class.
 */
public class MessageGeneratorImplTest extends Assertions {

    @Test
    public void testGenerateBirthdayMessage() {
        MessageGenerator<BirthdayMessage> generator = new MessageGeneratorImpl<>();
        BirthdayMessage message = new BirthdayMessage("Alice", 30);
        String result = generator.generateMessage(message);

        assertEquals("Happy 30th birthday, Alice!", result);
    }

    @Test
    public void testGenerateHolidayMessage() {
        MessageGenerator<HolidayMessage> generator = new MessageGeneratorImpl<>();
        HolidayMessage message = new HolidayMessage("Christmas", "Bob");
        String result = generator.generateMessage(message);

        assertEquals("Wishing you a wonderful Christmas, Bob!", result);
    }

    @Test
    public void testUnsupportedMessageType() {
        MessageGenerator<Object> generator = new MessageGeneratorImpl<>();
        Object unsupportedMessage = new Object();
        String result = generator.generateMessage(unsupportedMessage);

        assertEquals("Message type not supported.", result);
    }
}