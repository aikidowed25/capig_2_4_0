/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.autoscale.AutoscaleManager
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.autoscale.impl;

import com.facebook.business.cloudbridge.autoscale.AutoscaleManager;
import com.facebook.business.cloudbridge.autoscale.impl.AutoscaleModule;
import com.facebook.business.cloudbridge.autoscale.impl.eks.EKSAutoscaleManager;
import com.facebook.business.cloudbridge.autoscale.impl.gcp.GKEAutoscaleManager;
import com.facebook.business.cloudbridge.autoscale.impl.lcs.LCSAutoscaleManager;
import com.facebook.business.cloudbridge.autoscale.impl.noop.NoopAutoscaleManager;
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
public final class AutoscaleModule_ProvidesAutoscaleManagerFactory
implements Factory<AutoscaleManager> {
    private final AutoscaleModule module;
    private final Provider<EKSAutoscaleManager> eksAutoscaleManagerProvider;
    private final Provider<GKEAutoscaleManager> gkeAutoscaleManagerProvider;
    private final Provider<LCSAutoscaleManager> lcsAutoscaleManagerProvider;
    private final Provider<NoopAutoscaleManager> noopAutoscaleManagerProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public AutoscaleModule_ProvidesAutoscaleManagerFactory(AutoscaleModule module, Provider<EKSAutoscaleManager> eksAutoscaleManagerProvider, Provider<GKEAutoscaleManager> gkeAutoscaleManagerProvider, Provider<LCSAutoscaleManager> lcsAutoscaleManagerProvider, Provider<NoopAutoscaleManager> noopAutoscaleManagerProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.module = module;
        this.eksAutoscaleManagerProvider = eksAutoscaleManagerProvider;
        this.gkeAutoscaleManagerProvider = gkeAutoscaleManagerProvider;
        this.lcsAutoscaleManagerProvider = lcsAutoscaleManagerProvider;
        this.noopAutoscaleManagerProvider = noopAutoscaleManagerProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public AutoscaleManager get() {
        return AutoscaleModule_ProvidesAutoscaleManagerFactory.providesAutoscaleManager(this.module, this.eksAutoscaleManagerProvider, this.gkeAutoscaleManagerProvider, this.lcsAutoscaleManagerProvider, this.noopAutoscaleManagerProvider, (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static AutoscaleModule_ProvidesAutoscaleManagerFactory create(AutoscaleModule module, Provider<EKSAutoscaleManager> eksAutoscaleManagerProvider, Provider<GKEAutoscaleManager> gkeAutoscaleManagerProvider, Provider<LCSAutoscaleManager> lcsAutoscaleManagerProvider, Provider<NoopAutoscaleManager> noopAutoscaleManagerProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new AutoscaleModule_ProvidesAutoscaleManagerFactory(module, eksAutoscaleManagerProvider, gkeAutoscaleManagerProvider, lcsAutoscaleManagerProvider, noopAutoscaleManagerProvider, clusterMetadataProvider);
    }

    public static AutoscaleManager providesAutoscaleManager(AutoscaleModule instance, Provider<EKSAutoscaleManager> eksAutoscaleManager, Provider<GKEAutoscaleManager> gkeAutoscaleManager, Provider<LCSAutoscaleManager> lcsAutoscaleManager, Provider<NoopAutoscaleManager> noopAutoscaleManager, ClusterMetadata clusterMetadata) {
        return (AutoscaleManager)Preconditions.checkNotNullFromProvides((Object)instance.providesAutoscaleManager(eksAutoscaleManager, gkeAutoscaleManager, lcsAutoscaleManager, noopAutoscaleManager, clusterMetadata));
    }
}

