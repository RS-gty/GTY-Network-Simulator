package com.gty.netsim.layer.medium.spi;

import com.gty.netsim.layer.medium.signal.SignalPackage;

public interface SignalSink {
    void sendSignal(SignalPackage signal);
    void recieveSignal(SignalPackage signal, long delayNs);
}
