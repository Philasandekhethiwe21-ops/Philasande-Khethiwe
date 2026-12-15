# GymFlex Fitness Membership System

## 1. Project Description

The **GymFlex Fitness Membership System** is a Java console application for **BICT122 Practical Assignment 2**. GymFlex Fitness Centre offers monthly memberships to its clients, and the program lets a client sign up, calculates the membership fee and shows whether the client qualifies for premium status.

The project is built as **three classes** and contains **two separate programs** that share the same `Membership` class:

- **Step 1A:** `MembershipMenu` is a procedural program that uses static methods.
- **Step 1B:** `Membership` is the data class that holds membership information.
- **Step 1C:** `MembershipDemo` reworks the Step 1A program to use a `Membership` object.

Concepts demonstrated:

- Classes and objects
- Constructor overloading
- Encapsulation (private fields, getters and setters)
- `public final static` constants
- Static methods and method calls between classes
- Input validation with loops
- Exception handling (`try...catch`)
- Conditional statements and calculations

---

## 2. Membership Rules

| Rule | Value |
|---|---|
| Fee per month | R450.00 |
| Premium cutoff | 12 months or more |
| Total fee | Number of months × fee per month |
| Company motto | `Fit for Life, Every Day!!` |

Both values are stored as constants in the `Membership` class:

```java
public static final double FEE_PER_MONTH = 450.00;
public static final int PREMIUM_CUTOFF = 12;
```

---

## 3. Project Structure

```text
Group Assignment 1/
├── README.md
└── src/
    ├── MembershipMenu.java    (Step 1A, has main())
    ├── Membership.java        (Step 1B, no main())
    └── MembershipDemo.java    (Step 1C, has main())
```

| Class | Has `main()` | Responsibility |
|---|---|---|
| `MembershipMenu` | Yes | Collects the name and months, shows the motto, calculates and displays the total fee with a premium message |
| `Membership` | No | Stores the member ID, months and total fee, and provides constructors, setters, getters and `isPremium()` |
| `MembershipDemo` | Yes | Collects the name, member ID and months, creates a `Membership` object and displays the full membership details |

---

## 4. MembershipMenu.java (Step 1A)

`main()` contains exactly **four executable statements**, each calling a method:

```java
String fullName = getFullName();
int months = getMonths();
displayMotto();
System.out.printf("%nMember: %s%nTotal membership fee: R%.2f%n%s%n",
    fullName, calculateTotalFee(months), getPremiumMessage(months));
```

| Method | Type | Purpose |
|---|---|---|
| `getFullName()` | `public static String` | Prompts for name and surname and returns the full name |
| `getMonths()` | `public static int` | Prompts for months and re-prompts until the value is greater than zero |
| `displayMotto()` | `public static void` | Displays the company motto |
| `calculateTotalFee(int months)` | `public static double` | Returns months × fee per month |
| `getPremiumMessage(int months)` | `public static String` | Returns whether the client qualifies for premium status |

---

## 5. Membership.java (Step 1B)

### Fields

```java
public static final double FEE_PER_MONTH = 450.00;
public static final int PREMIUM_CUTOFF = 12;

private String memberID;
private int months;
private double totalFee;
```

The member ID is a `String` because GymFlex IDs look like `GF204`. The fields are private to demonstrate **encapsulation**.

### Constructors (overloaded)

```java
public Membership()                              // default: ID "", months 0, fee 0.0
public Membership(String memberID, int months)   // sets the ID and months; the fee is calculated automatically
```

### Setters

- `setMemberID(String memberID)`
- `setMonths(int months)` sets the months and calculates `totalFee = months × FEE_PER_MONTH` every time it is called.

There is **no `setTotalFee()`** because the fee must always be calculated from the number of months, not entered manually.

### Getters

- `getMemberID()`
- `getMonths()`
- `getTotalFee()`

### Premium status

```java
public boolean isPremium()
{
    return months >= PREMIUM_CUTOFF;
}
```

---

## 6. MembershipDemo.java (Step 1C)

`MembershipDemo` uses `MembershipMenu` as its starting point and makes these changes:

- Adds `getMemberID()`, which asks for a whole number greater than zero and returns it as a `String` with the `GF` prefix (for example `GF204`).
- Creates a `Membership` object with the parameterised constructor:

  ```java
  Membership member = new Membership(memberID, months);
  ```

- Calls the motto method with the class name in front, because it lives in another class:

  ```java
  MembershipMenu.displayMotto();
  ```

- `displayMembershipDetails(Membership member)` receives the object as a parameter and shows the member ID, months, fee per month, total fee and premium status. It uses the getters and `isPremium()` and does not recalculate any logic.
- `getMonths()` wraps the input in a `try...catch` block that catches the exception, shows a friendly message and asks again.

---

## 7. Input Validation and Exception Handling

| Input | Rules |
|---|---|
| Name and surname | Cannot be empty and must contain letters only (spaces, apostrophes and hyphens allowed) |
| Member ID number | Must be a whole number greater than zero |
| Number of months | Must be a whole number greater than zero |

Each input method uses a loop, so the user is asked again until the value is valid. Text such as "five" instead of 5 causes a `NumberFormatException` from `Integer.parseInt()`. The program catches it, shows a message and re-prompts instead of crashing:

```java
try
{
    months = Integer.parseInt(input.nextLine().trim());
    ...
}
catch (NumberFormatException e)
{
    System.out.println("Invalid input. Please enter a valid whole number (e.g. 5, not \"five\").");
}
```

---

## 8. Sample Output

```text
Enter your name: Langa
Enter your surname: Mkhize
Enter your member ID number: 204
Enter the number of months you want to sign up for: 12

Welcome, Langa Mkhize!

Fit for Life, Every Day!!

----- GYMFLEX MEMBERSHIP DETAILS -----
Member ID: GF204
Number of Months: 12
Fee per Month: R450.00
Total Fee: R5400.00
Premium Status: Yes - Member qualifies for premium status.
```

---

## 9. How to Compile and Run

1. Open a terminal in the `src` folder, where the three `.java` files are kept together.
2. Compile them together:

   ```bash
   javac *.java
   ```

3. Run either program:

   ```bash
   java MembershipMenu     # Step 1A
   java MembershipDemo     # Step 1C
   ```

All three files must be compiled together because both programs use the `Membership` class, and `MembershipDemo` also calls `MembershipMenu.displayMotto()`.

**Requirements:** Java Development Kit (JDK) and a terminal, Visual Studio Code, or any Java IDE.

---

## 10. Author

**Java Programming Group X**

**GymFlex Motto:** *Fit for Life, Every Day!!*
