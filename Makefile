
# Java compiler
JAVAC = javac

# Java runtime
JAVA = java

# Main class
MAIN = Main

# Java source files
SOURCES = Main.java Menu.java GroceryItem.java ShoppingList.java Budget.java StateTax.java TaxCalculator.java

# Compiled class files
CLASSES = $(SOURCES:.java=.class)

# Default target
all: compile

# Compile all Java files
compile:
	$(JAVAC) $(SOURCES)

# Run the Grocery Budget Planner
run: compile
	$(JAVA) $(MAIN)

# Remove compiled class files
clean:
	rm -f *.class

# Recompile everything
rebuild: clean compile

.PHONY: all compile run clean rebuild

