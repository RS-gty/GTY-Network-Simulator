package com.gty.netsim.layer.medium.portdevice;

import com.gty.netsim.layer.medium.signal.SignalPackage;

import java.util.Comparator;
import java.util.PriorityQueue;
import com.gty.netsim.common.util.Pair;

public class SignalDispatcher {
    PriorityQueue<SignalPackage> signalList;



    public SignalDispatcher() {
        this.signalList = new PriorityQueue<>(C);
    }

    public double getSignalLevel(){
        for (int i = 0; i < this.signalList.size(); i++) {

        }
    }

}
