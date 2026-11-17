package com.gty.netsim.layer.medium.portdevice;

import com.gty.netsim.layer.medium.signal.SignalPackage;

import java.util.*;

public class SignalDispatcher {
    private final PriorityQueue<SignalPackage> signalList;
    private final ArrayDeque<Double> buffer;
    private final int bufferSize;
    private long currentTimeNs; //TODO: 初始化应传入

    public SignalDispatcher() {
        this.signalList = new PriorityQueue<>(Comparator.comparingLong(SignalPackage::endTimeNs));
        this.buffer = new ArrayDeque<>();
        this.bufferSize = 4096;
        for (int i = 0; i < 4096; i ++){
            buffer.offer(0.0);
        }
    }

    public SignalDispatcher(int bufferSize) {
        this.signalList = new PriorityQueue<>(Comparator.comparingLong(SignalPackage::endTimeNs));
        this.buffer = new ArrayDeque<>(bufferSize);
        this.bufferSize = bufferSize;
        for (int i = 0; i < bufferSize; i ++){
            buffer.offer(0.0);
        }
    }

    public void addSignalPackage(SignalPackage signal) {
        this.signalList.add(signal);
    }

    private void signalSuperposition(double[] signalSlice, int sliceLength){
        for (SignalPackage signalPackage : signalList) {
            int signalSize = signalPackage.samples().length;
            long endTimeNs = signalPackage.endTimeNs();
            double[] samples = signalPackage.samples();
            int shift = Math.toIntExact(currentTimeNs - endTimeNs + signalSize);
            for (int i = 0; i < sliceLength; i ++){
                // idx = 0: time equals: endTimeNs - signalSize + 1
                // needed: [currentTimeNs+1, timeNs]
                // idx + endTimeNs - signalSize + 1 + shift = time ~ [currentTimeNs+1, timeNs]
                int idx = i + shift;
                if (idx >= 0 && idx < signalSize) {
                    signalSlice[i] += samples[idx];
                }
            }
        }
        for (int i = 0; i < sliceLength; i ++){
            buffer.poll();
            buffer.offer(signalSlice[i]);
        }
    }

    public void runUntil(long timeNs){
        // signalList按照结束时间建立小顶堆，当顶部结束时间 <= timeNs时会出现信号的消失，需要额外处理，直到顶部最近结束时间大于timeNs
        // 每次运行时间为 [currentTimeNs+1, timeNs]
        // TODO
        if (!signalList.isEmpty()){
            while (Objects.requireNonNull(signalList.peek()).endTimeNs() <= timeNs){

                SignalPackage signal = signalList.peek();
                long finalTimeNs = signal.endTimeNs();
                int sliceLength = (int)(finalTimeNs - currentTimeNs);
                double[] signalSlice = new double[sliceLength];

                signalSuperposition(signalSlice, sliceLength);

                signalList.poll();
                currentTimeNs = finalTimeNs;
                if (signalList.isEmpty()) {
                    break;
                }
            }
        }
        if (currentTimeNs < timeNs) {
            int sliceLength = (int)(timeNs - currentTimeNs);
            double[] signalSlice = new double[sliceLength];
            signalSuperposition(signalSlice, sliceLength);
            currentTimeNs = timeNs;
        }
    }

    public double[] getSignalLevel(){
        double[] result = new double[buffer.size()];
        int i = 0;
        for (double v : buffer) {
            result[i++] = v;
        }
        return result;
    }

}
