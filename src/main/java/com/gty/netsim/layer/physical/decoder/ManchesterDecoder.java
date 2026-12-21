package com.gty.netsim.layer.physical.decoder;

public final class ManchesterDecoder {

    private ManchesterDecoder() {
    }

    public static boolean[] decode(double[] message){
        if (message == null || message.length == 0) {
            throw new IllegalArgumentException("message is null");
        }
        double prev = message[0];
        int sampleRate = 0;
        for (int i = 0; i < message.length; i++) {
            if (Math.abs(prev - message[i]) > Math.abs(prev + message[i])) {
                sampleRate = i;
                break;
            }
            prev = message[i];
        }
        if (sampleRate <= 0) {
            return null;
        }
        int halfBit = sampleRate;
        int shift = halfBit / 2;
        int halfSamples = (message.length - 1 - shift) / halfBit + 1;
        int bitCount = halfSamples / 2;
        boolean[] output = new boolean[bitCount];
        for (int b = 0; b < bitCount; b++) {
            int i1 = shift + (2 * b) * halfBit;
            int i2 = shift + (2 * b + 1) * halfBit;
            boolean s1 = message[i1] > 0;
            boolean s2 = message[i2] > 0;
            if (s1 == s2) {
                output[b] = false;
            } else {
                output[b] = s2;
            }

        }
        return output;
    }
}
