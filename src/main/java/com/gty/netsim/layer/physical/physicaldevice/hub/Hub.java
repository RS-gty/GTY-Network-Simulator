package com.gty.netsim.layer.physical.physicaldevice.hub;

import com.gty.netsim.layer.medium.Medium;
import com.gty.netsim.layer.medium.signal.SignalPackage;
import com.gty.netsim.topology.MediumAssembler;

import java.util.ArrayList;
import java.util.List;

public class Hub {

    private final List<HubPort> ports = new ArrayList<>();

    /** 把一条线缆接到集线器的一个端口上；线缆另一端留给站点。 */
    public HubPort connect(Medium cable) {
        HubPort port = MediumAssembler.attach(cable, p -> new HubPort(this, p));
        ports.add(port);
        return port;
    }

    void onReceive(HubPort from, SignalPackage signal, long delayNs) {
        for (HubPort to : ports) {
            if (to != from) {
                to.sendSignal(signal);
            }
        }
    }

    public List<HubPort> ports() {
        return List.copyOf(ports);
    }
}
