/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.kover.CoverageIgnore
 *  io.vertx.ext.web.openapi.router.RouterBuilder
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.capig.main;

import com.facebook.business.cloudbridge.capig.main.CapigInternalRoutes;
import com.facebook.business.cloudbridge.capig.main.CapigPublicRoutes;
import com.facebook.business.cloudbridge.commons.kover.CoverageIgnore;
import io.vertx.ext.web.openapi.router.RouterBuilder;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@CoverageIgnore(reason="This class add routes to router. We write integration tests for these APIs")
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2={"Lcom/facebook/business/cloudbridge/capig/main/CapigControlPlaneRoutes;", "", "capigInternalRoutes", "Lcom/facebook/business/cloudbridge/capig/main/CapigInternalRoutes;", "capigPublicRoutes", "Lcom/facebook/business/cloudbridge/capig/main/CapigPublicRoutes;", "(Lcom/facebook/business/cloudbridge/capig/main/CapigInternalRoutes;Lcom/facebook/business/cloudbridge/capig/main/CapigPublicRoutes;)V", "addCapigControlPlaneOpenApiRoutes", "", "router", "Lio/vertx/ext/web/openapi/router/RouterBuilder;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-app.jar-java17"})
public final class CapigControlPlaneRoutes {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final CapigInternalRoutes capigInternalRoutes;
    @NotNull
    private final CapigPublicRoutes capigPublicRoutes;
    @NotNull
    public static final String SDK_CONFIG_SYNC_PATH = "/app/sdk/config_sync";
    @NotNull
    public static final String SDK_IOS_SETUP_PATH = "/app/sdk/ios/setup";

    @Inject
    public CapigControlPlaneRoutes(@NotNull CapigInternalRoutes capigInternalRoutes, @NotNull CapigPublicRoutes capigPublicRoutes) {
        Intrinsics.checkNotNullParameter((Object)capigInternalRoutes, (String)"capigInternalRoutes");
        Intrinsics.checkNotNullParameter((Object)capigPublicRoutes, (String)"capigPublicRoutes");
        this.capigInternalRoutes = capigInternalRoutes;
        this.capigPublicRoutes = capigPublicRoutes;
    }

    public final void addCapigControlPlaneOpenApiRoutes(@NotNull RouterBuilder router) {
        Intrinsics.checkNotNullParameter((Object)router, (String)"router");
        this.capigInternalRoutes.addInternalOpenApiRoutes(router);
        this.capigPublicRoutes.addPublicOpenApiRoutes(router);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006"}, d2={"Lcom/facebook/business/cloudbridge/capig/main/CapigControlPlaneRoutes$Companion;", "", "()V", "SDK_CONFIG_SYNC_PATH", "", "SDK_IOS_SETUP_PATH", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-app.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

