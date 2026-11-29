# CS 503 Module Six Journal

Meganoti Quinn — CS 503, Southern New Hampshire University

---

CS 503 Module Six Journal: Interfaces, Polymorphism, and Composition

As applications become more complicated, it becomes increasingly important to organize code in a way that makes it easier to change and maintain. Interfaces, polymorphism, and composition are three concepts that can help with this. Although they serve different purposes, they can also be used together to make programs more flexible without creating unnecessary dependencies between classes.

In Java, an interface defines a set of methods that a class agrees to provide. It doesn't necessarily specify how those methods should work, but it establishes what functionality other parts of the program can expect. For example, an online store might accept credit cards, gift cards, and digital wallets. A `PaymentMethod` interface could define a `processPayment()` method, and each payment class could implement that method differently. The checkout system would only need to know that the payment method supports `processPayment()`, rather than knowing all the details of each payment type.

This is also an example of polymorphism, which allows objects of different classes to be treated through a common type. If the checkout system uses a `PaymentMethod` reference, it can work with any class that implements that interface. The appropriate version of `processPayment()` is called depending on the actual object. This makes it easier to add another payment option without rewriting the checkout process.

Polymorphism and inheritance are related, but they aren't exactly alternatives to one another. Inheritance allows a class to reuse or extend the functionality of another class, while polymorphism allows different objects to be used through a common interface. One advantage of using interface-based polymorphism instead of relying on a complicated inheritance hierarchy is that classes don't have to share the same parent implementation. A gift card and a credit card might process payments very differently, so forcing them into a rigid class hierarchy could create unnecessary complications. Interfaces allow them to share the required behavior without requiring them to share all the same code.

Composition takes a different approach by building an object out of other objects instead of relying on inheritance to provide its functionality. In the online store example, a `Checkout` class could contain a `PaymentMethod` object and use it whenever a payment needs to be processed. The checkout class wouldn't need to inherit from a payment class, which wouldn't make much sense anyway. It would simply use the payment functionality provided by another object. Interfaces make this arrangement more flexible because the payment object can be replaced with a different implementation without changing how the checkout class works.

I think composition becomes especially useful in larger applications where different parts of the system need to be developed and updated independently. For instance, an online store might have separate components for payments, inventory, shipping, and customer accounts. Keeping those responsibilities separate would make it easier for developers to work on one area without affecting everything else. It would also make testing easier because a component could be tested with a substitute implementation of one of its dependencies.

Of course, using interfaces and composition everywhere could make a small program more complicated than necessary. Adding extra classes and layers of abstraction doesn't automatically improve performance, either. The main benefit is that these approaches can make a program easier to maintain and expand as its requirements change. I think the important part is understanding when the additional flexibility is useful and when a simpler design would work just as well.
