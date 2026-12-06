# ATM Interface (Java Console Application)

A console-based ATM simulation written in Java. It was built as a task from the **Oasis Infobyte Java Development** program. It uses object-oriented design to handle login, cash transactions and transfers between accounts.

## Features
- **Secure login** with User ID and PIN (3 attempts, then the card is blocked)
- **Withdraw** cash, with a check for insufficient balance
- **Deposit** cash
- **Transfer** money to another account by account number
- **Transaction history** with date, time, type, amount and the balance after each transaction
- **Input validation** for invalid, negative or non-numeric amounts

## Sample Accounts (for testing)
| User ID | PIN | Account No | Name | Balance |
|---|---|---|---|---|
| `user1` | `1234` | 1001001 | Pooja Sharma | Rs. 50,000 |
| `user2` | `2345` | 1001002 | Rahul Verma | Rs. 25,000 |
| `user3` | `3456` | 1001003 | Anita Rao | Rs. 10,000 |

> These are demo accounts only. Data is stored in memory, so it resets every time the program runs.

## Project Structure
```
ATMInterface/
├── README.md
└── src/
    └── com/oasis/atm/
        ├── Main.java          # Entry point
        ├── ATM.java           # Console menu and user interaction
        ├── Bank.java          # Stores accounts, login and transfers
        ├── Account.java       # Account data, deposit and withdraw
        └── Transaction.java   # A single transaction record
```

## OOP Concepts Used
- **Encapsulation:** all fields are private. The PIN is never exposed through a getter and is checked only by `validatePin()`.
- **Immutability:** `Transaction` objects cannot change after they are created.
- **Exception handling:** invalid amounts and low balance throw exceptions that are shown to the user as clear messages.
- **Separation of concerns:** the user interface (`ATM`), business logic (`Bank`, `Account`) and data (`Transaction`) are in separate classes.

## How to Run

**From the terminal (JDK 8 or higher):**
```
cd ATMInterface
javac -d out src/com/oasis/atm/*.java
java -cp out com.oasis.atm.Main
```

**In Eclipse:**
1. File > New > Java Project (untick "Create module-info.java").
2. Create the package `com.oasis.atm` and copy the five `.java` files into it.
3. Right-click `Main.java` > Run As > Java Application, and use the Console tab.

## Sample Menu
```
------------- ATM MENU -------------
A/C: 1001001 | Balance: Rs.50,000.00
1. Transaction History
2. Withdraw
3. Deposit
4. Transfer
5. Quit
```
