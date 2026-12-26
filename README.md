# dcit201-assigmnet1-java-<22491125>
**Name:** <Asamoah Joana Twenewaa>
**Student ID:** <22491125>
**Repository:** https://github.com/Ja-T143/dcit201-assigmnet1-java--22491125-.git
QUEASTION 1
**how to run*
open a terminal in the folder and run
cd q1-encapsulation
javac *.java
java WalletTest
**Why no `setBalance()` and no `getPin()`?**

Encapsulation means the class protects its own data and only allows changes through methods that check the rules. If there was a `setBalance()`, any code could set the balance to any value, including a negative amount or a huge amount, without going through `deposit()`, `withdraw()` or the daily limit check. The balance must only change through those methods, so no setter is provided.

There is no `getPin()` because exposing the PIN would let other code read the secret and then call `withdraw()` or `changePin()` as if it were the owner. The PIN is only compared inside the class and changed through `changePin()`, which requires the old PIN.

**What could go wrong if `balance` were public?**

If `balance` were public, any class could write `wallet.balance = 1000000;` or `wallet.balance = -50;` directly. That would break every rule: money could be created from nothing, the daily limit could be bypassed, the transaction count would not match reality, and the wallet could go negative. The class could no longer guarantee that its rules are respected.
***(used deepseek to explain concepts and errors only)***
QUESTION 2
*class hierarcy*
vehicle
├── Trotro
├── Taxi
└── IntercityBus
└── VipBus
**Compiler error when overriding `getRegistrationNumber()` in Taxi:**
 getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
public String getRegistrationNumber()
overridden method is final

`getRegistrationNumber()` is declared `final` in `Vehicle`, which means it cannot be overridden by any subclass. The compiler stops this because the registration number is meant to be fixed for every vehicle and subclasses should not change how it is returned. Remove the method from `Taxi` after capturing the error
QUESTION 3

**Compile-time polymorphism:**

The two overloaded `calculateBonus` methods in `Payroll`:

- `calculateBonus(Employee e)`
- `calculateBonus(Employee e, double percent)`

The compiler decides which method to call based on the arguments. This is method overloading.

**Run-time polymorphism:**

The `Employee[]` array calling `calculatePay()`, `getRole()` and `toString()`. The actual object type (Salaried, Hourly, Commission, Intern) decides which version runs at run time. This is method overriding.

**Why each employee prints the correct role even though the array type is `Employee[]`:**

`Employee.toString()` calls `getRole()` and `calculatePay()` instead of using the fields directly. Java uses dynamic dispatch, so the subclass version of these methods runs for each object. That is why Kofi prints "Hourly", Esi prints "Commission" and Yaw prints "Intern", even though they are all stored in an `Employee[]` array.
QUESTION 4

**Compiler error when trying `new Notification(...)`:**
NotificationTest.java:10: error: Notification is abstract; cannot be instantiated
Notification n = new Notification("0241234567", "Hello");


`Notification` is declared `abstract`, so it cannot be created directly with `new`. It is only a general idea of a notification and does not know how a specific channel works. The three abstract methods `getChannel()`, `isValidRecipient()` and `getCost()` must be implemented by a subclass such as `SmsNotification`, `EmailNotification` or `PushNotification`.

**Why `Notification` is an abstract class while `Schedulable` is an interface:**

`Notification` is an abstract class because it has shared fields (`recipient`, `message`), a constructor, shared getters and a shared `send()` method. An abstract class can hold state and shared code, which all notification types need.

`Schedulable` is an interface because it only describes one ability — being scheduled — with the single method `schedule(String dateTime)`. Not every notification can be scheduled (`PushNotification` is not `Schedulable`), and an interface lets a class implement that ability without being part of a special class hierarchy. Interfaces are for abilities; abstract classes are for shared identity and shared code.

**<used deepseek to explain errors and concepts>


22491125
Asamoah Joana Twenewaa