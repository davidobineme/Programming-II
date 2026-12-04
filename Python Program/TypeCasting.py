x = 15
y = float(x)

print(y)
price = 19.99

# Casting a product price from float to int removes the decimal part, so $19.99 would become $19 and could
# cause incorrect prices or totals in an e-commerce website.

whole = int(price)

print(whole)
num = "54"
parsed = int(num)
print(parsed + 6)

gpa = 3.37
rounded = int(gpa)

score = 83
text = str(score)
back = int(text)
print(rounded)
print(text + str(back))