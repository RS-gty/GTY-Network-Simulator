package com.gty.netsim.layer.physical.physicaldevice.hub;

import com.gty.netsim.core.Scheduler;
import com.gty.netsim.layer.medium.Medium;
import com.gty.netsim.layer.medium.signal.SignalPackage;
import com.gty.netsim.topology.MediumAssembler;

import java.util.ArrayList;
import java.util.List;

public class Hub {

    private final long forwardingDelayNs;
    private final List<HubPort> ports = new ArrayList<>();

    public Hub(long forwardingDelayNs) {
        if (forwardingDelayNs < 0) {
            throw new IllegalArgumentException("forwardingDelayNs 不能为负: " + forwardingDelayNs);
        }
        this.forwardingDelayNs = forwardingDelayNs;
    }

    public Hub() {
        this(0);
    }

    public HubPort connect(Medium cable) {
        if (!ports.isEmpty() && ports.get(0).scheduler() != cable.scheduler()) {
            throw new IllegalStateException("同一个 Hub 的端口必须连接到同一个仿真（Scheduler）");
        }
        HubPort port = MediumAssembler.attach(cable, p -> new HubPort(this, p));
        ports.add(port);
        return port;
    }

    void onReceive(HubPort from, SignalPackage signal, long delayNs) {
        if (forwardingDelayNs == 0) {
            forward(from, signal);
            return;
        }
        Scheduler scheduler = from.scheduler();
        scheduler.scheduleIn(forwardingDelayNs, () -> forward(from, signal));
    }

    private void forward(HubPort from, SignalPackage signal) {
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
