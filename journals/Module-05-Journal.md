# CS 503 Module Five Journal

Meganoti Quinn — CS 503, Southern New Hampshire University

---

Module Five Journal: Design Patterns in Object-Oriented Programming

The three design patterns I researched were the Singleton, the Adapter, and the Observer. Each of these design patterns can be used in situations that require slightly different implementations. All three could be helpful in streamlining processes in an application and make the code easier to maintain.

Singleton is a creational design pattern that can be helpful for streamlining resource usage by making sure there is only ever one instance of a particular object. An example of a situation that this pattern might be helpful for would be if there was a settings object that contains information that is needed in many different places throughout the application. Instead of each object that needs the information from the settings object creating their own instance and risking using different settings, the Singleton design pattern would make sure that everyone was using the same instance (Refactoring.Guru, n.d.-c). One potential drawback of this pattern is that it can make testing harder because of the dependency that it creates. It would also need to be implemented in a thread-safe way if it was intended to be used or modified by multiple threads (Refactoring.Guru, n.d.-c). I could imagine situations in which Singleton would be helpful, but it seems like it would only be appropriate in limited cases.

Adapter is a structural design pattern that allows objects with incompatible interfaces to be able to work together by acting as a translator between them (Refactoring.Guru, n.d.-a). For example, say that an inventory application needed to integrate with a shipping service. The inventory application was expecting a method called createShipment() but the shipping service’s API only had a method called submitDeliveryRequest(). An Adapter could be used in this situation to allow the inventory application to use the shipping service without needing to change any of the code already written (Refactoring.Guru, n.d.-a). I can imagine this pattern would be helpful in a lot of situations that required working with third-party libraries or older systems that can’t necessarily be easily modified. It could help with streamlining development and potentially saving time and resources. If a different shipping service was needed in the future, the Adapter pattern would allow the application to integrate the new service with as few changes as possible, potentially saving even more time and resources. This pattern could have a slight performance hit because of the extra layer of communication, but that could be outweighed by the amount of extra work that would be required without using the pattern.

The last pattern that I researched was the Observer pattern, a behavioral design pattern that allows an object to notify other objects when something happens (Refactoring.Guru, n.d.-b). An example of this might be a situation in which an online store application needed to have up-to-date product availability information in multiple different places. The actual object that keeps track of the inventory could notify all of the objects that need the inventory information when the information changes, instead of those objects needing to poll for updated information on a set schedule (Refactoring.Guru, n.d.-b). This pattern could potentially save performance resources in that situation because it would avoid the application from doing work to get information that it already knows hasn’t changed. There could be some extra work needed to notify all of the observers if there were a large number of them, though (Refactoring.Guru, n.d.-b).

Overall, it seems like each of these patterns could be helpful in certain situations. I can see how using them in the appropriate situations could make an application easier to maintain and potentially more efficient. I can also see how using them in situations that they aren’t necessarily meant for could complicate an application and make it harder to maintain. I think this highlights the importance of taking the time to figure out the best way to approach a situation. Blindly using patterns because they are available options wouldn’t necessarily be the best course of action.

References

Refactoring.Guru. (n.d.-a). Adapter. https://refactoring.guru/design-patterns/adapter

Refactoring.Guru. (n.d.-b). Observer. https://refactoring.guru/design-patterns/observer

Refactoring.Guru. (n.d.-c). Singleton. https://refactoring.guru/design-patterns/singleton
