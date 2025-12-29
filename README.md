**A. Project Overview**

    The Vehicle Management System is an application created to demonstrate such OOP principles as 
    inheritance, abstraction, composition, and polymorphism. This program models different types of
    vehicles: Car, Motorcycle and Truck. As some of the vehicles features are alike, they
    inherit from an abstract Vehicle class. Each Vehicle has a Driver, who can drive more than one
    vehicle.

    Inheritance: Car, Motorcycle and Truck extend Vehicle
    Composition: Each Vehicle object has a Driver object
    Abstraction: Vehicle class contains abstract methods

**B. Class Hierarchy**
    
    Superclass is a class that gives the ability to inherit features from one class
    to another. Subclasses are classes that inherit from superclasses. the classes
    have a parent-child relationship.

    Overriden methods are: startEngine(), displayInfo(), and stopEngine(). They have
    the same function for every subclass, but at the same time they need different,
    unique description, so the subclasses override the same method that is given
    from superclass. For example, startEngine() includes Car in the Car subclass,
    and Motorcycle in the Motorcycle subclass.

    Most of the classes fields have private access modifiers, as it prevents other classes
    from changing important data directly, which ensures data safety. In Vehicle,
    brand and year are protected as they need to be inherited by subclasses. The public
    access modifier is used for methods, getters. These methods are meant to be used
    outside of the class.

**C. Instructions to Compile and Run**

    Compile all files:

    javac *.java

    Compile individual files:

    javac Vehicle.java
    javac Driver.java
    javac Car.java
    javac Motorcycle.java
    javac Truck.java
    javac Main.java

    Run files:

    java Main


**D. Screenshots**

    Screenshots are provided in docs/screenshots/. They contain execution of the main
    program and of the Test program which was written by AI to ensure correct
    program execution.

**E. Reflection Section**

    Inheritance was useful in this project because it prevented repeating code. Multiple
    classes used the same methods, which is why they became subclasses of one class and
    inheritated needed methods. With method overriding, it was possible to customize
    each inherited method, as each subclass was a different type of vehicle, which was
    emphasized with method overriding. 

    Using protected access modifier on certain fields instead of private exposed them 
    within the package, but default access was avoided as it would limit usability
    across packages and cause confusion in larger projects. Understanding 
    access modifiers helped improve encapsulation and implement inheritance.
    