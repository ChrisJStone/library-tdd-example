# Library TDD Example

This is a small Java/Maven project that demonstrates the basic test-driven
development loop:

1. Write a test for the next behavior.
2. Run the test and watch it fail.
3. Write the smallest amount of production code needed to pass.
4. Run the test again and watch it pass.
5. Commit each step so the history shows the process.

## Running the Tests

From the project root, run:

```bash
mvn test
```

The project uses JUnit 5 for tests.

## What This Project Builds

The current production class is `Book`.

Right now, a book can:

- be created
- store a title
- return that title

The tests for that behavior are in:

```text
src/test/java/com/chrisstone/library/BookTest.java
```

The production code is in:

```text
src/main/java/com/chrisstone/library/Book.java
```

## Reading the Commit History

The commit history is part of the lesson. Each TDD step was committed
separately so you can inspect the project at each point.

Useful commands:

```bash
git log --oneline
git show <commit>
```

The first TDD loop:

```text
test(book): add failing book creation test
feat(book): add minimal Book class
```

The second TDD loop:

```text
test(book): require title storage
feat(book): store title
```

The test commits show the red step. The feature commits show the green step.
