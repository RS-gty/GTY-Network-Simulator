package com.gty.netsim.layer.medium.signal;

public record SignalPackage(double[] samples, long endTimeNs) {

    public SignalPackage {
        samples = samples.clone();
    }

    public SignalPackage(SignalPackage signal, long endTimeNs) {
        this(signal.samples, endTimeNs);
    }


    public SignalPackage withSignal(long endTimeNs) {
        return new SignalPackage(samples, endTimeNs);
    }

    public double currentSignal() {
        return samples[0];
    }

    public int size() {
        return samples.length;
    }

    @Override
    public double[] samples() {
        return samples.clone();
    }
}
