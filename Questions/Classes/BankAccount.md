# Bank Account

**Question ID:** `Classes/BankAccount`  
**Points:** 10

## Task

Write a class named `BankAccount` that stores an owner's name and a balance. Money can be deposited and withdrawn, but the balance can never go below zero.

Your class must have:

```java
public BankAccount(String owner, double balance)   // constructor: owner and starting balance
public String getOwner()
public double getBalance()
public void deposit(double amount)
public boolean withdraw(double amount)
```

- Store the owner and balance in **private** instance variables.
- `deposit` adds `amount` to the balance. If `amount` is zero or negative, it does nothing.
- `withdraw` subtracts `amount` from the balance and returns `true`. If `amount` is zero or negative, or is more than the balance, it leaves the balance unchanged and returns `false`.
- Withdrawing the **entire** balance is allowed.
- Each `BankAccount` object keeps its own owner and balance.
- You may assume the starting balance is never negative.

### Examples

These calls run in order on the same object:

```java
BankAccount acct = new BankAccount("Ada", 100);
```

| Call                   | Returns   | Balance afterward |
|------------------------|-----------|-------------------|
| `acct.getOwner()`      | `"Ada"`   | `100.0`           |
| `acct.deposit(50)`     | (nothing) | `150.0`           |
| `acct.deposit(-20)`    | (nothing) | `150.0`           |
| `acct.withdraw(30)`    | `true`    | `120.0`           |
| `acct.withdraw(500)`   | `false`   | `120.0`           |
| `acct.withdraw(-10)`   | `false`   | `120.0`           |
| `acct.withdraw(120)`   | `true`    | `0.0`             |

## Submission

Put your file at:

```
StudentUpload/<YourName>/Classes/BankAccount/BankAccount.java
```

- The class must be `public class BankAccount`.
- Do **not** add a `package` line.
- You may add a `main` method for your own testing; the grader ignores it.
