# hello-world

A small Java program, built with Maven and ready to run in GitHub Codespaces.

## Run it in a codespace

1. Click **Fork**, then **Create fork**.
2. In your fork, click **Code** > **Codespaces** > **Create codespace on main**.
3. Wait for setup to finish, then run this in the terminal:

```bash
mvn -q compile exec:java
```

You should see:

```
Hello, World!
```

## Commands

| Task | Command |
| --- | --- |
| Run the program | `mvn -q compile exec:java` |
| Run it with a name | `mvn -q compile exec:java -Dexec.args="Ada"` |
| Run the tests | `mvn test` |
| Build the jar | `mvn package` |
| Run the jar | `java -jar target/hello-world-1.0.0.jar` |

## Files

- `src/main/java/edu/example/hello/HelloWorld.java`: the program
- `src/test/java/edu/example/hello/HelloWorldTest.java`: the JUnit tests
- `pom.xml`: the Maven build
- `.devcontainer/devcontainer.json`: the codespace setup (Java 21, Maven, VS Code Java extensions)

To run it on your own computer instead, install JDK 21 and Maven and use the same commands.
