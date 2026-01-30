# string-utils

**Overview**

This repository contains a small Java project for processing strings (core class `StringProcessor.java`) and a set of unit and generated tests used for evaluation and comparison (including EvoSuite-generated tests). The project is built with Maven.

**Requirements**

- **Java:** 1.8 (as configured in `pom.xml`)
- **Maven:** 3.x

**Build**

- **Clean & package:**

```
mvn clean package
```

**Tests**

- **Run all tests:**

```
mvn test
```

- **Run a single test class:**

```
mvn -Dtest=StringProcessorLLMTest test
```

- **EvoSuite tests:** the `evosuite/` directory contains generated tests (e.g. `StringProcessor_ESTest.java`). These are standard JUnit tests and are executed by `mvn test`.

- **Mutation testing (PIT):** the `pom.xml` includes a PIT plugin configuration. Run:

```
mvn org.pitest:pitest-maven:mutationCoverage
```

**Project structure**

- `StringProcessor.java` : main implementation under repository root for this assignment.
- `StringProcessorLLMTest.java` : LLM-based test included in the project root (and a copy under `llm/`).
- `evosuite/` : EvoSuite-generated test scaffolding and tests.
- `llm/` : LLM-related test sources and experiments.
- `Latex/` : LaTeX files for reporting (e.g. `comparacao_sbst_llm.tex`).
- `pom.xml` : Maven build configuration and dependencies.

**Notes & tips**

- This repository does not include a runnable main class; it is intended as a library/exercise and for testing/analysis. Use the test suite to validate behavior.
- If you need a sample runner or example usage of `StringProcessor`, tell me which API methods you want demonstrated and I can add a small `Main` class and example.

**Contributing**

If you want changes (add README sections, example runner, CI config, or to run tests locally), tell me and I will update the repository accordingly.
