// Pointers Basic
#include <iostream>
using namespace std;

// &: Address at a variable
// *: Value at that address (dereference) 废弃，解除
int main() {
    int num = 10;
    int* ptr = &num;  // ptr stores the address of num

    cout << "Value of num: " << num << endl;
    cout << "Address of num: " << &num << endl;
    cout << "Value stored in ptr: " << ptr << endl;
    cout << "Value pointed by ptr: " << *ptr << endl;

    return 0;
}

// Change value using pointer
#include <iostream>
using namespace std;

int main() {
    int num = 5;
    int* ptr = &num;

    *ptr = 20;  // change num via pointer，如果没有这一行， output还是5

    cout << "New value of num: " << num << endl; // prints 20

    return 0;
}

/*Pointers (Challenge 1)
Write a program that:
-Declares an int variable a
-Creates a pointer to a
-Changes the value of a through the pointer
-Prints the new value
*/

#include <iostream>
using namespace std;

int main() {
    int a = 10;
    int* ptr = &a;
    
    *ptr = 25;
      
    cout << a;
    return 0;
}

/*Pointers (Challenge 2)
-Write a program that:
-Declares two integers x and y
-Creates pointers to each
-Swaps their values using pointers
*/

#include <iostream>
using namespace std;

void swap(int* a, int* b) {
    int temp = *a;
    *a = *b;
    *b = temp;
}

int main() {
    int a = 10;
    int b = 20;
    
    swap (&a, &b);
 
    cout << "New value of a: " << a << endl;
    cout << "New value of b: " << b << endl;
    
    return 0;
}
