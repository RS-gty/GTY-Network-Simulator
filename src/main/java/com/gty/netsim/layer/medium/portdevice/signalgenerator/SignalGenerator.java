package com.gty.netsim.layer.medium.portdevice.signalgenerator;

import com.gty.netsim.layer.medium.portdevice.SignalDevice;

public interface SignalGenerator extends SignalDevice {
    public abstract void generate(int duration);
}
