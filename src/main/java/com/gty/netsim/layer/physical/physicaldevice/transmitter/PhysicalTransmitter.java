package com.gty.netsim.layer.physical.physicaldevice.transmitter;

import com.gty.netsim.common.BitOrder;
import com.gty.netsim.layer.medium.portdevice.signalgenerator.SignalGenerator;
import com.gty.netsim.layer.medium.signal.SignalPackage;

import java.util.Objects;

public interface PhysicalTransmitter extends SignalGenerator {

    BitOrder bitOrder();

    void sendBit(boolean bit);

    void flush();

    default void sendBits(boolean[] bits) {
        for (boolean bit : bits) {
            sendBit(bit);
        }
    }

    default void sendByteSequence(byte[] data) {
        Objects.requireNonNull(data, "data");
        for (byte datum : data) {
            for (int b = 0; b < 8; b++) {
                sendBit(bitOrder().bitAt(datum, b));
            }
        }
        flush();
    }

    default void generate(int duration) {}


}
