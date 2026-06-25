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

/* let row = 6;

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
} */

/* let start = 1;
for (let j = 1; j <= 5; j++) {
    if (j % 2 === 0) {
        start = 1;
    } else {
        start = 0;
    }

    for (let i = 1; i <= j; i++) {
        start = 1 - start;
        process.stdout.write(start.toString());
    }
    process.stdout.write("\n");
} */




/*     
let r = 5;
for (let j = 1; j <= r; j++) {
    for (let i = 1; i <= j; i++) {
        process.stdout.write(i.toString());
    }
    for (let q = 1; q <= 2 * (r - j); q++) {
        process.stdout.write(" ");
    }
    for (let d = j; d > 0; d--) {
        process.stdout.write(d.toString());
    }
    process.stdout.write("\n");
} */

/* let r = 5;
let number = 1;
for (let j = 1; j <= r; j++) {
    for (let i = 1; i <= j; i++) {
        process.stdout.write(number + " ");
        number++;
    }
    process.stdout.write("\n");
} */

/* let r = 5;
for (let j = 0; j < r; j++) {
    for (let i = 0; i <= j; i++) {
        process.stdout.write(String.fromCharCode(65 + i) + " ");
    }
    process.stdout.write("\n");
} */

/* let r = 5;
for (let j = r; j >= 0; j--) {
    for (let i = 0; i <= j; i++) {
        process.stdout.write(String.fromCharCode(65 + i) + " ");
    }
    process.stdout.write("\n");
} */

/* let r = 5;
for (let j = 0; j < r; j++) {
    for (let i = 0; i <= j; i++) {
        process.stdout.write(String.fromCharCode(65 + j));
    }
    process.stdout.write("\n");
} */

/* let f = 5;
for (let j = 0; j <= f; j++) {
    for (let i = f - j; i >= 1; i--) {
        process.stdout.write(" ");
    }
    let ch = 65;
    for (let a = 0; a <= 2 * (j - 1); a++) {
        if (a < j) {
            process.stdout.write(String.fromCharCode(ch));
            ch++;
        } else {
            process.stdout.write(String.fromCharCode(ch - 2));
            ch--;
        }
    }
    for (let q = f - j; q >= 1; q--) {
        process.stdout.write(" ");
    }
    process.stdout.write("\n");
} */

let f_val = 6;
for (let j = 0; j <= f_val; j++) {
    for (let ch_code = 'f'.charCodeAt(0) - j; ch_code <= 'f'.charCodeAt(0); ch_code++) {
        process.stdout.write(String.fromCharCode(ch_code) + " ");
    }
    process.stdout.write("\n");
}