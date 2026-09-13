#!/bin/bash

# This script demonstrates the use of if statements in bash.

# Define a variable
number=10

# Check if the number is greater than 5
# gt stands for "greater than"
# eq stands for "equal to"
# ne stands for "not equal to"
# lt stands for "less than"


if [ $number -gt 5 ]; then
    echo "The number is greater than 5."
else
    echo "The number is not greater than 5."
fi


# check the presence of a file
# e stands for "exists"
# f stands for "is a regular file"
#d stands for "is a directory"

file="example.txt"

if [ -e $file ]; then
    echo "The file '$file' exists."
else
    echo "The file '$file' does not exist."
fi

# check if a directory exists
directory="example_dir"

if [ -d $directory ]; then
    echo "The directory '$directory' exists."
else
    echo "The directory '$directory' does not exist."
fi


# If statement without brackets

if test $number -lt 20
then
    echo "The number is less than 20."
else
    echo "The number is not less than 20."
fi
