#include <iostream>
#include <concepts>

// Class A (Unrelated)
class A {
public:
    void process() { std::cout << "Processing A" << std::endl; }
};

// Class B (Unrelated)
class B {
public:
    void process() { std::cout << "Processing B" << std::endl; }
};

// CONCEPT DEFINITION (C++20)
// This concept acts as a compile-time predicate.
// It checks: "Does t.process() compile?"
template <typename T>
concept Processable = requires(T t) {
    { t.process() } -> std::same_as<void>;
};

// GENERIC FUNCTION
// constrained by the concept
void runProcess(Processable auto& item) {
    item.process(); 
}

int main() {
    A a;
    B b;
    
    // Works perfectly because both A and B satisfy the structural requirement
    runProcess(a);
    runProcess(b);
    
    return 0;
}