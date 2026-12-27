#include<iostream>
using namespace std;


void pattern18(int n) {
    int iniS = 0;
    for(int i = 0; i < n; i++) {
        //Stars
        for(int j = 1; j <= n - i ; j++) 
            cout << "*";
        
        //spaces
        for(int j = 0; j < iniS; j++) 
            cout << " ";

        //Stars
        for(int j = 1; j <= n-i; j++)
            cout << "*";
        
        iniS += 2;
        cout << endl;
    }
    iniS = 2*n - 2;
    for(int i = 1; i <= n; i++) {
        //Stars
        for(int j = 1; j <= i ; j++) 
            cout << "*";
        
        //spaces
        for(int j = 0; j < iniS; j++) 
            cout << " ";

        //Stars
        for(int j = 1; j <= i; j++)
            cout << "*";
        
        iniS -= 2;
        cout << endl;
    }
}

int main() {
    int n;
    cout << "Enter number of rows : ";
    cin >> n;
    pattern18(n);
}