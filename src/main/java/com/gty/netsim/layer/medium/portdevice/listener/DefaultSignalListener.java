package com.gty.netsim.layer.medium.portdevice.listener;

import com.gty.netsim.core.Scheduler;
import com.gty.netsim.layer.medium.portdevice.DefaultSignalDevice;
import com.gty.netsim.layer.medium.portdevice.SignalDispatcher;
import com.gty.netsim.layer.medium.signal.SignalPackage;
import com.gty.netsim.layer.medium.spi.SignalPort;

import java.util.Objects;

public class DefaultSignalListener extends DefaultSignalDevice implements SignalListener {

    public DefaultSignalListener(SignalPort port) {
        super(port);
    }

    public DefaultSignalListener(SignalPort port, int bufferSize) {
        super(port, bufferSize);
    }

    @Override
    public void sendSignal(SignalPackage signal) {
    }

    @Override
    public void recieveSignal(SignalPackage signal, long delayNs) {
        this.signalDispatcher.addSignalPackage(new SignalPackage(signal, signal.endTimeNs()));
        flushSignalBuffer(signal, delayNs);
        Scheduler scheduler = this.port.scheduler();
        scheduler.scheduleAt(signal.endTimeNs(), () -> flushSignalBuffer(signal, signal.endTimeNs()));
    }

    public long lastSignalNs() {
        return lastSignalNs;
    }

    public SignalPackage recentSignalPackage() {
        return recentSignalPackage;
    }

    @Override
    public void flushSignalBuffer(SignalPackage signal, long delayNs) {
        signalDispatcher.runUntil(delayNs);
        signalLevelBuffer = signalDispatcher.getSignalLevel();
        lastSignalNs = delayNs;
        this.recentSignalPackage = signal;
    }

}
