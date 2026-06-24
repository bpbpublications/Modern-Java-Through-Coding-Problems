package com.learning.java.chapter11.NextGenFeatures;

import java.util.Random;

import jdk.incubator.vector.IntVector;
import jdk.incubator.vector.VectorSpecies;

/**
 * Fair benchmarking of scalar vs Vector API additions.
 * - Uses SPECIES_PREFERRED
 * - Warmup iterations
 * - Multiple measurement iterations (averaged and best)
 * - Proper vector loopBound and tail handling
 *
 * Run with:
 *   java --add-modules jdk.incubator.vector -Xms2g -Xmx2g -server -jar YourJar.jar
 *
 * Or when running from IDE, add VM arg: --add-modules jdk.incubator.vector
 */
public class ScalarVsVector {
    private static final VectorSpecies<Integer> SPECIES = IntVector.SPECIES_PREFERRED;
    public static void main(String[] args) {
        final int size = 10_000_000;         // large array
        final int warmupRuns = 5;            // warmup
        final int measureRuns = 8;           // measurement runs
        final Random rnd = new Random(12345);

        int[] a = new int[size];
        int[] b = new int[size];
        for (int i = 0; i < size; i++) {
            a[i] = rnd.nextInt(100);
            b[i] = rnd.nextInt(100);
        }

        int[] resultScalar = new int[size];
        int[] resultVector = new int[size];

        System.out.println("VectorSpecies: " + SPECIES);
        System.out.println("Array size: " + size);
        System.out.println("Warmup runs: " + warmupRuns + ", Measure runs: " + measureRuns);
        System.out.println("---- Warming up JVM (scalar + vector) ----");

        // Warmup: run both implementations several times to let JIT optimize
        for (int w = 0; w < warmupRuns; w++) {
            scalarAdd(a, b, resultScalar);
            vectorAdd(a, b, resultVector);
        }

        // quick verify correctness after warmup
        vectorAdd(a, b, resultVector);
        scalarAdd(a, b, resultScalar);
        boolean ok = verify(resultScalar, resultVector);
        System.out.println("Verification after warmup: " + (ok ? "OK" : "MISMATCH"));

        // Sleep briefly to reduce scheduling noise (optional)
        try { Thread.sleep(200); } catch (InterruptedException ignored) {}

        System.out.println("---- Measurement runs ----");
        double bestScalarMs = Double.POSITIVE_INFINITY;
        double bestVectorMs = Double.POSITIVE_INFINITY;
        double sumScalarMs = 0;
        double sumVectorMs = 0;

        for (int run = 0; run < measureRuns; run++) {
            // GC to reduce noise (optional)
            System.gc();

            long t0 = System.nanoTime();
            scalarAdd(a, b, resultScalar);
            long t1 = System.nanoTime();
            vectorAdd(a, b, resultVector);
            long t2 = System.nanoTime();

            // verify per-run to be safe
            if (!verify(resultScalar, resultVector)) {
                System.err.println("Results mismatch on run " + run);
                System.exit(1);
            }

            double scalarMs = (t1 - t0) / 1_000_000.0;
            double vectorMs = (t2 - t1) / 1_000_000.0;

            System.out.printf("Run %2d: scalar=%.3f ms, vector=%.3f ms, ratio=%.3fx%n",
                    run + 1, scalarMs, vectorMs, scalarMs / vectorMs);

            sumScalarMs += scalarMs;
            sumVectorMs += vectorMs;
            bestScalarMs = Math.min(bestScalarMs, scalarMs);
            bestVectorMs = Math.min(bestVectorMs, vectorMs);
        }

        double avgScalar = sumScalarMs / measureRuns;
        double avgVector = sumVectorMs / measureRuns;
        System.out.println("---- Summary ----");
        System.out.printf("Best Scalar : %.3f ms%n", bestScalarMs);
        System.out.printf("Best Vector : %.3f ms%n", bestVectorMs);
        System.out.printf("Average Scalar : %.3f ms%n", avgScalar);
        System.out.printf("Average Vector : %.3f ms%n", avgVector);
        System.out.printf("Average Speedup (scalar/vector) : %.3fx%n", avgScalar / avgVector);
        System.out.println("---------------------------------------------");
    }

    // straightforward scalar addition
    private static void scalarAdd(int[] a, int[] b, int[] out) {
        int n = a.length;
        for (int i = 0; i < n; i++) {
            out[i] = a[i] + b[i];
        }
    }

    // vectorized addition with proper loopBound and tail handling
    private static void vectorAdd(int[] a, int[] b, int[] out) {
        int n = a.length;
        int i = 0;
        int loopBound = SPECIES.loopBound(n);
        for (; i < loopBound; i += SPECIES.length()) {
            IntVector va = IntVector.fromArray(SPECIES, a, i);
            IntVector vb = IntVector.fromArray(SPECIES, b, i);
            IntVector vr = va.add(vb);
            vr.intoArray(out, i);
        }
        // tail
        for (; i < n; i++) {
            out[i] = a[i] + b[i];
        }
    }

    private static boolean verify(int[] s, int[] v) {
        if (s.length != v.length) return false;
        for (int i = 0; i < s.length; i++) {
            if (s[i] != v[i]) return false;
        }
        return true;
    }
}
