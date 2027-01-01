#include<iostream>
using namespace std;


int main() {
    cout << -4%2 << endl;
    cout << -4%-2 << endl;
    cout << 5%-2 << endl;
    cout << 5%2 << endl;
    if(5 && cout<<"Hello 1") {
        cout << "line execute 1" << endl;
    }
    if(0 && cout<<"2 World") {
        cout << "line execute 2" << endl;
    }
    if(5 || cout<<"Hello hello") {
        cout << "line execute 3" << endl;
    }
    if(0 || cout<<"World World") {
        cout << "line execute 4" << endl;
    }
    return 0;
}
