#include <iostream>

// wrapper class template
template <typename T>
class Wrapper {
private:
    T value;
public:
    Wrapper(T v) : value(v) {}
    
    T get() {
        return value;
    }
};

int main() {
    // instantiate wrapper for int
    Wrapper<int> int_wrapper(42);
    
    // instantiate wrapper for float
    Wrapper<float> float_wrapper(3.14f);
    
    // call get on both instances
    std::cout << int_wrapper.get() << std::endl;
    std::cout << float_wrapper.get() << std::endl;
    
    return 0;
}