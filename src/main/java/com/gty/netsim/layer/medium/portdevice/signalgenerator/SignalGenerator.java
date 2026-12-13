package com.gty.netsim.layer.medium.portdevice.signalgenerator;

import com.gty.netsim.layer.medium.portdevice.SignalDevice;
import com.gty.netsim.layer.medium.portdevice.SignalDispatcher;
import com.gty.netsim.layer.medium.signal.SignalPackage;
import com.gty.netsim.layer.medium.spi.SignalPort;

import java.util.Objects;

public abstract class SignalGenerator extends SignalDevice {
    public SignalGenerator(SignalPort port) {
        super(port);
    }

    public SignalGenerator(SignalPort port, int bufferSize) {super(port, bufferSize);}

    public abstract void generate(int duration);

    @Override
    public void sendSignal(SignalPackage signal) {
        port.send(signal);
    }
}
