#include<iostream>
using namespace std;


void pattern3(int n) {
    for(int i = 0; i < n; i++) {
        int num = 1;
        for(int j = 0; j <= i; j++) 
            cout << num++;
        cout << endl;
    }
}

int main() {
    int n;
    cout << "Enter number of rows : ";
    cin >> n;
    pattern3(n);
}