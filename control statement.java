

 1. Student Pass / Fail
marks = int(input("Enter marks: "))
if marks >= 40:
    print("Result: Pass")
else:
    print("Result: Fail")

print("----------------------")

2. Odd or Even
num = int(input("Enter a number: "))
if num % 2 == 0:
    print("Number is Even")
else:
    print("Number is Odd")

print("----------------------")

3. User Login Authentication
username = input("Enter username: ")
password = input("Enter password: ")

if username == "admin" and password == "1234":
    print("Login Successful")
else:
    print("Invalid Credentials")

print("----------------------")

4. Age Group Classification
age = int(input("Enter age: "))

if age < 13:
    print("Age Group: Child")
elif age < 20:
    print("Age Group: Teenager")
elif age < 60:
    print("Age Group: Adult")
else:
    print("Age Group: Senior Citizen")

print("----------------------")

5. Password Length Check
pwd = input("Enter a password: ")

if len(pwd) < 8:
    print("Weak password")
else:
    print("Strong password")
