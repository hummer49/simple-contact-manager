Java Beginner Project: Simple Contact Manager
Project Description
The goal of this project is to build a minimal console application for managing a small list of contacts. This exercise is designed to quickly familiarize you with core Java syntax, Object-Oriented Programming (OOP) principles, and fundamental data structures.

Key Components
The Contact Class:

This class must be defined with three private fields (instance variables) to represent a contact:

    name (String)

    phoneNumber (String)

    email (String)

It must include a constructor to initialize a new Contact object with values for all three fields.

Implement public getter methods for each field (e.g., getName()).

Override the toString() method so that when a Contact object is printed, it returns a neatly formatted string containing all of its information.

The ContactManager Class (Main Logic):

This class will contain the main method where your application starts.

It must initialize and utilize a dynamic Java List (specifically, an ArrayList implementation) to store the created Contact objects.

Input Handling: Use the Scanner class to accept input from the user (Name, Phone, Email) for a new contact.

Functionality:

Implement a method (e.g., addContact()) that prompts the user for the required contact details, creates a new Contact object, and adds it to the ArrayList.

Implement a method (e.g., displayContacts()) that iterates over the ArrayList and prints the details of every stored contact using the enhanced toString() method.

Execution: In the main method, call the addContact() method at least twice to populate the list, and then call displayContacts() to show the result.

Learning Focus
OOP: Class definition, instance fields, constructors, encapsulation (using private), and method overriding (toString()).

Data Structures: Using and managing the ArrayList class.

I/O: Utilizing the Scanner class to read console input.

Syntax: Familiarity with Java's variable declaration, method signatures, and basic loop constructs (like the enhanced for loop).

Good luck! This should be a great first exercise to warm up your Java muscles.