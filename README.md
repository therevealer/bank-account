# Bank Account

A small Java console program for practising object-oriented programming.

## What it covers

- **`BankAccount`**: base class with account number, owner and balance, plus `deposit` and `withdraw` with input checks
- **`SavingsAccount`**: extends `BankAccount` and adds `addInterest(rate)`
- **`CurrentAccount`**: extends `BankAccount` and overrides `withdraw` to allow a 100 overdraft
- **`Main`**: creates sample accounts, then looks one up by the account number you type

Concepts: classes, encapsulation, inheritance, method overriding, `ArrayList`, `Scanner` input.

## Run it

Open the folder in IntelliJ IDEA and run `Main`, or from a terminal:

```bash
javac -d out src/*.java
java -cp out Main
```
