package com.zimblesystems.device.auth.resource;

import com.zimblesystems.device.auth.service.DeviceAuthService;
import io.smallrye.mutiny.Uni;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/api/device/auth/v1")
@Produces(MediaType.APPLICATION_JSON)
public class DeviceAuthResource {

    @Inject
    DeviceAuthService deviceAuthService;

    @GET
    @Path("/{clientId}")
    public Uni<Response> getDeviceByClientId(@PathParam("clientId") String clientId) {

        return deviceAuthService.getByClientId(clientId)
                .onItem().ifNull().failWith(
                        new NotFoundException("No device found for clientId: " + clientId)
                )
                .onItem().transform(device ->
                        Response.ok(device).build()
                );
    }
}
