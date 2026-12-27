#include<iostream>
using namespace std;


void pattern17(int n) {
    for(int i = 1; i <= n; i++) {
        for(int j = 0; j < 2*n - i; j++)
            cout << " ";
        for(char ch = 'A'; ch <= 'A' + i-1; ch++) cout << ch;
        for(char ch = 'A'+i-2; ch >= 'A'; ch--) {
            if(i==1);
            else cout << ch;
        }

        cout << endl;
    }
}

int main() {
    int n;
    cout << "Enter number of rows : ";
    cin >> n;
    pattern17(n);
}