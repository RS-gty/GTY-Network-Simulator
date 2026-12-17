package com.gty.netsim.layer.physical.physicaldevice;

import com.gty.netsim.layer.medium.portdevice.DefaultSignalDevice;
import com.gty.netsim.layer.medium.portdevice.SignalDispatcher;
import com.gty.netsim.layer.medium.signal.SignalPackage;
import com.gty.netsim.layer.physical.physicaldevice.listener.PhysicalListener;
import com.gty.netsim.layer.physical.physicaldevice.transmitter.PhysicalTransmitter;

public class PhysicalDevice extends DefaultSignalDevice implements PhysicalTransmitter, PhysicalListener {
    PhysicalListener listener;
    PhysicalTransmitter transmitter;

    public PhysicalDevice(PhysicalListener listener, PhysicalTransmitter transmitter) {
        this.listener = listener;
        this.transmitter = transmitter;
    }

    @Override
    public long lastSignalNs() {
        return listener.lastSignalNs();
    }

    @Override
    public SignalPackage recentSignalPackage() {
        return listener.recentSignalPackage();
    }

    @Override
    public void generate(int duration) {
        transmitter.generate(duration);
    }

    @Override
    public double[] getSignalLevelBuffer() {
        return listener.getSignalLevelBuffer();
    }

    @Override
    public void setBufferSize(int bufferSize) {
        this.signalDispatcher = new SignalDispatcher(bufferSize);
        this.listener.setBufferSize(bufferSize);
        this.transmitter.setBufferSize(bufferSize);
    }

    @Override
    public void sendSignal(SignalPackage signal) {
        this.transmitter.sendSignal(signal);
    }

    @Override
    public void recieveSignal(SignalPackage signal, long delayNs) {
        this.listener.recieveSignal(signal, delayNs);
    }
}
