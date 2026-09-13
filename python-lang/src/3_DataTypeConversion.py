# String to Integer
string_num = "123"
int_num = int(string_num) # Convert string to integer
print("String to Integer:", int_num)

# Integer to String
int_num = 456
string_num = str(int_num) # Convert integer to string
print("Integer to String:", string_num)

# Float to Integer
float_num = 3.14
int_num = int(float_num) # Convert float to integer (truncates decimal part)
print("Float to Integer:", int_num)

# Integer to Float
int_num = 789
float_num = float(int_num) # Convert integer to float
print("Integer to Float:", float_num)

# String to Float
string_num = "2.718"
float_num = float(string_num) # Convert string to float
print("String to Float:", float_num)

# Float to String
float_num = 1.618
string_num = str(float_num) # Convert float to string
print("Float to String:", string_num)

# Boolean to Integer
bool_value = True
int_value = int(bool_value) # Convert boolean to integer (True becomes 1, False becomes 0)
print("Boolean to Integer:", int_value)

# Integer to Boolean
int_value = 0
bool_value = bool(int_value) # Convert integer to boolean (0 becomes False, any non-zero value becomes True)
print("Integer to Boolean:", bool_value)

# String to Boolean
string_value = "True"
bool_value = string_value.lower() == "true" # Convert string to boolean (case insensitive)
print("String to Boolean:", bool_value)

# Boolean to String
bool_value = False
string_value = str(bool_value) # Convert boolean to string
print("Boolean to String:", string_value)