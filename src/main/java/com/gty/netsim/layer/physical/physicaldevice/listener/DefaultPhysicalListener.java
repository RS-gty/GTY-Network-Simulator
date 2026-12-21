package com.gty.netsim.layer.physical.physicaldevice.listener;

import com.gty.netsim.layer.medium.portdevice.DefaultSignalDevice;
import com.gty.netsim.layer.medium.signal.SignalPackage;
import com.gty.netsim.layer.medium.spi.SignalPort;

public abstract class DefaultPhysicalListener extends DefaultSignalDevice implements PhysicalListener {
    protected String recentMessage;

    public DefaultPhysicalListener(SignalPort port) {
        super(port);
    }

    public DefaultPhysicalListener(SignalPort port, int bufferSize) {
        super(port, bufferSize);
    }

    public long lastSignalNs() {
        return lastSignalNs;
    }

    public SignalPackage recentSignalPackage() {
        return recentSignalPackage;
    }

    public String getRecentMessage() {
        return recentMessage;
    }

    public void flushSignalBuffer(SignalPackage signal, long delayNs) {
        signalDispatcher.runUntil(delayNs);
        signalLevelBuffer = signalDispatcher.getSignalLevel();
        lastSignalNs = delayNs;
        this.recentSignalPackage = signal;
    }

}
