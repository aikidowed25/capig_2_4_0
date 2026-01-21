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
package com.facebook.business.cloudbridge.infra.core.impl.db;

import com.facebook.business.cloudbridge.infra.core.ClusterDataService;
import com.facebook.business.cloudbridge.infra.core.impl.db.ClusterEncryptionService;
import com.facebook.business.cloudbridge.infra.core.impl.db.DbClusterSecretService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class DbClusterSecretService_Factory
implements Factory<DbClusterSecretService> {
    private final Provider<ClusterDataService> clusterDataServiceProvider;
    private final Provider<ClusterEncryptionService> encryptionServiceProvider;

    public DbClusterSecretService_Factory(Provider<ClusterDataService> clusterDataServiceProvider, Provider<ClusterEncryptionService> encryptionServiceProvider) {
        this.clusterDataServiceProvider = clusterDataServiceProvider;
        this.encryptionServiceProvider = encryptionServiceProvider;
    }

    public DbClusterSecretService get() {
        return DbClusterSecretService_Factory.newInstance((ClusterDataService)this.clusterDataServiceProvider.get(), (ClusterEncryptionService)this.encryptionServiceProvider.get());
    }

    public static DbClusterSecretService_Factory create(Provider<ClusterDataService> clusterDataServiceProvider, Provider<ClusterEncryptionService> encryptionServiceProvider) {
        return new DbClusterSecretService_Factory(clusterDataServiceProvider, encryptionServiceProvider);
    }

    public static DbClusterSecretService newInstance(ClusterDataService clusterDataService, ClusterEncryptionService encryptionService) {
        return new DbClusterSecretService(clusterDataService, encryptionService);
    }
}

