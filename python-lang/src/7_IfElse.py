# If Else Statements
grade = int(input("Enter your grade: "))

if grade >= 90:
    print("you're Albert Epstein")
elif grade >= 80:
    print("you're Nigola Tesla")
elif grade >= 70:
    print("You're a disgrace to your family")
else:
    print("you're a son of Bonnie Blue")
    

# Example of nested if statements
age = int(input("Enter your age: "))
if age >= 18:
    print("You are an adult.")
    if age >= 65:
        print("You are a senior citizen.")
    else:
        print("You are not a senior citizen.")
        

# Just Joke
right = input("Are you like Adolf Hitler? (yes/no): ").lower()
if right == "yes":
    print("You are an awesome person.")
elif right == "no":
    print("You are a terrible person.")
    

# Match Case Statements
day = input("Enter a day of the week: ").lower()
match day:
    case "monday" | "tuesday" | "wednesday" | "thursday" | "friday":
        print("It's a weekday.")
    case "saturday" | "sunday":
        print("It's a weekend.")
        

# Ternary Operator
age = int(input("Enter your age: "))
message = "You are an adult." if age >= 18 else "You are a minor."
print(message)