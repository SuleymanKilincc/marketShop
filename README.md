# Market Shop

A console shop with five categories (drinks, breads, meats, vegetables and sauces). It prints the menu with prices, then lets you add products by name to a cart until you type `done`, and shows the running total after each item. Written while learning two-dimensional arrays and nested loops in Java.

```text
Please enter the name of the product you want to add to the cart.
You can type 'done' to finish shopping.
cola
-> cola added to the cart. New Total: 2.0$
```

## Run

Needs JDK 8 or later. It is an IntelliJ IDEA project, or from a terminal:

```bash
cd marketshop
javac -d out src/Main.java
java -cp out Main
```

## Known issues

- Prices are stored as `double`, so some totals show rounding noise. Money should be stored in whole cents.

---

One of my first Java exercises, kept as a record of where I started. My current projects are on my [GitHub profile](https://github.com/SuleymanKilincc).
