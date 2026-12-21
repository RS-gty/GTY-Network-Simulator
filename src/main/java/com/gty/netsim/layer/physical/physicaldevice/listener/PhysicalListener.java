package com.gty.netsim.layer.physical.physicaldevice.listener;

import com.gty.netsim.layer.medium.portdevice.listener.SignalListener;
import com.gty.netsim.layer.medium.signal.SignalPackage;

public interface PhysicalListener extends SignalListener {
    String processMessage(SignalPackage signal);

    String getRecentMessage();
}
