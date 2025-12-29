#include <iostream>

// constexpr allows this function to run during compilation
constexpr int factorial(int n) {
    return (n <= 1) ? 1 : n * factorial(n - 1);
}

// alternative: strict template metaprogramming
template <int N>
struct FactorialTMP {
    static const int value = N * FactorialTMP<N - 1>::value;
};

template <>
struct FactorialTMP<0> {
    static const int value = 1;
};

int main() {
    // using constexpr (modern approach)
    // assigning to constexpr variable forces compile-time evaluation
    constexpr int result_constexpr = factorial(5);

    // using template metaprogramming (classic approach)
    int result_tmp = FactorialTMP<5>::value;

    std::cout << result_constexpr << std::endl;
    return 0;
}