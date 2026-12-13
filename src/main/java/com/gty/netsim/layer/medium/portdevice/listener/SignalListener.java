package com.gty.netsim.layer.medium.portdevice.listener;

import com.gty.netsim.layer.medium.portdevice.SignalDevice;
import com.gty.netsim.layer.medium.signal.SignalPackage;
import com.gty.netsim.layer.medium.spi.SignalPort;

public class SignalListener extends SignalDevice {
    private long lastSignalNs = 0;
    private SignalPackage recentSignalPackage = null;

    public SignalListener(SignalPort port) {
        super(port);
    }

    public SignalListener(SignalPort port, int bufferSize) {super(port, bufferSize);}

    @Override
    public void sendSignal(SignalPackage signal) {
    }


    @Override
    public void recieveSignal(SignalPackage signal, long delayNs) {
        super.recieveSignal(signal, delayNs);
        lastSignalNs = delayNs;
        double[] samples = signal.samples();

        /*
        for (int i = 0; i < samples.length; i++) {
            System.out.print(samples[i] + " ");
            if (i % 10 == 9) {
                System.out.println();
            }
        }*/
        this.recentSignalPackage = signal;
    }

    public long lastSignalNs() {
        return lastSignalNs;
    }

    public SignalPackage recentSignalPackage() {
        return recentSignalPackage;
    }
}
