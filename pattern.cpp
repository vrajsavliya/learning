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
}
