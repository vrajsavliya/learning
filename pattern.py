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

""" start = 1
for j in range(1, 6):
    if j % 2 == 0:
        start = 1
    else:
        start = 0
    
    for i in range(1, j + 1):
        start = 1 - start
        print(start, end="")
    print() """

""" r = 5
for j in range(1, r + 1):
    for i in range(1, j + 1):
        print(i, end="")
    for q in range(1, 2 * (r - j) + 1):
        print(" ", end="")
    for d in range(j, 0, -1):
        print(d, end="")
    print() """

""" r = 5
number = 1
for j in range(1, r + 1):
    for i in range(1, j + 1):
        print(str(number) + " ", end="")
        number += 1
    print() """

""" r = 5
for j in range(r):
    for i in range(j + 1):
        print(chr(65 + i) + " ", end="")
    print() """

""" r = 5
for j in range(r, -1, -1):
    for i in range(j + 1):
        print(chr(65 + i) + " ", end="")
    print() """

""" r = 5
for j in range(r):
    for i in range(j + 1):
        print(chr(65 + j), end="")
    print() """

""" f = 5
for j in range(f + 1):
    for i in range(f - j, 0, -1):
        print(" ", end="")
    ch = 65
    for a in range(2 * (j - 1) + 1):
        if a < j:
            print(chr(ch), end="")
            ch += 1
        else:
            print(chr(ch - 2), end="")
            ch -= 1
    for q in range(f - j, 0, -1):
        print(" ", end="")
    print() """

f = 6
for j in range(f + 1):
    for ch_code in range(ord('f') - j, ord('f') + 1):
        print(chr(ch_code) + " ", end="")
    print()
