package com.gty.netsim.layer.physical.protocol.Ethernet;

import com.gty.netsim.common.BitOrder;
import com.gty.netsim.layer.medium.portdevice.DefaultSignalDevice;
import com.gty.netsim.layer.medium.signal.SignalPackage;
import com.gty.netsim.layer.medium.spi.SignalPort;
import com.gty.netsim.layer.physical.encoder.ManchesterEncoder;
import com.gty.netsim.layer.physical.physicaldevice.transmitter.DefaultPhysicalTransmitter;
import com.gty.netsim.layer.physical.physicaldevice.transmitter.PhysicalTransmitter;

import java.util.ArrayList;
import java.util.List;

public class EthernetPhysicalTransmitter extends DefaultPhysicalTransmitter implements PhysicalTransmitter {

    public EthernetPhysicalTransmitter(SignalPort port) {
        super(port);
    }

    @Override
    public BitOrder bitOrder() {
        return BitOrder.LSB_FIRST;
    }

    @Override
    public void sendBit(boolean bit) {
        buffer.add(bit);
    }

    @Override
    public void flush() {
        if (buffer.isEmpty()) {
            return;
        }
        boolean[] bitArray = new boolean[buffer.size()];
        for (int i = 0; i < bitArray.length; i++) {
            bitArray[i] = buffer.get(i);
        }
        double[] samples = ManchesterEncoder.encode(bitArray, 50, 3);
        sendSignal(new SignalPackage(samples, samples.length));
        buffer.clear();
    }

}
