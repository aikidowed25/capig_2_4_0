/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 *  software.amazon.awssdk.services.costexplorer.CostExplorerClient
 */
package com.facebook.business.cloudbridge.infra.core.impl;

import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.impl.InfraCoreModule;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import software.amazon.awssdk.services.costexplorer.CostExplorerClient;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class InfraCoreModule_ProvideCostExplorerClientFactory
implements Factory<CostExplorerClient> {
    private final InfraCoreModule module;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public InfraCoreModule_ProvideCostExplorerClientFactory(InfraCoreModule module, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.module = module;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public CostExplorerClient get() {
        return InfraCoreModule_ProvideCostExplorerClientFactory.provideCostExplorerClient(this.module, (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static InfraCoreModule_ProvideCostExplorerClientFactory create(InfraCoreModule module, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new InfraCoreModule_ProvideCostExplorerClientFactory(module, clusterMetadataProvider);
    }

    public static CostExplorerClient provideCostExplorerClient(InfraCoreModule instance, ClusterMetadata clusterMetadata) {
        return (CostExplorerClient)Preconditions.checkNotNullFromProvides((Object)instance.provideCostExplorerClient(clusterMetadata));
    }
}

