package com.gty.netsim.layer.physical.physicaldevice.transmitter;

import com.gty.netsim.layer.medium.portdevice.DefaultSignalDevice;
import com.gty.netsim.layer.medium.portdevice.SignalDispatcher;
import com.gty.netsim.layer.medium.spi.SignalPort;

import java.util.ArrayList;
import java.util.List;

public abstract class DefaultPhysicalTransmitter extends DefaultSignalDevice implements PhysicalTransmitter {
    protected final List<Boolean> buffer = new ArrayList<>();

    public DefaultPhysicalTransmitter(SignalPort port) {
        super(port);
    }

    public DefaultPhysicalTransmitter(SignalPort port, int bufferSize) {
        super(port, bufferSize);
    }
}
