package com.gty.netsim.common;

public enum BitOrder {
    LSB_FIRST, MSB_FIRST;

    public int shiftFor(int bitIndex) {
        return this == LSB_FIRST ? bitIndex : 7 - bitIndex;
    }

    public boolean bitAt(byte value, int bitIndex) {
        return ((Byte.toUnsignedInt(value) >>> shiftFor(bitIndex)) & 1) != 0;
    }
}
