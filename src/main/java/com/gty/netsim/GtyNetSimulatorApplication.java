package com.gty.netsim;

import com.gty.netsim.app.ui.SignalPlotPanel;
import com.gty.netsim.common.Physics;
import com.gty.netsim.core.Scheduler;
import com.gty.netsim.layer.medium.Medium;
import com.gty.netsim.layer.medium.TwistedPairCable;
import com.gty.netsim.layer.medium.portdevice.listener.DefaultSignalListener;
import com.gty.netsim.layer.medium.portdevice.signalgenerator.SignalGenerator;
import com.gty.netsim.layer.medium.portdevice.signalgenerator.SineWaveGenerator;
import com.gty.netsim.layer.physical.physicaldevice.PhysicalDevice;
import com.gty.netsim.layer.physical.physicaldevice.hub.Hub;
import com.gty.netsim.layer.physical.physicaldevice.hub.HubPort;
import com.gty.netsim.layer.physical.protocol.Ethernet.EthernetPhysicalListener;
import com.gty.netsim.layer.physical.protocol.Ethernet.EthernetPhysicalTransmitter;
import com.gty.netsim.topology.MediumAssembler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.swing.*;
import java.awt.*;

public class GtyNetSimulatorApplication {
    private static Logger log =  LoggerFactory.getLogger(GtyNetSimulatorApplication.class);

    public static void main(String[] args){
        System.out.println("Gty Net Simulator Application");
        Scheduler scheduler = new Scheduler();
        /*
        scheduler.scheduleAt(10, () -> {System.out.println(1);});
        scheduler.scheduleAt(20, () -> {System.out.println(2);});
        scheduler.scheduleAt(30, () -> {System.out.println(3);});
        scheduler.scheduleAt(40, () -> {System.out.println(4);});
        scheduler.scheduleAt(50, () -> {System.out.println(5);});
        scheduler.scheduleAt(60, () -> {System.out.println(6);});
        scheduler.scheduleAt(70, () -> {System.out.println(7);});
        scheduler.scheduleAt(80, () -> {System.out.println(8);});
        scheduler.scheduleAt(90, () -> {System.out.println(9);});
        scheduler.scheduleAt(100, () -> {System.out.println(10);});

        scheduler.runUntil(35);
        */

        // [改] 双绞线中的信号速度约为 0.68c
        long signalSpeedMps = Math.round(0.68 * Physics.LIGHT_SPEED_MPS);
        Medium medium = new TwistedPairCable(scheduler, 100, signalSpeedMps);
        // [改] 设备改由装配器创建并挂到介质上，不再 new ...(medium)
        /*

        SignalGenerator generator2 = MediumAssembler.attach(medium,
                port -> new SineWaveGenerator(port, 4000000, 1));
        SignalGenerator generator3 = MediumAssembler.attach(medium,
                port -> new SineWaveGenerator(port, 3000000, 1));

         */
        Hub hub = new Hub();

        TwistedPairCable c1 = new TwistedPairCable(scheduler, 100, signalSpeedMps);
        TwistedPairCable c2 = new TwistedPairCable(scheduler, 100, signalSpeedMps);
        TwistedPairCable c3 = new TwistedPairCable(scheduler, 100, signalSpeedMps);
        TwistedPairCable c4 = new TwistedPairCable(scheduler, 100, signalSpeedMps);

        HubPort hp1 = hub.connect(c1);
        HubPort hp2 = hub.connect(c2);
        HubPort hp3 = hub.connect(c3);
        HubPort hp4 = hub.connect(c4);



        SignalGenerator generator1 = MediumAssembler.attach(c1,
                port -> new SineWaveGenerator(port, 5000000, 1));
        DefaultSignalListener listener = MediumAssembler.attach(c2,
                port -> new DefaultSignalListener(port));

        PhysicalDevice physicalDevice1 = MediumAssembler.attach(c3,
                port -> new PhysicalDevice(port, new EthernetPhysicalListener(port), new EthernetPhysicalTransmitter(port)));
        PhysicalDevice physicalDevice2 = MediumAssembler.attach(c4,
                port -> new PhysicalDevice(port, new EthernetPhysicalListener(port), new EthernetPhysicalTransmitter(port)));


        listener.setBufferSize(1600);

        long start = System.currentTimeMillis();
        /*
        scheduler.scheduleIn(1000, () -> generator1.generate(4000));
        scheduler.scheduleIn(1700, () -> generator2.generate(3000));
        scheduler.scheduleIn(2700, () -> generator3.generate(1000));
        */
        byte[] data = {0x1A, 0x45};
        scheduler.scheduleIn(2700, () -> physicalDevice1.sendByteSequence(data));
        scheduler.scheduleIn(4300, () -> generator1.generate(1));

        scheduler.runAll();

        long end = System.currentTimeMillis();
        long diffMs = end - start;

        log.debug("运行完成，总用时{}ms", diffMs);

        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("信号追踪 - 衰减后");
            frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            frame.add(new SignalPlotPanel(listener.getSignalLevelBuffer(), "衰减后波形", Color.BLUE));
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
