package com.iot.dashboard.service;

import com.iot.dashboard.config.MqttConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MqttService {

    @Autowired
    private MqttConfig.MqttGateway mqttGateway;

    // Publish message to a specific topic
    public void publish(String topic, String payload) {
        mqttGateway.sendToMqtt(payload, topic);
    }

    // Publish message to default topic (defined in config)
    public void publish(String payload) {
        mqttGateway.sendToMqtt(payload);
    }

    // Subscribe handling will be done via inbound adapter (not here)
    public void subscribe(String topic) {
        // For dynamic subscriptions, we will add MqttPahoMessageDrivenChannelAdapter in config
    }
}
