Campus QuickServe Ordering System
Problem Description

The Campus QuickServe Ordering System is a Java prototype application created for a campus food vendor. The program captures customer and order information using JOptionPane GUI dialogs, performs the necessary calculations, and displays a formatted receipt.

The system collects the following information:

Customer name

Student number

Item ordered

Quantity

Price per item

It then calculates:

Subtotal

Discount (10% if the quantity is greater than 3)

VAT (15%)

Final total

The final result is displayed as a formatted receipt.

Program Structure
Order Class

The Order class stores order information and performs the required calculations.

Attributes

customerName

studentNumber

itemOrdered

quantity

pricePerItem

Constant

VAT_RATE = 0.15

Methods

calculateSubtotal()

calculateDiscount()

calculateVAT()

calculateTotal()

QuickServeApp Class

The QuickServeApp class is the main class that runs the application.

Its responsibilities include:

Collecting user input using JOptionPane

Creating an Order object

Calling calculation methods

Displaying the final receipt

How I Approached the Problem

I started by creating the GitHub repository and setting up the project structure. I then designed the Order class to store the order information and handle all calculations. After that, I used JOptionPane dialogs to collect input from the user.

Next, I implemented methods to calculate the subtotal, discount, VAT, and final total. Finally, I formatted and displayed the receipt to the user.

OOP Concepts Used

Class vs Object
The Order class acts as a blueprint for creating order objects. An object of this class is created in the QuickServeApp class.

Encapsulation
The variables in the Order class are declared as private and accessed through getter methods to protect the data.

Constants
A constant VAT_RATE is used to store the VAT value (15%) so that it remains unchanged throughout the program.

Methods
Separate methods are used to perform calculations. This improves code organisation and readability.