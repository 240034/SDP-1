# Book-Builder
Assignment 1
# Book.Builder (Assignment #1)

## Main goal
Implement the Builder design pattern for the product `Book`.

## Product
The `Book` class has the following components:
- `title` (title of the book)
- `author` (author of the book)
- `pages` (number of pages)
- `hardcover` (true/false — whether the book has a hardcover)

## Implementation
- A static inner class `Builder` was used.  
- Builder methods return `this`, which allows **method chaining**.  

## Example usage
```java
Book book3 = new Book.Builder()
        .setTitle("Игрок")
        .setAuthor("Ф.М.Достоевский")
        .setPages(343)
        .setHardcover(false)
        .build();

System.out.println(book3);

Book [title=Игрок, author=Ф.М.Достоевский, pages=343, hardcover=false]
