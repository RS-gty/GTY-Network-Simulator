package com.gty.netsim.layer.medium.portdevice;

import com.gty.netsim.layer.medium.signal.SignalPackage;
import com.gty.netsim.layer.medium.spi.SignalPort;
import com.gty.netsim.layer.medium.spi.SignalSink;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Objects;

public abstract class SignalDevice implements SignalSink {
    protected final SignalPort port;
    // SignalDispatcher
    protected SignalDispatcher signalDispatcher;
    protected double[] signalLevelBuffer;


    public SignalDevice(SignalPort port) {
        this.port = Objects.requireNonNull(port, "port");
        this.signalDispatcher = new SignalDispatcher();
    }

    public SignalDevice(SignalPort port, int bufferSize) {
        this.port = Objects.requireNonNull(port, "port");
        this.signalDispatcher = new SignalDispatcher(bufferSize);
    }

    public double[] getSignalLevelBuffer() {
        return signalLevelBuffer;
    }

    public void setBufferSize(int bufferSize) {
        this.signalDispatcher = new SignalDispatcher(bufferSize);
    }

    protected final void transmit(SignalPackage signal) {
        port.send(signal);
    }

    public abstract void send(SignalPackage signal);

    @Override
    public void onSignal(SignalPackage signal, long delayNs) {
        this.signalDispatcher.addSignalPackage(new SignalPackage(signal, signal.endTimeNs()));
        signalDispatcher.runUntil(delayNs);
        signalLevelBuffer = signalDispatcher.getSignalLevel();
    }
}
