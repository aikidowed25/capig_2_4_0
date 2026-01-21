/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.autoscale.QPSService
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.autoscale.impl;

import com.facebook.business.cloudbridge.autoscale.QPSService;
import com.facebook.business.cloudbridge.autoscale.impl.AutoscaleModule;
import com.facebook.business.cloudbridge.autoscale.impl.gcp.GKEQPSService;
import com.facebook.business.cloudbridge.autoscale.impl.lcs.LCSQPSService;
import com.facebook.business.cloudbridge.autoscale.impl.noop.NoopQPSService;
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
public final class AutoscaleModule_ProvidesClusterQPSFactory
implements Factory<QPSService> {
    private final AutoscaleModule module;
    private final Provider<GKEQPSService> gkeQPSServiceProvider;
    private final Provider<LCSQPSService> lcsQPSServiceProvider;
    private final Provider<NoopQPSService> noopQPSServiceProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public AutoscaleModule_ProvidesClusterQPSFactory(AutoscaleModule module, Provider<GKEQPSService> gkeQPSServiceProvider, Provider<LCSQPSService> lcsQPSServiceProvider, Provider<NoopQPSService> noopQPSServiceProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.module = module;
        this.gkeQPSServiceProvider = gkeQPSServiceProvider;
        this.lcsQPSServiceProvider = lcsQPSServiceProvider;
        this.noopQPSServiceProvider = noopQPSServiceProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public QPSService get() {
        return AutoscaleModule_ProvidesClusterQPSFactory.providesClusterQPS(this.module, this.gkeQPSServiceProvider, this.lcsQPSServiceProvider, this.noopQPSServiceProvider, (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static AutoscaleModule_ProvidesClusterQPSFactory create(AutoscaleModule module, Provider<GKEQPSService> gkeQPSServiceProvider, Provider<LCSQPSService> lcsQPSServiceProvider, Provider<NoopQPSService> noopQPSServiceProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new AutoscaleModule_ProvidesClusterQPSFactory(module, gkeQPSServiceProvider, lcsQPSServiceProvider, noopQPSServiceProvider, clusterMetadataProvider);
    }

    public static QPSService providesClusterQPS(AutoscaleModule instance, Provider<GKEQPSService> gkeQPSService, Provider<LCSQPSService> lcsQPSService, Provider<NoopQPSService> noopQPSService, ClusterMetadata clusterMetadata) {
        return (QPSService)Preconditions.checkNotNullFromProvides((Object)instance.providesClusterQPS(gkeQPSService, lcsQPSService, noopQPSService, clusterMetadata));
    }
}

