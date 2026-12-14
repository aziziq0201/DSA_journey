#include<iostream>
using namespace std;


void pattern8(int n) {
    for(int i = 0; i < n; i++) {
        int num;
        if(i % 2 == 0) num = 1;
        else num = 0;
        for(int j = 0; j <= i; j++) {
            cout << num;
            if(num == 1) num = 0;
            else num = 1;
        }
        cout << endl;
    }
}

int main() {
    int n;
    cout << "Enter number of rows : ";
    cin >> n;
    pattern8(n);
}