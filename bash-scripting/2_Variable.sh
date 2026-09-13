#!/bin/bash

# This script demonstrates the use of variables in bash

# Define a variable
greeting="Hello, World!"

# Print the value of the variable
echo $greeting

name="Alice"
# Use the variable in a string
echo "Hello, $name! Welcome to the bash scripting tutorial."

# Print output of a command using a variable
current_date=$(date)
echo "Today's date is: $current_date"

list_files=$(ls)
echo "The files in the current directory are: $list_files"

# Single quotes vs double quotes
# Single quotes preserve the literal value of each character within the quotes
echo 'This is a single-quoted string: $greeting'

# Double quotes allow for variable expansion
echo "This is a double-quoted string: $greeting"

# Use single quotes in a string with double quotes
echo "This is a string with single quotes: 'Hello, $name!'"