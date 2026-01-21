/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterDataService
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.vertx;

import com.facebook.business.cloudbridge.infra.core.ClusterDataService;
import com.facebook.business.cloudbridge.vertx.StartupEnvironmentService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class StartupEnvironmentService_Factory
implements Factory<StartupEnvironmentService> {
    private final Provider<ClusterDataService> clusterDataServiceProvider;

    public StartupEnvironmentService_Factory(Provider<ClusterDataService> clusterDataServiceProvider) {
        this.clusterDataServiceProvider = clusterDataServiceProvider;
    }

    public StartupEnvironmentService get() {
        return StartupEnvironmentService_Factory.newInstance((ClusterDataService)this.clusterDataServiceProvider.get());
    }

    public static StartupEnvironmentService_Factory create(Provider<ClusterDataService> clusterDataServiceProvider) {
        return new StartupEnvironmentService_Factory(clusterDataServiceProvider);
    }

    public static StartupEnvironmentService newInstance(ClusterDataService clusterDataService) {
        return new StartupEnvironmentService(clusterDataService);
    }
}

