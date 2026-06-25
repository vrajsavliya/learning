""" for j in range(5):
    row = ""
    for i in range(6):
        row += "*"
    print(row)



this has two soln 
for j in range(1, 6):
    row = ""
    for i in range(1, j + 1):
        row += "*"
    print(row) """







""" for j in range(1, 6):
    for i in range(1, j + 1):
        print("*", end="")
    print()
 """




""" 
for j in range(1, 6):
    for i in range(1, j + 1):
        print(str(i), end="")
    print() """






""" for j in range(1, 6):
    for i in range(1, j + 1):
        print(str(j), end="")
    print()

 """






""" 
for j in range(5, 0, -1):
    for i in range(j, 0, -1):
        print(str(i), end="")
    print()
 """







""" 
for j in range(7):
    for i in range(5, j - 1, -1):
        print(" ", end="")
    for q in range(1, j + 1):
        print("*", end="")
    print()
 """





""" row = 6

for j in range(row + 1):
    for i in range(5, j - 1, -1):
        print(" ", end="")
    for q in range(1, j + 1):
        print("*", end="")
    for i in range(1, j):
        print("*", end="")
    print()"""






""" row = 6

for j in range(row + 1):
    for i in range(j + 1):
        print(" ", end="")
    for q in range(row - 1, j - 1, -1):
        print("*", end="")
    for r in range(row - 2, j - 1, -1):
        print("*", end="")
    print()
 """







""" row = 6

for j in range(row + 1): 
    for i in range(5, j - 1, -1):
        print(" ", end="")
    for q in range(1, j + 1):
        print("*", end="")
    for i in range(1, j):
        print("*", end="")
    print()

for j in range(row + 1):
    for i in range(j):
        print(" ", end="")
    for q in range(row - 1, j - 1, -1):
        print("*", end="")
    for r in range(row - 2, j - 1, -1):
        print("*", end="")
    print() """








""" row = 6
for j in range(2*row-1):
    if row>j:
        for i in range(j+1):
            print("*", end="")
        print()
    else:
        for i in range((2*row-j)-1):
            print("*", end="")
        print() 
"""


