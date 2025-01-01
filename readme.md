# Career Connections: KindWords Co. Greeting Service

## Overview
KindWords Co. is an online service that generates personalized greeting cards and messages for special occasions, such 
as birthdays, anniversaries, holidays, and more. To stay ahead of the competition, KindWords Co. wants to create a 
flexible system that can generate different types of messages using a single, reusable codebase.

Your team lead, Jamie, explains the vision:
“Our system needs to be flexible enough to generate and handle different types of personalized messages. Whether it’s a 
warm holiday greeting, a motivational message for a friend, or a playful message for a child’s birthday, the code 
should be reusable and type-safe. By using interfaces and generics, we can make sure our system is robust and ready to 
scale as we add more types of messages in the future.”

## Your Task
You are tasked with creating a MessageGenerator interface and a GenericMessageGenerator class that implements this 
interface. Your implementation will handle different types of messages, like BirthdayMessage and HolidayMessage. You 
will also write unit tests to ensure your message generator works correctly.

You have been provided with a starter repository to begin your project.  This repo includes interfaces that outlines the 
essential features the main functionality of the service.  Additionally, it contains test files that will help you 
verify the functionality and accuracy of your code before it can be integrated into the overall application.

Interfaces and Generics are key to understanding and implementing code that is both highly cohesive and loosely coupled.
Another key component of interfaces and generics is that they exemplify the efforts of code being "reusable".  As most 
programmers are interested in seeing their services be used in as many places as possible without being re-written in 
each area, leveraging these components will be key to making you successful in your careers.

## Instructions
- accept the assignment through GitHub classroom 
- take a look at the MessageGenerator interface and read through the documentation 
- this file is located at src/main/java/edu/ensign/cs335/careerconnection/intro/MessageGenerator.java
  - note: do NOT change this class!
- open MessageGeneratorImpl and complete the code anywhere there is a TODO comment
  - this file is located at src/main/java/edu/ensign/cs335/careerconnection/MessageGeneratorImpl.java
- check your work by running mvn test
- submit your finished work to GitHub