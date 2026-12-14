#include<iostream>
using namespace std;


void pattern6(int n) {
    for(int i = 0; i < n; i++) {
        int num = 1;
        for(int j = n-1; j >= i; j--) 
            cout << num++;
        cout << endl;
    }
}

int main() {
    int n;
    cout << "Enter number of rows : ";
    cin >> n;
    pattern6(n);
}