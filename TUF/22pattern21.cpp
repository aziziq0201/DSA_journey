#include<iostream>
#include<algorithm>
using namespace std;


void pattern21(int n) {
    for(int i = 0; i < 2 * n - 1; i++) {
        for(int j = 0; j < 2 * n - 1; j++) {
            int left = j;
            int top = i;
            int right = 2*n-2 -j;
            int bottom = 2*n-2 - i;

            cout << n - min({top,bottom,left,right}) << " ";
        }
        cout << endl;
    }

}

int main() {
    int n;
    cout << "Enter number of rows : ";
    cin >> n;
    pattern21(n);
}