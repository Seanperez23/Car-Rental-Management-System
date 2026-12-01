# Car-Rental-Management-System
Java Car Rental Management System 

CAR RENTAL MANAGEMENT SYSTEM
README
Team AUTOBOTS | Team 7 | BSIT - 2110

1. Project Title
Car Rental Management System
A Java-based console application designed to manage vehicle inventory, car rentals, returns, and active rental records.

2. Project Description
The Car Rental Management System is a Java application that helps rental staff manage a fleet of vehicles. It allows users to view all cars, check available vehicles, rent a car, return a rented car, and view current rental records.
The system automatically calculates the rental cost based on the car's daily rate and the number of rental days. It also updates the availability of vehicles whenever a rental or return transaction is completed.

3. Problem Being Addressed
Managing car rentals manually can lead to difficulties in tracking available vehicles, recording rental transactions, and calculating rental costs. This project addresses the following problems:
•	Difficulty in tracking available and rented vehicles.
•	Errors in manually calculating rental costs.
•	Difficulty in monitoring active rental records.
•	Time-consuming management of vehicle information.
•	Incorrect rental transactions due to invalid inputs.

4. Project Objectives
The project aims to:
•	Display all vehicles in the fleet with their details and daily rates.
•	Show only vehicles available for rent.
•	Allow users to rent a vehicle using its Vehicle ID.
•	Accept rental periods from 1 to 30 days.
•	Automatically calculate the total rental cost.
•	Update vehicle availability after renting or returning.
•	Display current active rental records.
•	Validate user inputs to prevent invalid transactions.

5. Target Users
•	Car Rental Staff: To manage vehicles and process rental and return transactions.
•	Business Owners: To monitor vehicle availability and active rental records.
•	Rental Operators: To check vehicle information and calculate rental costs.

6. Main Features
•	View All Fleet Inventory – Displays all 10 predefined vehicles with their details, daily rates, and availability.
•	View Available Cars – Displays only vehicles that are currently available for rent.
•	Rent a Car – Allows users to select an available vehicle using its Vehicle ID and enter the rental period.
•	Automatic Rental Calculation – Calculates the total rental amount based on the daily rate and rental days.
•	Return a Car – Allows users to return a rented vehicle and update its availability.
•	View Current Rental Records – Displays all active rental transactions and their total amounts.
•	Input Validation – Handles invalid menu choices, vehicle IDs, and rental-day inputs.
•	Exit Confirmation – Asks users to confirm before exiting the application.

7. Technologies Used
•	Programming Language: Java
•	IDE: Any Java-compatible IDE or terminal
•	Data Structure: ArrayList
•	Input Handling: Scanner
•	Exception Handling: NumberFormatException
•	Version Control: Git and GitHub

8. Team Members and Roles
Team AUTOBOTS | Team Number: 7 | Section: BSIT - 2110
Team Member	Assigned Role
TOLEDO, VON BRYAN C.	To be assigned / confirmed
PEREZ, SEAN ELDWIN H.	To be assigned / confirmed
TEVES, TRISHIA	To be assigned / confirmed
ARCENO, REBECA JOY	To be assigned / confirmed
LASAC, REYNALYN	To be assigned / confirmed
Note: Update the assigned roles based on the actual contributions of each member.

9. OOP Concepts Demonstrated
•	Classes and Objects – Uses Main, Vehicle, Car, Rental, and CarRentalSystem classes to organize the program.
•	Encapsulation – Uses private fields and public getter methods to protect and access data.
•	Inheritance – The Car class extends the abstract Vehicle class.
•	Polymorphism – The Car class overrides the getVehicleType() method from Vehicle.
•	Abstraction – The Vehicle class is an abstract class that defines the getVehicleType() method.
•	Methods – Uses methods to perform operations such as renting, returning, and displaying vehicles.
•	Exception Handling – Uses NumberFormatException to handle invalid numeric inputs.
•	ArrayList – Stores vehicle information and active rental records.


10. Instructions for Running the Program
Requirements
•	Java Development Kit (JDK) installed.
•	Java-compatible IDE or command prompt.
•	Project source code files.
Steps to Run
1.	Download or clone the project repository.
2.	Open the project folder using your preferred Java IDE or terminal.
3.	Make sure all Java source files are in the correct folder.
4.	Compile the Java files using: javac *.java
5.	Run the program using: java Main
6.	The main menu will appear.
7.	Select an option by entering the corresponding number.
8.	Follow the instructions displayed by the system.

11. Sample Screenshots
Insert screenshots of the actual program execution in this section.
Screenshot 1: Main Menu
<img width="1920" height="1080" alt="Screenshot (64)" src="https://github.com/user-attachments/assets/20c57a60-8df2-4729-9321-3f778b39fef4" />
Screenshot 2: View All Fleet Inventory
<img width="1920" height="1080" alt="Screenshot (65)" src="https://github.com/user-attachments/assets/53b2cdad-f340-420e-bec7-c19ea5ffbf78" />
Screenshot 3: View Available Cars
<img width="1920" height="1080" alt="Screenshot (66)" src="https://github.com/user-attachments/assets/e7a16c09-2a36-488a-a16f-ef69aa9ef22e" />
Screenshot 4: Rent a Car
<img width="1920" height="1080" alt="Screenshot (68)" src="https://github.com/user-attachments/assets/a3caec8f-ebae-4b9a-815b-5ecd816de8aa" />
Screenshot 5: Return a Car
<img width="1920" height="1080" alt="Screenshot (69)" src="https://github.com/user-attachments/assets/c8e87847-ccca-4095-86a4-8c99e13e9e6e" />
Screenshot 6: Current Rental Records
<img width="1920" height="1080" alt="Screenshot (70)" src="https://github.com/user-attachments/assets/2c6ec2d5-bf6a-4035-a04f-805722a5dbfe" />

12. Known Limitations
•	The application only runs in the console and does not have a graphical user interface.
•	The system contains only 10 predefined vehicles.
•	Users cannot add or delete vehicles through the application.
•	The system does not include customer registration or customer information.
•	Payment processing, deposits, invoices, and receipts are not supported.
•	The application does not record rental dates, due dates, or late fees.
•	Vehicle and rental records are stored in ArrayLists and are not permanently saved.
•	All data will be lost when the program is closed.
•	Only the Car subclass is currently implemented.

13. Future Improvements
•	Develop a graphical user interface (GUI).
•	Add customer registration and information management.
•	Allow users to add, update, and delete vehicles.
•	Connect the application to a database for permanent data storage.
•	Add payment processing and receipt generation.
•	Include rental dates, return deadlines, and late fee calculations.
•	Add user accounts and login authentication.
•	Generate rental and sales reports.

15. Project Contributors
Team AUTOBOTS – BSIT 2110
This project was developed by the following team members:
9.	TOLEDO, VON BRYAN C.
10.	PEREZ, SEAN ELDWIN H.
11.	TEVES, TRISHIA
12.	ARCENO, REBECA JOY
13.	LASAC, REYNALYN
    
Course: OOP 101 – Object-Oriented Programming
Academic Year: 2026–2027
Semester: 1st Semester
