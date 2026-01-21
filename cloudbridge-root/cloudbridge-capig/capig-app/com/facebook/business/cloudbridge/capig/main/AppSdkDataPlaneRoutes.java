/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.capig.controlplane.web.gatewaysdk.AppSdkConfigHandler
 *  com.facebook.business.cloudbridge.commons.kover.CoverageIgnore
 *  io.vertx.core.Handler
 *  io.vertx.ext.web.openapi.router.RouterBuilder
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.capig.main;

import com.facebook.business.cloudbridge.capig.controlplane.web.gatewaysdk.AppSdkConfigHandler;
import com.facebook.business.cloudbridge.commons.kover.CoverageIgnore;
import io.vertx.core.Handler;
import io.vertx.ext.web.openapi.router.RouterBuilder;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@CoverageIgnore(reason="This class add routes to router. We write integration tests for these APIs")
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/capig/main/AppSdkDataPlaneRoutes;", "", "appSdkConfigHandler", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/gatewaysdk/AppSdkConfigHandler;", "(Lcom/facebook/business/cloudbridge/capig/controlplane/web/gatewaysdk/AppSdkConfigHandler;)V", "addOpenApiRoutes", "", "router", "Lio/vertx/ext/web/openapi/router/RouterBuilder;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-app.jar-java17"})
public final class AppSdkDataPlaneRoutes {
    @NotNull
    private final AppSdkConfigHandler appSdkConfigHandler;

    @Inject
    public AppSdkDataPlaneRoutes(@NotNull AppSdkConfigHandler appSdkConfigHandler) {
        Intrinsics.checkNotNullParameter((Object)appSdkConfigHandler, (String)"appSdkConfigHandler");
        this.appSdkConfigHandler = appSdkConfigHandler;
    }

    public final void addOpenApiRoutes(@NotNull RouterBuilder router) {
        Intrinsics.checkNotNullParameter((Object)router, (String)"router");
        router.getRoute("getAppSdkConfig").addHandler((Handler)this.appSdkConfigHandler);
        router.getRoute("getAppSdkConfigWithVersion").addHandler((Handler)this.appSdkConfigHandler);
    }
}

