/**
 * Chapter 10: Multithreading and Concurrency - Advance Locking Mechanism
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * AssetClass PoJo
 */
package com.learning.java.chapter10.AdvanceLockingMechanism;

import java.util.List;

public class AssetClass {
    private final String name;
    private final List<Instrument> instruments;

    public AssetClass(String name, List<Instrument> instruments) {
        this.name = name;
        this.instruments = instruments;
    }

    public String getName() { return name; }
    public List<Instrument> getInstruments() { return instruments; }
}
