package edu.ensign.cs335.careerconnection.intro;

/**
 *
 * @param <T>
 */
public interface MessageGenerator<T> {

    String generateMessage(T input);
}
