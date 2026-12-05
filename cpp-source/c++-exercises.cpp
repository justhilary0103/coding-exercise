//Exercise 1: Write code to swap the value of two variables.
#include <iostream>
using namespace std;

int main() {
    int a = 1;
    int b = 2;
    int c = a;
    a = b;
    b = c;
    cout << "a = " << a << endl;
    cout << "b = " << b << endl;
    return 0;
}

//Exercise 2: Mathematical Operation
#include <iostream>
using namespace std;

int main() {
    double x = 10;
    double y = 5;
    double z = (x + 10)/(3 * y);
    cout << "z = " << z;
    return 0;
}

/*Exercise 3: Find total tax and total sales.
Sales = $95000
State Tax = 4%
County Tax = 2%
*/

#include <iostream>
using namespace std;

int main() {
    const double sales = 95000;
    cout << "Sales: $" << sales << endl;
    
    const double stateTaxRate = 0.04;
    double stateTax = sales * stateTaxRate;
    cout << "State Tax: $" << stateTax << endl;
    
    const double countyTaxRate = 0.02;
    double countyTax = sales * countyTaxRate;
    cout << "County Tax: $" << countyTax << endl;
    
    double totalTax = stateTax + countyTax;
    cout << "Total Tax: $" << totalTax << endl;
    cout << "Total Sales: $" << sales + totalTax;
    
    return 0;
}

///Exercise 4: Write a program to convert a temperature from fahrenheit to celcius.
#include <iostream>
using namespace std;

int main() {
    cout << "Fahrenheit: ";
    int fahrenheit;
    cin >> fahrenheit;
    double celcius = (fahrenheit - 32)/1.8;
    cout << celcius;
    return 0;
}

// Exercise 4: Write a program to calculate the area of a circle.
#include <iostream>
#include <cmath>
using namespace std;

int main() {
    double radius;
    cout << "Enter radius: ";
    cin >> radius;
    const double pi = 3.142;
    double area = pi * pow(radius, 2);
    cout << "Area: " << area;
    return 0;
}

/* Exercise 6: Write a program for rolling dice.
Formula = (rand() % (maxValue - minValue + 1)) + minValue
*/
#include <iostream>
#include <cstdlib>
#include <cmath>
using namespace std;

int main() {
    const short minValue = 1;
    const short maxValue = 6;
    
    srand (time(0));
    short first = (rand() % (maxValue - minValue + 1)) + minValue;
    short second = (rand() % (maxValue - minValue + 1)) + minValue;
    
    cout << first << ", " << second;
    return 0;
}
