package com.gty.netsim.layer.medium.portdevice.signalgenerator;

import com.gty.netsim.layer.medium.portdevice.DefaultSignalDevice;
import com.gty.netsim.layer.medium.portdevice.SignalDispatcher;
import com.gty.netsim.layer.medium.signal.SignalPackage;
import com.gty.netsim.layer.medium.spi.SignalPort;

import java.util.Objects;

public class DefaultSignalGenerator extends DefaultSignalDevice implements SignalGenerator{

    public DefaultSignalGenerator(SignalPort port) {
        this.port = Objects.requireNonNull(port, "port");
        this.signalDispatcher = new SignalDispatcher();
    }

    public DefaultSignalGenerator(SignalPort port, int bufferSize) {
        this.port = Objects.requireNonNull(port, "port");
        this.signalDispatcher = new SignalDispatcher(bufferSize);
    }

    @Override
    public void generate(int duration) {

    }

    @Override
    public void sendSignal(SignalPackage signal) {
        port.send(signal);
    }

    @Override
    public void recieveSignal(SignalPackage signal, long delayNs) {

    }
}
