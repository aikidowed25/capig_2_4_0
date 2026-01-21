/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.capig.controlplane.web.gatewaysdk.AhsdkDownloadHandler
 *  com.facebook.business.cloudbridge.capig.controlplane.web.gatewaysdk.AppSDKConfigSyncRoutesHandler
 *  com.facebook.business.cloudbridge.commons.kover.CoverageIgnore
 *  com.facebook.business.cloudbridge.commons.web.AddSinglePageAppRoutesKt
 *  com.facebook.business.cloudbridge.commons.web.AuthConfig
 *  com.facebook.business.cloudbridge.commons.web.RouteUtilsKt
 *  com.facebook.business.cloudbridge.controlplane.account.AccountAuthHandlers
 *  io.vertx.core.Handler
 *  io.vertx.core.Vertx
 *  io.vertx.ext.web.Router
 *  io.vertx.ext.web.openapi.router.RouterBuilder
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.capig.main;

import com.facebook.business.cloudbridge.capig.controlplane.web.gatewaysdk.AhsdkDownloadHandler;
import com.facebook.business.cloudbridge.capig.controlplane.web.gatewaysdk.AppSDKConfigSyncRoutesHandler;
import com.facebook.business.cloudbridge.commons.kover.CoverageIgnore;
import com.facebook.business.cloudbridge.commons.web.AddSinglePageAppRoutesKt;
import com.facebook.business.cloudbridge.commons.web.AuthConfig;
import com.facebook.business.cloudbridge.commons.web.RouteUtilsKt;
import com.facebook.business.cloudbridge.controlplane.account.AccountAuthHandlers;
import io.vertx.core.Handler;
import io.vertx.core.Vertx;
import io.vertx.ext.web.Router;
import io.vertx.ext.web.openapi.router.RouterBuilder;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@CoverageIgnore(reason="This class add routes to router. We write integration tests for these APIs")
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0011"}, d2={"Lcom/facebook/business/cloudbridge/capig/main/AppSdkControlPlaneRoutes;", "", "vertx", "Lio/vertx/core/Vertx;", "accountAuthHandlers", "Lcom/facebook/business/cloudbridge/controlplane/account/AccountAuthHandlers;", "ahsdkDownloadHandler", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/gatewaysdk/AhsdkDownloadHandler;", "appSDKConfigSyncRoutesHandler", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/gatewaysdk/AppSDKConfigSyncRoutesHandler;", "(Lio/vertx/core/Vertx;Lcom/facebook/business/cloudbridge/controlplane/account/AccountAuthHandlers;Lcom/facebook/business/cloudbridge/capig/controlplane/web/gatewaysdk/AhsdkDownloadHandler;Lcom/facebook/business/cloudbridge/capig/controlplane/web/gatewaysdk/AppSDKConfigSyncRoutesHandler;)V", "addOpenApiRoutes", "", "router", "Lio/vertx/ext/web/openapi/router/RouterBuilder;", "addRoutesOverride", "Lio/vertx/ext/web/Router;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-app.jar-java17"})
public final class AppSdkControlPlaneRoutes {
    @NotNull
    private final Vertx vertx;
    @NotNull
    private final AccountAuthHandlers accountAuthHandlers;
    @NotNull
    private final AhsdkDownloadHandler ahsdkDownloadHandler;
    @NotNull
    private final AppSDKConfigSyncRoutesHandler appSDKConfigSyncRoutesHandler;

    @Inject
    public AppSdkControlPlaneRoutes(@NotNull Vertx vertx, @NotNull AccountAuthHandlers accountAuthHandlers, @NotNull AhsdkDownloadHandler ahsdkDownloadHandler, @NotNull AppSDKConfigSyncRoutesHandler appSDKConfigSyncRoutesHandler) {
        Intrinsics.checkNotNullParameter((Object)vertx, (String)"vertx");
        Intrinsics.checkNotNullParameter((Object)accountAuthHandlers, (String)"accountAuthHandlers");
        Intrinsics.checkNotNullParameter((Object)ahsdkDownloadHandler, (String)"ahsdkDownloadHandler");
        Intrinsics.checkNotNullParameter((Object)appSDKConfigSyncRoutesHandler, (String)"appSDKConfigSyncRoutesHandler");
        this.vertx = vertx;
        this.accountAuthHandlers = accountAuthHandlers;
        this.ahsdkDownloadHandler = ahsdkDownloadHandler;
        this.appSDKConfigSyncRoutesHandler = appSDKConfigSyncRoutesHandler;
    }

    public final void addRoutesOverride(@NotNull Router router) {
        Intrinsics.checkNotNullParameter((Object)router, (String)"router");
        AuthConfig authConfig = (AuthConfig)this.accountAuthHandlers.getUiAuthConfig();
        Router router2 = Router.router((Vertx)this.vertx);
        Intrinsics.checkNotNullExpressionValue((Object)router2, (String)"router(...)");
        RouteUtilsKt.mountNestedRouter((Router)router, (String)"/app/sdk/ios/setup", (AuthConfig)authConfig, (Router)AddSinglePageAppRoutesKt.addSinglePageAppRoutes((Router)router2, (String)"/app/sdk/ios/setup", (String)"com/facebook/business/cloudbridge/ui/hub"));
    }

    public final void addOpenApiRoutes(@NotNull RouterBuilder router) {
        Intrinsics.checkNotNullParameter((Object)router, (String)"router");
        router.getRoute("getAppSdkDownloadUrl").addHandler((Handler)this.ahsdkDownloadHandler);
        router.getRoute("syncAppSdkConfig").addHandler((Handler)this.appSDKConfigSyncRoutesHandler);
    }
}

