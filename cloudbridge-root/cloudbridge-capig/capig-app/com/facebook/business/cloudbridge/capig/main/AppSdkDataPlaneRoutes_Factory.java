/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.capig.controlplane.web.gatewaysdk.AppSdkConfigHandler
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.main;

import com.facebook.business.cloudbridge.capig.controlplane.web.gatewaysdk.AppSdkConfigHandler;
import com.facebook.business.cloudbridge.capig.main.AppSdkDataPlaneRoutes;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AppSdkDataPlaneRoutes_Factory
implements Factory<AppSdkDataPlaneRoutes> {
    private final Provider<AppSdkConfigHandler> appSdkConfigHandlerProvider;

    public AppSdkDataPlaneRoutes_Factory(Provider<AppSdkConfigHandler> appSdkConfigHandlerProvider) {
        this.appSdkConfigHandlerProvider = appSdkConfigHandlerProvider;
    }

    public AppSdkDataPlaneRoutes get() {
        return AppSdkDataPlaneRoutes_Factory.newInstance((AppSdkConfigHandler)this.appSdkConfigHandlerProvider.get());
    }

    public static AppSdkDataPlaneRoutes_Factory create(Provider<AppSdkConfigHandler> appSdkConfigHandlerProvider) {
        return new AppSdkDataPlaneRoutes_Factory(appSdkConfigHandlerProvider);
    }

    public static AppSdkDataPlaneRoutes newInstance(AppSdkConfigHandler appSdkConfigHandler) {
        return new AppSdkDataPlaneRoutes(appSdkConfigHandler);
    }
}

