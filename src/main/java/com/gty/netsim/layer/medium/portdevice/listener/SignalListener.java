package com.gty.netsim.layer.medium.portdevice.listener;

import com.gty.netsim.layer.medium.portdevice.SignalDevice;
import com.gty.netsim.layer.medium.signal.SignalPackage;

public interface SignalListener extends SignalDevice {
    long lastSignalNs();

    SignalPackage recentSignalPackage();

    void flushSignalBuffer(SignalPackage signal, long delayNs);
}
