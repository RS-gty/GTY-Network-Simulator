package com.gty.netsim.layer.physical.physicaldevice.hub;

import com.gty.netsim.core.Scheduler;
import com.gty.netsim.layer.medium.portdevice.DefaultSignalDevice;
import com.gty.netsim.layer.medium.signal.SignalPackage;
import com.gty.netsim.layer.medium.spi.SignalPort;

public class HubPort extends DefaultSignalDevice {

    private final Hub hub;

    HubPort(Hub hub, SignalPort port) {
        super(port);
        this.hub = hub;
    }

    Scheduler scheduler() {
        return port.scheduler();
    }

    @Override
    public void recieveSignal(SignalPackage signal, long delayNs) {
        hub.onReceive(this, signal, delayNs);
    }
}
