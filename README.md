# Java Design Patterns - Learning Roadmap

A focused guide to master the most important design patterns in Java for long-term retention.

---

## Creational Patterns (Object Creation)

### 1. Singleton
- **Purpose**: Ensure only one instance exists
- **Use Cases**: Database connections, loggers, configuration managers
- **Key Concept**: Private constructor + static instance

### 2. Factory Method
- **Purpose**: Create objects without specifying exact class
- **Use Cases**: Shape factory, document creator, UI component factory
- **Key Concept**: Delegate object creation to subclasses

### 3. Builder
- **Purpose**: Construct complex objects step-by-step
- **Use Cases**: Building a house, pizza with toppings, HTTP requests
- **Key Concept**: Separate construction from representation

### 4. Prototype
- **Purpose**: Clone objects instead of creating new
- **Use Cases**: Copy documents, game characters, database records
- **Key Concept**: Clone() method for object copying

---

## Structural Patterns (Object Composition)

### 1. Adapter
- **Purpose**: Make incompatible interfaces work together
- **Use Cases**: Power adapter, media player, legacy system integration
- **Key Concept**: Wrap incompatible interface with compatible one

### 2. Decorator
- **Purpose**: Add behavior to objects dynamically
- **Use Cases**: Coffee with milk/sugar, text formatting, I/O streams
- **Key Concept**: Wrap object to add new functionality

### 3. Facade
- **Purpose**: Simplify complex subsystems with unified interface
- **Use Cases**: Home theater system, compiler, complex API wrapper
- **Key Concept**: Single simple interface to complex subsystem

### 4. Proxy
- **Purpose**: Control access to objects
- **Use Cases**: Lazy loading images, security proxy, remote objects
- **Key Concept**: Placeholder that controls access to real object

---

## Behavioral Patterns (Object Interaction)

### 1. Observer
- **Purpose**: Notify multiple objects about state changes
- **Use Cases**: YouTube subscriptions, stock market updates, event listeners
- **Key Concept**: One-to-many dependency between objects

### 2. Strategy
- **Purpose**: Switch algorithms at runtime
- **Use Cases**: Payment methods, sorting strategies, compression algorithms
- **Key Concept**: Encapsulate algorithms in separate classes

### 3. Template Method
- **Purpose**: Define skeleton, let subclasses override steps
- **Use Cases**: Cooking recipe, data mining, game AI
- **Key Concept**: Abstract class defines structure, subclasses fill details

### 4. Command
- **Purpose**: Encapsulate requests as objects
- **Use Cases**: Undo/redo, remote control buttons, job queues
- **Key Concept**: Turn requests into standalone objects

### 5. State
- **Purpose**: Change behavior based on internal state
- **Use Cases**: Vending machine, traffic light, TCP connection
- **Key Concept**: Object changes behavior when state changes

---

## Learning Strategy for Long-term Retention

### Master Each Pattern By:

1. **Code It 3+ Times** - Write implementation from scratch without looking
2. **Teach It** - Explain out loud as if teaching someone else
3. **Find It** - Identify in real codebases (Spring, Android, Java libraries)
4. **Analogize It** - Create your own real-world analogy
5. **Apply It** - Solve a practical problem using the pattern

### Recommended Pace:
- **One pattern per week** - Master completely before moving to next
- **Review previous patterns** - Spend 15 minutes daily reviewing past patterns
- **Build projects** - Combine multiple patterns in real applications

---

## Additional Resources

- **Books**: "Head First Design Patterns", "Gang of Four" (GoF)
- **Practice**: LeetCode, HackerRank design pattern problems
- **Real Examples**: Study Spring Framework, Java Collections, Android SDK

---

## Progress Tracker

- [ ] Singleton
- [ ] Factory Method
- [ ] Builder
- [ ] Prototype
- [ ] Adapter
- [ ] Decorator
- [ ] Facade
- [ ] Proxy
- [ ] Observer
- [ ] Strategy
- [ ] Template Method
- [ ] Command
- [ ] State

---

**Total Time Investment**: ~13 weeks (1 pattern/week)  
**Daily Commitment**: 1-2 hours practice + 15 min review