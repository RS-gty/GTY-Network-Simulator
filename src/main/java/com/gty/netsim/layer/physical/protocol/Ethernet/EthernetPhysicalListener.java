package com.gty.netsim.layer.physical.protocol.Ethernet;

import com.gty.netsim.layer.medium.portdevice.DefaultSignalDevice;
import com.gty.netsim.layer.medium.signal.SignalPackage;
import com.gty.netsim.layer.medium.spi.SignalPort;
import com.gty.netsim.layer.physical.physicaldevice.listener.PhysicalListener;
import com.gty.netsim.layer.physical.physicaldevice.transmitter.PhysicalTransmitter;

public class EthernetPhysicalListener extends DefaultSignalDevice implements PhysicalListener {
    public EthernetPhysicalListener(SignalPort port) {
        super(port);
    }

    @Override
    public long lastSignalNs() {
        return 0;
    }

    @Override
    public SignalPackage recentSignalPackage() {
        return null;
    }
}
