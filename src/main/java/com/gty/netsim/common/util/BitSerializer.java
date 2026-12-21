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

    /**
     * {@link #toBits(byte[], BitOrder)} 的逆操作：把按发送顺序展开的比特流还原为字节。
     *
     * <p>bits 不是 8 的倍数时，最后一个字节缺少的位按 0 补齐。</p>
     */
    public static byte[] toBytes(boolean[] bits, BitOrder order) {
        Objects.requireNonNull(bits, "bits");
        Objects.requireNonNull(order, "order");
        int byteCount = (bits.length + 7) / 8;
        byte[] data = new byte[byteCount];
        for (int i = 0; i < bits.length; i++) {
            if (bits[i]) {
                data[i / 8] |= (byte) (1 << order.shiftFor(i % 8));
            }
        }
        return data;
    }
}
