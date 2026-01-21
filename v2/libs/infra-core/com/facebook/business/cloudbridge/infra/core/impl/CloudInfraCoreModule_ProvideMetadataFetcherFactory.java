/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.CloudMetadataFetcher
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.infra.core.impl;

import com.facebook.business.cloudbridge.infra.core.CloudMetadataFetcher;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.impl.CloudInfraCoreModule;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class CloudInfraCoreModule_ProvideMetadataFetcherFactory
implements Factory<CloudMetadataFetcher> {
    private final CloudInfraCoreModule module;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public CloudInfraCoreModule_ProvideMetadataFetcherFactory(CloudInfraCoreModule module, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.module = module;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public CloudMetadataFetcher get() {
        return CloudInfraCoreModule_ProvideMetadataFetcherFactory.provideMetadataFetcher(this.module, (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static CloudInfraCoreModule_ProvideMetadataFetcherFactory create(CloudInfraCoreModule module, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new CloudInfraCoreModule_ProvideMetadataFetcherFactory(module, clusterMetadataProvider);
    }

    public static CloudMetadataFetcher provideMetadataFetcher(CloudInfraCoreModule instance, ClusterMetadata clusterMetadata) {
        return (CloudMetadataFetcher)Preconditions.checkNotNullFromProvides((Object)instance.provideMetadataFetcher(clusterMetadata));
    }
}

