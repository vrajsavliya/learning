#include<iostream>
using namespace std;

/* int main(){
    int i,j;
    for(j=0;j<=4;j++){
        for(i=0;i<=5;i++){
            cout<<"*";
        }
        cout << endl;
    }
    return 0;
} */


/* int main(){
    int i,j;
    for(j==1;j<=5;j++){
        for(i==1;i<=j;i++){
            cout << "*";
        }
        cout << endl;
    }
    return 0;
} */


/* int main(){
    int i,j;
    for(j==1;j<=5;j++){
        for(i==1;i<=j;i++){
            cout << i;
        }
        cout << endl;
    }
    return 0;
} */

/* int main(){
    int i,j;
    for(j==1;j<=5;j++){
        for(i==1;i<=j;i++){
            cout << j;
        }
        cout << endl;
    }
    return 0;
} */



/*  int main(){
    int i,j;
    for(j==5;j>=1;j--){
        for(i==j;i>=1;i--){
            cout << i;
        }
        cout << endl;
    }
    return 0;
} */



/* 
int main(){
 int row = 6;
        for (int j = 0; j <= (2 * row - 1); j++) {
            if (row > j) {
                for (int i = 0; i <= j; i++) {
                    cout<< "*";
                }
                cout<< endl;
            } else {
                for (int r = (2 * row - j) - 1; r >= 1; r--) {
                    cout<< "*";
                }
                cout<< endl;

            }
        }
    return 0;
}*/


/* int main(){
    int start = 1;
    for (int j = 1; j <= 5; j++) {
        if (j % 2 == 0) {
            start = 1;
        } else {
            start = 0;
        }

        for (int i = 1; i <= j; i++) {
            start = 1 - start;
            cout << start;
        }
        cout << endl;
    }
    return 0;
}
 */

/* int main(){
    int r = 5;
    for (int j = 1; j <= r; j++) {
        for (int i = 1; i <= j; i++) {
            cout << i;
        }
        for (int q = 1; q <= 2 * (r - j); q++) {
            cout << " ";
        }
        for (int d = j; d > 0; d--) {
            cout << d;
        }
        cout << endl;
    }
    return 0;
} */

/* int main(){
    int r = 5;
    int number = 1;
    for (int j = 1; j <= r; j++) {
        for (int i = 1; i <= j; i++) {
            cout << number << " ";
            number++;
        }
        cout << endl;
    }
    return 0;
} */


/* int main(){
    int r = 5;
        for (int j = 0; j < r; j++) {
            for (char ch = 'A'; ch <= 'A' + j; ch++) {
                cout << ch<< " ";
            }
            cout << endl;
        }
    return 0;
} */

/* int main(){
    int r = 5;
    for (int j = r; j >= 0; j--) {
        for (char ch = 'A'; ch <= 'A' + j; ch++) {
            cout << ch << " ";
        }
        cout << endl;
    }
    return 0;
} */

/* int main(){
    int r = 5;
    for (int j = 0; j < r; j++) {
        char ch = 'A';
        for (int i = 0; i <= j; i++) {
            cout << (char)(ch + j);
        }
        cout << endl;
    }
    return 0;
} */

/* int main(){
    int f = 5;
    for (int j = 0; j <= f; j++) {
        for (int i = f - j; i >= 1; i--) {
            cout << " ";
        }
        char ch = 'A';
        for (int a = 0; a <= 2 * (j - 1); a++) {
            if (a < j) {
                cout << ch;
                ch++;
            } else {
                cout << (char)(ch - 2);
                ch--;
            }
        }
        for (int q = f - j; q >= 1; q--) {
            cout << " ";
        }
        cout << endl;
    }
    return 0;
} */

int main(){
    int f = 6;
    for (int j = 0; j <= f; j++) {
        for (char ch = (char)('f' - j); ch <= 'f'; ch++) {
            cout << ch << " ";
        }
        cout << endl;
    }
    return 0;
}