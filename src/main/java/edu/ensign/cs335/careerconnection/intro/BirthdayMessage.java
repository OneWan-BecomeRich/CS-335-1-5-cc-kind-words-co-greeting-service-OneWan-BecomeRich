package edu.ensign.cs335.careerconnection.intro;

/**
 * Represents a birthday message.
 */
public final class BirthdayMessage {

    /**
     * The name of the birthday.
     */
    private final String name;

    /**
     * The age of the birthday.
     */
    private final int age;

    /**
     * Constructor for creating a birthday message.
     *
     * @param nameInput the name of the birthday person
     * @param ageInput   the age of the birthday person
     */
    public BirthdayMessage(final String nameInput,
                           final int ageInput) {
        this.name = nameInput;
        this.age = ageInput;
    }

    /**
     * Gets the name of the birthday person.
     *
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the age of the birthday person.
     *
     * @return the age
     */
    public int getAge() {
        return age;
    }
}
