package com.gty.netsim.layer.physical.physicaldevice;

import com.gty.netsim.common.BitOrder;
import com.gty.netsim.layer.medium.portdevice.DefaultSignalDevice;
import com.gty.netsim.layer.medium.portdevice.SignalDevice;
import com.gty.netsim.layer.medium.portdevice.SignalDispatcher;
import com.gty.netsim.layer.medium.signal.SignalPackage;
import com.gty.netsim.layer.medium.spi.SignalPort;
import com.gty.netsim.layer.physical.physicaldevice.listener.PhysicalListener;
import com.gty.netsim.layer.physical.physicaldevice.transmitter.PhysicalTransmitter;

public class PhysicalDevice extends DefaultSignalDevice implements PhysicalTransmitter, PhysicalListener {
    PhysicalListener listener;
    PhysicalTransmitter transmitter;

    public PhysicalDevice(SignalPort port, PhysicalListener listener, PhysicalTransmitter transmitter) {
        super(port);
        this.listener = listener;
        this.transmitter = transmitter;
    }
    public void sendMessage(String message){
        this.sendByteSequence(message.getBytes());
    };

    @Override
    public long lastSignalNs() {
        return listener.lastSignalNs();
    }

    @Override
    public SignalPackage recentSignalPackage() {
        return listener.recentSignalPackage();
    }

    @Override
    public void flushSignalBuffer(SignalPackage signal, long delayNs) {
        this.listener.flushSignalBuffer(signal, delayNs);
    }

    @Override
    public BitOrder bitOrder() {
        return transmitter.bitOrder();
    }

    @Override
    public void sendBit(boolean bit) {
        transmitter.sendBit(bit);
    }

    @Override
    public void flush() {
        transmitter.flush();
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

    @Override
    public String processMessage(SignalPackage signal) {
        return this.listener.processMessage(signal);
    }

    @Override
    public String getRecentMessage() {
        return this.listener.getRecentMessage();
    }
}
