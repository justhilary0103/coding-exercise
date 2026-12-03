// Program to find the average of numbers
#include <iostream>
using namespace std;

int main() {
    int n;
    cout << "Enter the number of elements: ";
    cin >> n;

    double numbers[n]; // Array declaration

    double sum = 0;

    cout << "Enter " << n << " numbers:\n";
    for (int i = 0; i < n; i++) {
        cin >> numbers[i];
        sum += numbers[i];
    }

    double average = sum / n;
    cout << "Average = " << average << endl;

    return 0;
}

Arrays
// 1D Arrays: An array is a collection of elements of the same type stored in contiguous memory.
#include <iostream>
using namespace std;

int main() {
    int numbers[5] = {10, 20, 30, 40, 50};
    // 0=10,1=20,2=30,3=40,4=50
    for (int i = 0; i < 5; i++) {
        cout << numbers[i] << " ";
    }
    cout << endl;
    
    
// 2D Arrays: Multi-Dimensional Arrays (using matrix, more than one row)
    int matrix[2][3] = {
        {1, 2, 3},
        {4, 5, 6}
    };

    for (int i = 0; i < 2; i++) {
        for (int j = 0; j < 3; j++) {
            cout << matrix[i][j] << " "; // i is collumn, j is row
        }
        cout << endl;
    }
   return 0;
}  

Array Challenge
// Array Challenge: Create an array of 5 favorite fruits, and print them all using a loop.
#include <iostream>
#include <string>
using namespace std;

int main() {
    string fruits[5] = {"apple", "orange", "kiwi", "grape", "banana"};
    
    for(int i = 0; i < 5; i++){
        cout << fruits[i] << endl;
    }
    
    return 0;
