// Structure
#include <iostream>
using namespace std;

struct Student {
    string name;   // member 1
    int age;       // member 2
    float marks;   // member 3
};

int main() {
    Student s1;  // structure variable

    // Assign values to members
    s1.name = "Hilary";
    s1.age = 18;
    s1.marks = 90.5;

    // Access and print structure members
    cout << "Name: " << s1.name << endl;
    cout << "Age: " << s1.age << endl;
    cout << "Marks: " << s1.marks << endl;

    return 0;
}

