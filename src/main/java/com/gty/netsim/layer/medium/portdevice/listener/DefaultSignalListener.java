package com.gty.netsim.layer.medium.portdevice.listener;

import com.gty.netsim.layer.medium.portdevice.DefaultSignalDevice;
import com.gty.netsim.layer.medium.portdevice.SignalDispatcher;
import com.gty.netsim.layer.medium.signal.SignalPackage;
import com.gty.netsim.layer.medium.spi.SignalPort;

import java.util.Objects;

public class DefaultSignalListener extends DefaultSignalDevice implements SignalListener {

    public DefaultSignalListener(SignalPort port) {
        this.port = Objects.requireNonNull(port, "port");
        this.signalDispatcher = new SignalDispatcher();
    }

    public DefaultSignalListener(SignalPort port, int bufferSize) {
        this.port = Objects.requireNonNull(port, "port");
        this.signalDispatcher = new SignalDispatcher(bufferSize);
    }

    @Override
    public void sendSignal(SignalPackage signal) {
    }

    @Override
    public void recieveSignal(SignalPackage signal, long delayNs) {
        this.signalDispatcher.addSignalPackage(new SignalPackage(signal, signal.endTimeNs()));
        signalDispatcher.runUntil(delayNs);
        signalLevelBuffer = signalDispatcher.getSignalLevel();
        lastSignalNs = delayNs;
        double[] samples = signal.samples();

    /*
    for (int i = 0; i < samples.length; i++) {
        System.out.print(samples[i] + " ");
        if (i % 10 == 9) {
            System.out.println();
        }
    }*/
        this.recentSignalPackage = signal;
    }

    public long lastSignalNs() {
        return lastSignalNs;
    }

    public SignalPackage recentSignalPackage() {
        return recentSignalPackage;
    }

}
