# Manipulation of strings in Python
my_string = "Hello, World!"
my_name = "John Doe"

my_string_plus_name = my_string + " My name is " + my_name
print(my_string_plus_name)  # Output: Hello, World! My name is John Doe

# Measuring the length of a string
string_length = len(my_string)
print("Length of my_string:", string_length)  # Output: Length of my_string: 13

# Accessing characters in a string
first_character = my_string[0]
print("First character of my_string:", first_character)  # Output: First character of my_string: H
print("Last character of my_string:", my_string[-1])  # Output: Last character of my_string: !

# Slicing a string
sliced_string = my_string[7:12]
sliced_string2 = my_string[7:]  # Slicing from index 7 to the end
sliced_string3 = my_string[:5]  # Slicing from the start to index 5
sliced_string4 = my_string[:]  # Slicing the entire string
sliced_string5 = my_string[::2]  # Slicing with a step of 2
sliced_string6 = my_string[::-1]  # Reversing the string
print("Sliced string:", sliced_string)  # Output: Sliced string: World
print("Sliced string from index 7 to end:", sliced_string2)  # Output: Sliced string from index 7 to end: World!
print("Sliced string from start to index 5:", sliced_string3)  # Output: Sliced string from start to index 5: Hello
print("Sliced entire string:", sliced_string4)  # Output: Sliced entire string: Hello, World!
print("Sliced string with step of 2:", sliced_string5)  # Output: Sliced string with step of 2: Hlo ol!
print("Reversed string:", sliced_string6)  # Output: Reversed string: !

# String methods
upper_string = my_string.upper()
print("Uppercase string:", upper_string)  # Output: Uppercase string: HELLO, WORLD!

lower_string = my_string.lower()
print("Lowercase string:", lower_string)  # Output: Lowercase string: hello, world!

titled_string = my_string.title()
print("Titled string:", titled_string)  # Output: Titled string: Hello, World!

capitalized_string = my_string.capitalize()
print("Capitalized string:", capitalized_string)  # Output: Capitalized string: Hello, world!

stripped_string = "   Hello, World!   ".strip()
print("Stripped string:", stripped_string)  # Output: Stripped string: Hello, World!

replaced_string = my_string.replace("World", "Python")
print("Replaced string:", replaced_string)  # Output: Replaced string: Hello, Python!

counted_string = my_string.count("o")
print("Count of 'o' in my_string:", counted_string)  # Output: Count of 'o' in my_string: 2

finded_index = my_string.find("World")
print("Index of 'World' in my_string:", finded_index)  # Output: Index of 'World' in my_string: 7

# Escape Caracters in strings
quoted_string = "He said, \"Hello, World!\""
print("Quoted string:", quoted_string)  # Output: Quoted string: He said, "Hello, World!"

newline_string = "Hello,\nWorld!"
print("Newline string:\n", newline_string)  # Output: Newline string:
# Hello,
# World!

tabbed_string = "Hello,\tWorld!"
print("Tabbed string:", tabbed_string)  # Output: Tabbed string: Hello,    World!

# Formatted strings (f-strings)
age = 30
formatted_string = f"My name is {my_name} and I am {age} years old."
print("Formatted string:", formatted_string)  # Output: Formatted string: My name is John Doe and I am 30 years old.

# Expressions inside f-strings
a = 5
b = 10
expression_string = f"The sum of {a} and {b} is {a + b}."
print("Expression string:", expression_string)  # Output: Expression string: The sum of 5 and 10 is 15.

# Method calls inside f-strings
name_length_string = f"My name has {len(my_name)} characters."
print("Name length string:", name_length_string)  # Output: Name length string: My name has 8 characters.
