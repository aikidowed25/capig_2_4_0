/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.storage.CloudStorageServiceFactory
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.infra.core.impl;

import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.impl.CloudStorageModule;
import com.facebook.business.cloudbridge.infra.core.storage.CloudStorageServiceFactory;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class CloudStorageModule_ProvideCloudStorageFactoryFactory
implements Factory<CloudStorageServiceFactory> {
    private final CloudStorageModule module;
    private final Provider<ClusterMetadata> clusterDataProvider;

    public CloudStorageModule_ProvideCloudStorageFactoryFactory(CloudStorageModule module, Provider<ClusterMetadata> clusterDataProvider) {
        this.module = module;
        this.clusterDataProvider = clusterDataProvider;
    }

    public CloudStorageServiceFactory get() {
        return CloudStorageModule_ProvideCloudStorageFactoryFactory.provideCloudStorageFactory(this.module, (ClusterMetadata)this.clusterDataProvider.get());
    }

    public static CloudStorageModule_ProvideCloudStorageFactoryFactory create(CloudStorageModule module, Provider<ClusterMetadata> clusterDataProvider) {
        return new CloudStorageModule_ProvideCloudStorageFactoryFactory(module, clusterDataProvider);
    }

    public static CloudStorageServiceFactory provideCloudStorageFactory(CloudStorageModule instance, ClusterMetadata clusterData) {
        return (CloudStorageServiceFactory)Preconditions.checkNotNullFromProvides((Object)instance.provideCloudStorageFactory(clusterData));
    }
}

