package com.gty.netsim.layer.medium;

import com.gty.netsim.common.Units;
import com.gty.netsim.core.Scheduler;
import com.gty.netsim.layer.medium.signal.SignalPackage;
import com.gty.netsim.layer.medium.spi.SignalPort;

import java.util.ArrayList;
import java.util.List;

public abstract class DefaultMedium implements Medium {
    protected final Scheduler scheduler;
    protected final long signalSpeedMps;
    protected final long totalLengthM;
    protected final List<SignalPort> ports = new ArrayList<>();
    protected int nextPortId = 0;

    protected DefaultMedium(Scheduler scheduler, long totalLengthM, long signalSpeedMps) {
        this.scheduler = scheduler;
        this.totalLengthM = totalLengthM;
        this.signalSpeedMps = signalSpeedMps;
    }

    @Override
    public final Scheduler scheduler() {
        return scheduler;
    }

    public final void attach(SignalPort port) {
        ports.add(port);
    }

    public final int nextPortId() {
        return nextPortId++;
    }

    public final void transmit(SignalPort from, SignalPackage signal) {
        for (SignalPort to : ports) {
            if (to == from) {
                continue;
            }
            long delayNs = delayNsBetween(from, to);
            SignalPackage out = attenuate(signal, from, to);
            long lastSignalDelayNs = scheduler.nowNs() + delayNs;
            scheduler.scheduleIn(delayNs, () -> to.deliver(new SignalPackage(out, out.samples().length + lastSignalDelayNs), lastSignalDelayNs, scheduler));
        }
    }

    public abstract long delayNsBetween(SignalPort from, SignalPort to);

    public abstract SignalPackage attenuate(SignalPackage signal, SignalPort from, SignalPort to);

    public final long delayNsForLength(long lengthM) {
        return Math.ceilDiv(Math.multiplyExact(lengthM, Units.NS_PER_S), signalSpeedMps);
    }

    public final long totalLengthM() {
        return totalLengthM;
    }
}
