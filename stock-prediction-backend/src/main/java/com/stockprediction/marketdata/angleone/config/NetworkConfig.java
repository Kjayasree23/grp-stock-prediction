package com.stockprediction.marketdata.angleone.config;

import org.springframework.stereotype.Component;

import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.Enumeration;

@Component
public class NetworkConfig {

    public String getMacAddress() {

        try {
            Enumeration<NetworkInterface> interfaces =
                    NetworkInterface.getNetworkInterfaces();

            while (interfaces.hasMoreElements()) {

                NetworkInterface networkInterface =
                        interfaces.nextElement();

                if (networkInterface.isLoopback()
                        || !networkInterface.isUp()) {
                    continue;
                }

                byte[] mac = networkInterface.getHardwareAddress();

                if (mac == null || mac.length == 0) {
                    continue;
                }

                StringBuilder result = new StringBuilder();

                for (int i = 0; i < mac.length; i++) {
                    result.append(String.format("%02X", mac[i]));

                    if (i < mac.length - 1) {
                        result.append("-");
                    }
                }

                return result.toString();
            }

        } catch (Exception e) {
            throw new IllegalStateException(
                    "Unable to detect MAC address", e);
        }

        throw new IllegalStateException(
                "No active network interface found");
    }
}