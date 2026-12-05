// Simple heart shape code
#include <iostream>
using namespace std;

int main() {
    int i, j;
    int n = 10
;  // size of heart (change to make bigger or smaller)

    for (i = n/2; i <= n; i += 2) {
        // upper left space
        for (j = 1; j < n - i; j += 2)
            cout << " ";

        // left upper lobe
        for (j = 1; j <= i; j++)
            cout << "*";

        // middle space
        for (j = 1; j <= n - i; j++)
            cout << " ";

        // right upper lobe
        for (j = 1; j <= i; j++)
            cout << "*";

        cout << endl;
    }

    // lower part
    for (i = n; i >= 1; i--) {
        for (j = 0; j < n - i; j++)
            cout << " ";

        for (j = 1; j <= (i * 2) - 1; j++)
            cout << "*";

        cout << endl;
    }

    return 0;
