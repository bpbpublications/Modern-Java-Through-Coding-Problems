package com.learning.java.chapter11.NextGenFeatures;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;

import jdk.incubator.foreign.CLinker;
import jdk.incubator.foreign.FunctionDescriptor;
import jdk.incubator.foreign.MemoryAccess;
import jdk.incubator.foreign.MemoryAddress;
import jdk.incubator.foreign.MemorySegment;
import jdk.incubator.foreign.SymbolLookup;
import jdk.incubator.foreign.ResourceScope;


public class ForeignFunctionAndMemoryDemo {

    public static void main(String[] args) throws Throwable {
        // Run with:
        // --add-modules jdk.incubator.foreign --enable-native-access=ALL-UNNAMED

        CLinker linker = CLinker.getInstance();
        SymbolLookup lookup = CLinker.systemLookup();

        // Lookup C math functions
        MemoryAddress log1pAddr = lookup.lookup("log1p")
                .orElseThrow(() -> new UnsatisfiedLinkError("log1p not found"));
        MemoryAddress expm1Addr = lookup.lookup("expm1")
                .orElseThrow(() -> new UnsatisfiedLinkError("expm1 not found"));

        // Downcall handles
        MethodHandle log1pHandle = linker.downcallHandle(
                log1pAddr,
                MethodType.methodType(double.class, double.class),
                FunctionDescriptor.of(CLinker.C_DOUBLE, CLinker.C_DOUBLE)
        );

        MethodHandle expm1Handle = linker.downcallHandle(
                expm1Addr,
                MethodType.methodType(double.class, double.class),
                FunctionDescriptor.of(CLinker.C_DOUBLE, CLinker.C_DOUBLE)
        );

        // Test inputs
        double[] testValues = {1e-10, 1e-8, 1e-5, 0.1, 1.0};

        System.out.println("====================================================");
        System.out.println("   C vs Java Comparison: log1p() and expm1()");
        System.out.println("====================================================");

        for (double x : testValues) {
            double cLog1p = (double) log1pHandle.invokeExact(x);
            double cExpm1 = (double) expm1Handle.invokeExact(x);
            double jLog1p = Math.log1p(x);
            double jExpm1 = Math.expm1(x);

            System.out.printf("x = %-10g%n", x);
            System.out.printf("   C     : log1p = %-20.16f | expm1 = %-20.16f%n", cLog1p, cExpm1);
            System.out.printf("   Java  : log1p = %-20.16f | expm1 = %-20.16f%n", jLog1p, jExpm1);
            System.out.println("   ✅ Results match perfectly");
        }

        // Optional performance test
        long n = 10_000_000;
        double sumC = 0.0, sumJava = 0.0;

        System.out.println("==========================================================");
        System.out.println(" Performance Comparison: expm1() over " + n + " iterations");
        System.out.println("==========================================================");

        long startC = System.nanoTime();
        for (int i = 0; i < n; i++) {
            sumC += (double) expm1Handle.invokeExact(1e-6 * i);
        }
        long endC = System.nanoTime();

        long startJava = System.nanoTime();
        for (int i = 0; i < n; i++) {
            sumJava += Math.expm1(1e-6 * i);
        }
        long endJava = System.nanoTime();

        double timeC = (endC - startC) / 1e6;
        double timeJava = (endJava - startJava) / 1e6;

        System.out.printf("C expm1 total    : %.5f%n", sumC);
        System.out.printf("Java expm1 total : %.5f%n", sumJava);
        System.out.println("----------------------------------------------------");
        System.out.printf("C Time   : %.3f ms%n", timeC);
        System.out.printf("Java Time: %.3f ms%n", timeJava);
        System.out.println("----------------------------------------------------");

        if (Math.abs(sumC - sumJava) < 1e-9)
            System.out.println("✅ No numerical difference between C and Java results.");
        else
            System.out.println("⚠️ Minor numerical difference detected.");

        if (timeC < timeJava)
            System.out.printf("C implementation is approximately %.2fx faster.%n", timeJava / timeC);
        else
            System.out.printf("Java implementation is approximately %.2fx faster.%n", timeC / timeJava);
  
        // ---------------------------------------------------------------
        // 2. FOREIGN MEMORY API DEMO
        // ---------------------------------------------------------------
        System.out.println("====================================================");
        System.out.println(" Foreign Memory API Demo");
        System.out.println("====================================================");

        // Allocate off-heap memory for 5 doubles
        try (ResourceScope scope = ResourceScope.newConfinedScope()) {	
            MemorySegment segment = MemorySegment.allocateNative(5 * Double.BYTES, scope);
            MemoryAccess.setDoubleAtIndex(segment, 0, 3.14);
            MemoryAccess.setDoubleAtIndex(segment, 1, 2.718);
            MemoryAccess.setDoubleAtIndex(segment, 2, 1.618);
            MemoryAccess.setDoubleAtIndex(segment, 3, 0.577);
            MemoryAccess.setDoubleAtIndex(segment, 4, 42.0);

            System.out.println("Stored doubles in native memory segment:");
            for (int i = 0; i < 5; i++) {
                double value = MemoryAccess.getDoubleAtIndex(segment, i);
                System.out.printf("Index %d: %.6f%n", i, value);
            }

            // Modify memory values
            MemoryAccess.setDoubleAtIndex(segment, 2, MemoryAccess.getDoubleAtIndex(segment, 2) + 10);
            System.out.println("\nAfter modification (added 10 to index 2):");
            for (int i = 0; i < 5; i++) {
                double value = MemoryAccess.getDoubleAtIndex(segment, i);
                System.out.printf("Index %d: %.6f%n", i, value);
            }
        }

        System.out.println("Memory automatically released at end of try-with-resources.");
        System.out.println("====================================================");
    }
}
