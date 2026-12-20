package com.gty.netsim.common.util;

import com.gty.netsim.common.BitOrder;

import java.util.Objects;

public final class BitSerializer {

    private BitSerializer() {}

    public static boolean[] toBits(byte[] data, BitOrder order) {
        Objects.requireNonNull(data, "data");
        Objects.requireNonNull(order, "order");
        boolean[] bits = new boolean[data.length * 8];
        for (int i = 0; i < data.length; i++) {
            for (int b = 0; b < 8; b++) {
                bits[i * 8 + b] = order.bitAt(data[i], b);
            }
        }
        return bits;
    }
}
