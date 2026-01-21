/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.autoscale.ClusterAutoscaleService
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.autoscale.impl;

import com.facebook.business.cloudbridge.autoscale.ClusterAutoscaleService;
import com.facebook.business.cloudbridge.autoscale.impl.AutoscaleModule;
import com.facebook.business.cloudbridge.autoscale.impl.eks.EKSClusterAutoscaleService;
import com.facebook.business.cloudbridge.autoscale.impl.gcp.GKEClusterAutoscaleService;
import com.facebook.business.cloudbridge.autoscale.impl.lcs.AppRunnerClusterAutoscaleService;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AutoscaleModule_ProvideClusterAutoscaleServiceFactory
implements Factory<ClusterAutoscaleService> {
    private final AutoscaleModule module;
    private final Provider<EKSClusterAutoscaleService> eksClusterAutoscaleServiceProvider;
    private final Provider<GKEClusterAutoscaleService> gkeClusterAutoscaleServiceProvider;
    private final Provider<AppRunnerClusterAutoscaleService> appRunnerClusterAutoscaleServiceProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public AutoscaleModule_ProvideClusterAutoscaleServiceFactory(AutoscaleModule module, Provider<EKSClusterAutoscaleService> eksClusterAutoscaleServiceProvider, Provider<GKEClusterAutoscaleService> gkeClusterAutoscaleServiceProvider, Provider<AppRunnerClusterAutoscaleService> appRunnerClusterAutoscaleServiceProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.module = module;
        this.eksClusterAutoscaleServiceProvider = eksClusterAutoscaleServiceProvider;
        this.gkeClusterAutoscaleServiceProvider = gkeClusterAutoscaleServiceProvider;
        this.appRunnerClusterAutoscaleServiceProvider = appRunnerClusterAutoscaleServiceProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public ClusterAutoscaleService get() {
        return AutoscaleModule_ProvideClusterAutoscaleServiceFactory.provideClusterAutoscaleService(this.module, this.eksClusterAutoscaleServiceProvider, this.gkeClusterAutoscaleServiceProvider, this.appRunnerClusterAutoscaleServiceProvider, (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static AutoscaleModule_ProvideClusterAutoscaleServiceFactory create(AutoscaleModule module, Provider<EKSClusterAutoscaleService> eksClusterAutoscaleServiceProvider, Provider<GKEClusterAutoscaleService> gkeClusterAutoscaleServiceProvider, Provider<AppRunnerClusterAutoscaleService> appRunnerClusterAutoscaleServiceProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new AutoscaleModule_ProvideClusterAutoscaleServiceFactory(module, eksClusterAutoscaleServiceProvider, gkeClusterAutoscaleServiceProvider, appRunnerClusterAutoscaleServiceProvider, clusterMetadataProvider);
    }

    public static ClusterAutoscaleService provideClusterAutoscaleService(AutoscaleModule instance, Provider<EKSClusterAutoscaleService> eksClusterAutoscaleService, Provider<GKEClusterAutoscaleService> gkeClusterAutoscaleService, Provider<AppRunnerClusterAutoscaleService> appRunnerClusterAutoscaleService, ClusterMetadata clusterMetadata) {
        return (ClusterAutoscaleService)Preconditions.checkNotNullFromProvides((Object)instance.provideClusterAutoscaleService(eksClusterAutoscaleService, gkeClusterAutoscaleService, appRunnerClusterAutoscaleService, clusterMetadata));
    }
}

