package com.zimblesystems.device.auth.service;

import com.zimblesystems.device.auth.model.entity.DeviceCredential;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class DeviceAuthService {

    public Uni<DeviceCredential> getByClientId(String clientId) {
        return DeviceCredential.findByClientId(clientId);
    }
}
