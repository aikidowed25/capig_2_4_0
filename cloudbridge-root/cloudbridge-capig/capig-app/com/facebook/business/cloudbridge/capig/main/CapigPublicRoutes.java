/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.capig.controlplane.web.blockedEventTypes.CapigBlockedEventTypesHandler
 *  com.facebook.business.cloudbridge.capig.controlplane.web.healthcheck.telemetry.CapigHealthCheckTelemetryHandler
 *  com.facebook.business.cloudbridge.commons.annotation.CoverageIgnore
 *  io.vertx.core.Handler
 *  io.vertx.ext.web.openapi.router.RouterBuilder
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.capig.main;

import com.facebook.business.cloudbridge.capig.controlplane.web.blockedEventTypes.CapigBlockedEventTypesHandler;
import com.facebook.business.cloudbridge.capig.controlplane.web.healthcheck.telemetry.CapigHealthCheckTelemetryHandler;
import com.facebook.business.cloudbridge.commons.annotation.CoverageIgnore;
import io.vertx.core.Handler;
import io.vertx.ext.web.openapi.router.RouterBuilder;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@CoverageIgnore(reason="This class adds routes to router. We write integration tests for these APIs")
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/capig/main/CapigPublicRoutes;", "", "capigHealthCheckTelemetryHandler", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/healthcheck/telemetry/CapigHealthCheckTelemetryHandler;", "capigBlockedEventTypesHandler", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/blockedEventTypes/CapigBlockedEventTypesHandler;", "(Lcom/facebook/business/cloudbridge/capig/controlplane/web/healthcheck/telemetry/CapigHealthCheckTelemetryHandler;Lcom/facebook/business/cloudbridge/capig/controlplane/web/blockedEventTypes/CapigBlockedEventTypesHandler;)V", "addPublicOpenApiRoutes", "", "router", "Lio/vertx/ext/web/openapi/router/RouterBuilder;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-app.jar-java17"})
public final class CapigPublicRoutes {
    @NotNull
    private final CapigHealthCheckTelemetryHandler capigHealthCheckTelemetryHandler;
    @NotNull
    private final CapigBlockedEventTypesHandler capigBlockedEventTypesHandler;

    @Inject
    public CapigPublicRoutes(@NotNull CapigHealthCheckTelemetryHandler capigHealthCheckTelemetryHandler, @NotNull CapigBlockedEventTypesHandler capigBlockedEventTypesHandler) {
        Intrinsics.checkNotNullParameter((Object)capigHealthCheckTelemetryHandler, (String)"capigHealthCheckTelemetryHandler");
        Intrinsics.checkNotNullParameter((Object)capigBlockedEventTypesHandler, (String)"capigBlockedEventTypesHandler");
        this.capigHealthCheckTelemetryHandler = capigHealthCheckTelemetryHandler;
        this.capigBlockedEventTypesHandler = capigBlockedEventTypesHandler;
    }

    public final void addPublicOpenApiRoutes(@NotNull RouterBuilder router) {
        Intrinsics.checkNotNullParameter((Object)router, (String)"router");
        router.getRoute("submitCapigHealthTelemetry").addHandler((Handler)this.capigHealthCheckTelemetryHandler);
        router.getRoute("getBlockedEventTypes").addHandler((Handler)this.capigBlockedEventTypesHandler);
    }
}

