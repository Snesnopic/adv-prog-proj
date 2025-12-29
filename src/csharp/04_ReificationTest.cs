using System;
using System.Collections.Generic;

class Program {
    static void PrintContainerType(object container) {
        // We inspect the runtime type of the instance
        Type t = container.GetType();
        
        // C# Type.ToString() or .FullName includes generic arguments
        Console.WriteLine("C# Runtime Type: " + t.ToString());
    }

    static void Main() {
        // Instantiate a list specifically for Strings
        List<string> stringList = new List<string>();

        PrintContainerType(stringList);
    }
}