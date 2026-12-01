# Rectangle

**Question ID:** `Classes/Rectangle`  
**Points:** 10

## Task

Write a class named `Rectangle` that stores a width and a height and can report its perimeter and area.

Your class must have:

```java
public Rectangle(double width, double height)   // constructor
public double getWidth()
public double getHeight()
public double getPerimeter()                     // 2 * (width + height)
public double getArea()                          // width * height
```

- Store the width and height in **private** instance variables.
- Each `Rectangle` object keeps its own width and height. Creating a second rectangle must not change the first one.

### Examples

```java
Rectangle r = new Rectangle(3, 4);
r.getWidth();      // 3.0
r.getHeight();     // 4.0
r.getPerimeter();  // 14.0
r.getArea();       // 12.0
```

| Rectangle                    | `getPerimeter()` | `getArea()` |
|------------------------------|------------------|-------------|
| `new Rectangle(3, 4)`        | `14.0`           | `12.0`      |
| `new Rectangle(5, 5)`        | `20.0`           | `25.0`      |
| `new Rectangle(2.5, 1.5)`    | `8.0`            | `3.75`      |
| `new Rectangle(0, 7)`        | `14.0`           | `0.0`       |

## Submission

Put your file at:

```
StudentUpload/<YourName>/Classes/Rectangle/Rectangle.java
```

- The class must be `public class Rectangle`.
- Do **not** add a `package` line.
- You may add a `main` method for your own testing; the grader ignores it.
