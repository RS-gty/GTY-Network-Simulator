package com.gty.netsim.layer.physical.protocol.Ethernet;

import com.gty.netsim.common.BitOrder;
import com.gty.netsim.common.util.BitSerializer;
import com.gty.netsim.core.Scheduler;
import com.gty.netsim.layer.medium.signal.SignalPackage;
import com.gty.netsim.layer.medium.spi.SignalPort;
import com.gty.netsim.layer.physical.decoder.ManchesterDecoder;
import com.gty.netsim.layer.physical.physicaldevice.listener.DefaultPhysicalListener;
import com.gty.netsim.layer.physical.physicaldevice.listener.PhysicalListener;
import com.sun.source.tree.BreakTree;

import java.util.Arrays;

public class EthernetPhysicalListener extends DefaultPhysicalListener implements PhysicalListener {
    public EthernetPhysicalListener(SignalPort port) {
        super(port);
    }

    public EthernetPhysicalListener(SignalPort port, int bufferSize) {
        super(port, bufferSize);
    }

    @Override
    public void recieveSignal(SignalPackage signal, long delayNs){
        this.signalDispatcher.addSignalPackage(new SignalPackage(signal, signal.endTimeNs()));
        flushSignalBuffer(signal, delayNs);
        Scheduler scheduler = this.port.scheduler();
        scheduler.scheduleAt(signal.endTimeNs(), () -> {flushSignalBuffer(signal, signal.endTimeNs()); this.processMessage(signal);});
    }

    @Override
    public String processMessage(SignalPackage signal) {

        boolean[] messageReceived = ManchesterDecoder.decode(signal.samples());
        if (messageReceived == null) {return null;}
        byte[] result = BitSerializer.toBytes(messageReceived, BitOrder.LSB_FIRST);
        this.recentMessage = new String(result);
        return this.recentMessage;
    }
}
