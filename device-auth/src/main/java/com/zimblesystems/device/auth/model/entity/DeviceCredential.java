package com.zimblesystems.device.auth.model.entity;

import io.quarkus.mongodb.panache.reactive.ReactivePanacheMongoEntity;
import io.quarkus.mongodb.panache.common.MongoEntity;
import io.smallrye.mutiny.Uni;

@MongoEntity(collection = "device-identity", database = "pos-management")
public class DeviceCredential extends ReactivePanacheMongoEntity {

    public String deviceId;
    public String clientId;
    public String clientSecret;
    public String clientHash;

    public static Uni<DeviceCredential> findByClientId(String clientId) {
        return find("clientId", clientId).firstResult();
    }
}
