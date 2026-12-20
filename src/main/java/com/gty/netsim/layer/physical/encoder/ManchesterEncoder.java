package com.gty.netsim.layer.physical.encoder;

import java.util.Arrays;

public final class ManchesterEncoder {

    private ManchesterEncoder() {
    }

    /**
     * @param bits         已按发送顺序展开的比特流
     * @param samplesPerBit 每 bit 的采样数，必须为 >=2 的偶数
     * @param amplitude    高电平幅值（低电平为 -amplitude）
     */
    public static double[] encode(boolean[] bits, int samplesPerBit, double amplitude) {
        if (samplesPerBit < 2 || (samplesPerBit & 1) != 0) {
            throw new IllegalArgumentException("samplesPerBit 必须为 >=2 的偶数: " + samplesPerBit);
        }
        int half = samplesPerBit / 2;
        double[] out = new double[bits.length * samplesPerBit];
        for (int i = 0; i < bits.length; i++) {
            boolean one = bits[i];
            double first  = one ? -amplitude : amplitude;   // 1: 低→高；0: 高→低
            double second = -first;
            int base = i * samplesPerBit;
            Arrays.fill(out, base, base + half, first);
            Arrays.fill(out, base + half, base + samplesPerBit, second);
        }
        return out;
    }
}
