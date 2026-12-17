package com.gty.netsim.layer.medium.portdevice;

import com.gty.netsim.layer.medium.signal.SignalPackage;
import com.gty.netsim.layer.medium.spi.SignalPort;

public class DefaultSignalDevice implements SignalDevice {
    protected long lastSignalNs = 0;
    protected SignalPackage recentSignalPackage = null;
    protected SignalPort port = null;
    protected SignalDispatcher signalDispatcher = null;
    protected double[] signalLevelBuffer = new double[0];

    @Override
    public double[] getSignalLevelBuffer() {
        return signalLevelBuffer;
    }

    @Override
    public void setBufferSize(int bufferSize) {
        this.signalDispatcher = new SignalDispatcher(bufferSize);
    }

    @Override
    public void sendSignal(SignalPackage signal) {
        port.send(signal);
    }

    @Override
    public void recieveSignal(SignalPackage signal, long delayNs) {

    }
}
