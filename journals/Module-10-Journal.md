# CS 503 Module Ten Journal

Meganoti Quinn — CS 503, Southern New Hampshire University

---

CS 503 Module 10 Journal

One of the more frustrating aspects of this course was the amount of time I could spend trying to figure out why something wasn't working, only to find out that the problem was something relatively small. At different  times the issue wasn't even with the logic of my code. more-so, to do with the development environment, where the file was placed, or how something was named. The problem that made this frustrating, at times,  was trying to determine where the problem actually originated. When I change something without understanding why it needs to be changed, It doesn't really teach me anything.

During my time working on the Animal Controller assignment. Something as simple as getting the application to display “Animal controller started!” required me to work through several issues. The output itself wasn't complicated. coordinating everything to work together so that the output could be produced was the complicated part. This required me to look at each file seperatelyto see  how they were connected, and whether they were where they needed to be.

The Vehicle Inventory project helped  me put several of the concepts we learned into perspective. An example, a car, a boat, and a plane are all vehicles. Why would I need to repeatedly write the same information for each item when they already have certain things in common? Inheritance really allowed me to establish those common characteristics in the Vehicle class while still allowing each type of vehicle to have its own  individual characteristics.

Polymorphism allowed me to work with those different vehicles inside of the same inventory I didn't have to treat each one as an entirely separate entity. Composition was another concept used consistently throughout the project. The controller worked with the view and the DAO rather than trying to perform all of their functions itself. Divide and conqure. Looking these issues from that perspective, it started to make sense  that I had to separate responsibilities instead of expecting one class to do everything.

The MVC and DAO patterns, two of the more practical concepts covered in this course. With the Vehicle Inventory project, I separated what the user sees from what happens behind the scenes. The view was responsible for presenting information, at the same time the controller handled the communication between the different parts of the application. The DAO handled access to the inventory information, including adding, retrieving, updating, and removing vehicles.

Think about what would happen if I decided later that I wanted to store the inventory in a database instead of an ArrayList. The way the information is stored would change, but just because that changed doesn't for sure say that the way the user interacts with the application has to change. If the current interface is maintained, much of the remaining code could stay the same.

The value in how we were taught to structure our assignments isn't just about getting an application to work at the time it is written. Ask yourself what happens six months later when something needs to be added or changed? How much of the original code would need to be modified to accommodate that change?

Having smaller sections of code  that coinside with specific responsibilities makes it easier to identify where a problem exists. It also reduces the need to repeatedly write code that already
