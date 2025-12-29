#include <iostream>
#include <vector>
#include <string>
#include <typeinfo> // Required for typeid

// Template function to accept any container
template <typename T>
void printContainerType(const T& container) {
    // typeid operator retrieves the RTTI object
    std::cout << "C++ Runtime Type: " << typeid(container).name() << std::endl;
}

int main() {
    // Instantiate a vector specifically for strings
    std::vector<std::string> stringVector;

    printContainerType(stringVector);

    return 0;
}