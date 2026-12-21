package com.gty.netsim.layer.medium.spi;

import com.gty.netsim.core.Scheduler;
import com.gty.netsim.layer.medium.signal.SignalPackage;

public interface SignalPort {

    int id();

    void send(SignalPackage signal);

    /** 该端口所连接介质的调度器。 */
    Scheduler scheduler();

    void deliver(SignalPackage signal, long delayNs, Scheduler scheduler);
}
