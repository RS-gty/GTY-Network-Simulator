package com.gty.netsim.layer.medium.portdevice;

import com.gty.netsim.layer.medium.spi.SignalSink;


public interface SignalDevice extends SignalSink {
    double[] getSignalLevelBuffer();
    void setBufferSize(int bufferSize);
}
