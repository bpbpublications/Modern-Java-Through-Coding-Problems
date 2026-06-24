package com.learning.java.chapter11.NextGenFeatures;

import jdk.incubator.foreign.*;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;

public class ForeignFunctionDemo {

    public static void main(String[] args) throws Throwable {
    	// enable: run with --add-modules jdk.incubator.foreign --enable-native-access=ALL-UNNAMED
    	
        // 1. Obtain a linker to the system C library
        CLinker linker = CLinker.getInstance();

        // 2. Obtain a linker to the system C library
        SymbolLookup lookup = CLinker.systemLookup();

        MemoryAddress strlenAddr = lookup.lookup("strlen")
                .orElseThrow(() -> new UnsatisfiedLinkError("strlen not found"));

        // 3. Create a method handle C standard library function size_t strlen(const char *str);
        MethodHandle strlenHandle = linker.downcallHandle(
                strlenAddr,
                MethodType.methodType(long.class, MemoryAddress.class),
                FunctionDescriptor.of(CLinker.C_LONG_LONG, CLinker.C_POINTER)
        );

        String inputString = "Hello C Function from Java!";
        // 4. Allocate native memory for a UTF8 string
        try (ResourceScope scope = ResourceScope.newConfinedScope()) {
            MemorySegment cString = CLinker.toCString(inputString, scope);

            // 5. Call the native strlen function
            long length = (long) strlenHandle.invokeExact(cString.address());
            System.out.println("C strlen() returned: " + length);
        }
        System.out.println("Java length() returned: " + inputString.length());
    }
}
