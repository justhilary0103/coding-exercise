//Switch case (grade)
#include <iostream>
using namespace std;

int main(){
    char grade;
    
    cout << "Enter your grade (A/B/C/D/F): ";
    cin >> grade;
    
    switch(grade){
        case 'A':
            cout << "Exellent!" << endl;
            break;
        case 'B':
            cout << "Good job!" << endl;
            break;
        case 'C':
            cout << "You passed!" << endl;
            break;
        case 'D':
            cout << "You can do better." << endl;
            break;
        case 'F':
            cout << "You failed." << endl;
            break;
        default:
            cout << "Invalid grade." << endl;
    }
    return 0;
}

//if-else if-else
#include <iostream>
using namespace std;

int main(){
int marks;
cout << "Enter your marks: ";
cin >> marks;

if (marks >= 90){
    cout << "Grade A" << endl;
}else if(marks >= 80){
    cout << "Grade B" << endl;
}else if(marks >= 70){
    cout << "Grade C" << endl;
}else{
    cout << "Grade F" << endl;
}

return 0;
}

//Nested if
#include <iostream>
using namespace std;

int main(){
    int age;
    char isCitizen;
    
    cout << "Enter your age: ";
    cin >> age;
    cout << "Are you a citizen?(y/n):";
    cin >> isCitizen;
    
    if(age >= 18){
        if(isCitizen == 'y'||isCitizen == 'Y'){
            cout <<"You are eligible to vote!" << endl;
        }else{
            cout << "You're old enough, but not citizen." << endl;
        }
    }else{
        cout <<"You're too young to vote." << endl;
    }
    return 0;
}
