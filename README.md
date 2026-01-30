# Exercism Clojure Learning Journey

A collection of [Exercism](https://exercism.org) exercises solved to learn and master Clojure concepts through hands-on practice.

## 🎯 Project Goal

This repository serves as a structured learning path to understand Clojure's core concepts, functional programming principles, and idiomatic practices by solving progressively challenging exercises from the Exercism Clojure track.

## 📚 What is Exercism?

Exercism is a free, open-source coding platform that provides exercises with mentorship to help developers improve their programming skills. The Clojure track offers a comprehensive curriculum covering fundamental to advanced concepts.

## 🗂 Project Structure

Each exercise is contained in its own directory with the following structure:

```
exercise-name/
├── src/               # Source code (your solutions)
├── test/              # Test files
├── deps.edn           # Clojure dependencies
├── project.clj        # Leiningen project file
├── README.md          # Exercise instructions
├── HELP.md            # Help and resources
├── HINTS.md           # Hints for solving (if available)
└── .exercism/         # Exercism metadata
```

## 🏃 Exercises Completed

- [x] **hello-world** - Introduction to Clojure basics
- [x] **lucians-luscious-lasagna** - Functions and arithmetic
- [x] **bird-watcher** - Sequences and collections
- [x] **cars-assemble** - Conditionals and numbers

## 🧠 Clojure Concepts Covered

Through these exercises, the following Clojure concepts are explored:

- **Functions**: `defn`, function definitions, arity
- **Data Structures**: vectors, lists, maps, sets
- **Sequences**: `first`, `rest`, `nth`, `take`, `drop`, `map`, `filter`, `reduce`
- **Conditionals**: `if`, `when`, `cond`, `case`
- **Arithmetic**: basic operations, numeric types
- **Immutability**: working with immutable data structures
- **Higher-order Functions**: functions as first-class citizens
- **Lazy Sequences**: efficient data processing
- **Destructuring**: pattern matching in function parameters

## 🚀 Running the Exercises

### Prerequisites

- [Clojure CLI tools](https://clojure.org/guides/getting_started) or [Leiningen](https://leiningen.org/)
- Java 8 or higher

### Running Tests

Navigate to an exercise directory and run:

```bash
# Using Clojure CLI
clojure -X:test

# Using Leiningen
lein test
```

### REPL Development

Start a REPL session to experiment interactively:

```bash
# Using Clojure CLI
clojure

# Using Leiningen
lein repl
```

## 📖 Learning Resources

- [Clojure Official Documentation](https://clojure.org/)
- [ClojureDocs](https://clojuredocs.org/) - Community-powered documentation with examples
- [Clojure for the Brave and True](https://www.braveclojure.com/) - Free online book
- [Exercism Clojure Track](https://exercism.org/tracks/clojure)

## 🛠 Development Tools

This project uses:

- **clj-kondo**: Linting and static analysis
- **LSP**: Language Server Protocol support for IDE integration
- **Calva**: Clojure & ClojureScript extension for VS Code (REPL integration)

## 📝 Notes

Each exercise focuses on specific Clojure concepts. The exercises are designed to be solved sequentially, building upon previously learned concepts. Solutions prioritize clarity and idiomatic Clojure style.

## 🎓 Progress Tracking

This repository tracks progress through the Exercism Clojure syllabus, documenting the journey from beginner to proficient Clojure developer. Each solution represents both a working implementation and a learning milestone.

---
