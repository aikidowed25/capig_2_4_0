/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.capig.controlplane.web.gatewaysdk.AhsdkDownloadHandler
 *  com.facebook.business.cloudbridge.capig.controlplane.web.gatewaysdk.AppSDKConfigSyncRoutesHandler
 *  com.facebook.business.cloudbridge.controlplane.account.AccountAuthHandlers
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  io.vertx.core.Vertx
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.main;

import com.facebook.business.cloudbridge.capig.controlplane.web.gatewaysdk.AhsdkDownloadHandler;
import com.facebook.business.cloudbridge.capig.controlplane.web.gatewaysdk.AppSDKConfigSyncRoutesHandler;
import com.facebook.business.cloudbridge.capig.main.AppSdkControlPlaneRoutes;
import com.facebook.business.cloudbridge.controlplane.account.AccountAuthHandlers;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.vertx.core.Vertx;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AppSdkControlPlaneRoutes_Factory
implements Factory<AppSdkControlPlaneRoutes> {
    private final Provider<Vertx> vertxProvider;
    private final Provider<AccountAuthHandlers> accountAuthHandlersProvider;
    private final Provider<AhsdkDownloadHandler> ahsdkDownloadHandlerProvider;
    private final Provider<AppSDKConfigSyncRoutesHandler> appSDKConfigSyncRoutesHandlerProvider;

    public AppSdkControlPlaneRoutes_Factory(Provider<Vertx> vertxProvider, Provider<AccountAuthHandlers> accountAuthHandlersProvider, Provider<AhsdkDownloadHandler> ahsdkDownloadHandlerProvider, Provider<AppSDKConfigSyncRoutesHandler> appSDKConfigSyncRoutesHandlerProvider) {
        this.vertxProvider = vertxProvider;
        this.accountAuthHandlersProvider = accountAuthHandlersProvider;
        this.ahsdkDownloadHandlerProvider = ahsdkDownloadHandlerProvider;
        this.appSDKConfigSyncRoutesHandlerProvider = appSDKConfigSyncRoutesHandlerProvider;
    }

    public AppSdkControlPlaneRoutes get() {
        return AppSdkControlPlaneRoutes_Factory.newInstance((Vertx)this.vertxProvider.get(), (AccountAuthHandlers)this.accountAuthHandlersProvider.get(), (AhsdkDownloadHandler)this.ahsdkDownloadHandlerProvider.get(), (AppSDKConfigSyncRoutesHandler)this.appSDKConfigSyncRoutesHandlerProvider.get());
    }

    public static AppSdkControlPlaneRoutes_Factory create(Provider<Vertx> vertxProvider, Provider<AccountAuthHandlers> accountAuthHandlersProvider, Provider<AhsdkDownloadHandler> ahsdkDownloadHandlerProvider, Provider<AppSDKConfigSyncRoutesHandler> appSDKConfigSyncRoutesHandlerProvider) {
        return new AppSdkControlPlaneRoutes_Factory(vertxProvider, accountAuthHandlersProvider, ahsdkDownloadHandlerProvider, appSDKConfigSyncRoutesHandlerProvider);
    }

    public static AppSdkControlPlaneRoutes newInstance(Vertx vertx, AccountAuthHandlers accountAuthHandlers, AhsdkDownloadHandler ahsdkDownloadHandler, AppSDKConfigSyncRoutesHandler appSDKConfigSyncRoutesHandler) {
        return new AppSdkControlPlaneRoutes(vertx, accountAuthHandlers, ahsdkDownloadHandler, appSDKConfigSyncRoutesHandler);
    }
}

