/* for (let j = 0; j <= 4; j++) {
        let row = "";
    for (let i = 0; i <= 5; i++) {
        row += "*";
    }
    console.log(row);
} */
// this has two soln 
/* for (let j = 1; j <= 5; j++) {
    let row = "";
    for (let i = 1; i <= j; i++) {
        row += "*";
    }
    console.log(row);
}


for (let j = 1; j <= 5; j++) {
    for (let i = 1; i <= j; i++) {
        process.stdout.write("*");
    }
    console.log("\n");
} */


/* 
for (let j = 1; j <= 5; j++) {
    for (let i = 1; i <= j; i++) {
        process.stdout.write(i + '');
    }
    process.stdout.write("\n");
} */

/* for (let j = 1; j <= 5; j++) {
    for (let i = 1; i <= j; i++) {
        process.stdout.write(j + '');
    }
    process.stdout.write("\n");
} */

/* 
for (let j = 5; j >= 1; j--) {
    for (let i = j; i >= 1; i--) {
        process.stdout.write(i + '');
    }
    process.stdout.write("\n");
} */

/* 
for (j = 0; j <= 6; j++) {
    for (i = 5; i >= j; i--) {
        process.stdout.write(" ");
    }
    for (let q = 1; q <= j; q++) {
        process.stdout.write("*");
    }
    process.stdout.write("\n");
}

 */

/* 

const row = 6;

for (let j = 0; j <= row; j++) {
    for (i = 5; i >= j; i--) {
        process.stdout.write(" ");
    }
    for (let q = 1; q <= j; q++) {
        process.stdout.write("*");
    }
    for (let i = 1; i < j; i++) {
        process.stdout.write("*");
    }
    process.stdout.write("\n");
} */

/* 

const row = 6;

for (let j = 0; j <= row; j++) {
    for (let i = 0; i <= j; i++) {
        process.stdout.write(" ");
    }
    for (let q = row - 1; q >= j; q--) {
        process.stdout.write("*");
    }
    for (let r = row - 2; r >= j; r--) {
        process.stdout.write("*");
    }
    process.stdout.write("\n");
} */

/* const row = 6;

for (let j = 0; j <= row; j++) {
    for (i = 5; i >= j; i--) {
        process.stdout.write(" ");
    }
    for (let q = 1; q <= j; q++) {
        process.stdout.write("*");
    }
    for (let i = 1; i < j; i++) {
        process.stdout.write("*");
    }
    process.stdout.write("\n");
}
for (let j = 0; j <= row; j++) {
    for (let i = 0; i < j; i++) {
        process.stdout.write(" ");
    }
    for (let q = row - 1; q >= j; q--) {
        process.stdout.write("*");
    }
    for (let r = row - 2; r >= j; r--) {
        process.stdout.write("*");
    }
    process.stdout.write("\n");
}
 */

let row = 6;

for (let j = 0; j <= (2 * row - 1); j++) {
    if (row > j) {
        for (let i = 0; i <= j; i++) {
            process.stdout.write("*");
        }
        process.stdout.write("\n");
    } else {
        for (let r = (2 * row - j) - 1; r >= 1; r--) {
            process.stdout.write("*");
        }
        process.stdout.write("\n");

    }
}