/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterDataService
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.infra.core.impl;

import com.facebook.business.cloudbridge.infra.core.ClusterDataService;
import com.facebook.business.cloudbridge.infra.core.impl.ClusterDataServiceModule;
import com.facebook.business.cloudbridge.infra.core.impl.db.DbClusterDataService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class ClusterDataServiceModule_ProvideClusterDataServiceFactory
implements Factory<ClusterDataService> {
    private final ClusterDataServiceModule module;
    private final Provider<DbClusterDataService> dbClusterDataServiceProvider;

    public ClusterDataServiceModule_ProvideClusterDataServiceFactory(ClusterDataServiceModule module, Provider<DbClusterDataService> dbClusterDataServiceProvider) {
        this.module = module;
        this.dbClusterDataServiceProvider = dbClusterDataServiceProvider;
    }

    public ClusterDataService get() {
        return ClusterDataServiceModule_ProvideClusterDataServiceFactory.provideClusterDataService(this.module, this.dbClusterDataServiceProvider);
    }

    public static ClusterDataServiceModule_ProvideClusterDataServiceFactory create(ClusterDataServiceModule module, Provider<DbClusterDataService> dbClusterDataServiceProvider) {
        return new ClusterDataServiceModule_ProvideClusterDataServiceFactory(module, dbClusterDataServiceProvider);
    }

    public static ClusterDataService provideClusterDataService(ClusterDataServiceModule instance, Provider<DbClusterDataService> dbClusterDataService) {
        return (ClusterDataService)Preconditions.checkNotNullFromProvides((Object)instance.provideClusterDataService(dbClusterDataService));
    }
}

