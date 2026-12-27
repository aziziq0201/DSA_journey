#include<iostream>
using namespace std;


void pattern18(int n) {
    for(int i = n; i >= 1; i--) {
        for(char ch = 'A'+i-1; ch <= 'A'+n-1; ch++)
            cout << ch;
        cout << endl;
    }
}

int main() {
    int n;
    cout << "Enter number of rows : ";
    cin >> n;
    pattern18(n);
}