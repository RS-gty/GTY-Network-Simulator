package com.gty.netsim.layer.medium;

import com.gty.netsim.common.Units;
import com.gty.netsim.core.Scheduler;
import com.gty.netsim.layer.medium.signal.SignalPackage;
import com.gty.netsim.layer.medium.spi.SignalPort;

import java.util.ArrayList;
import java.util.List;

public interface Medium {
    void attach(SignalPort port);

    int nextPortId();

    void transmit(SignalPort from, SignalPackage signal);

    long delayNsBetween(SignalPort from, SignalPort to);

    SignalPackage attenuate(SignalPackage signal, SignalPort from, SignalPort to);

    long delayNsForLength(long lengthM);

    long totalLengthM();

    Scheduler scheduler();

    default boolean isCapable(){return true;}
}
