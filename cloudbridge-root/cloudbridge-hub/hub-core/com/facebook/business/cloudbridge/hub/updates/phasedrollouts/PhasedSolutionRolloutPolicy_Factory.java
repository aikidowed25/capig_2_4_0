/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.updates.phasedrollouts;

import com.facebook.business.cloudbridge.hub.updates.phasedrollouts.PhasedSolutionRolloutPolicy;
import com.facebook.business.cloudbridge.hub.updates.phasedrollouts.RolloutConfigCacheWrapper;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class PhasedSolutionRolloutPolicy_Factory
implements Factory<PhasedSolutionRolloutPolicy> {
    private final Provider<RolloutConfigCacheWrapper> rolloutConfigCacheProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public PhasedSolutionRolloutPolicy_Factory(Provider<RolloutConfigCacheWrapper> rolloutConfigCacheProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.rolloutConfigCacheProvider = rolloutConfigCacheProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public PhasedSolutionRolloutPolicy get() {
        return PhasedSolutionRolloutPolicy_Factory.newInstance((RolloutConfigCacheWrapper)this.rolloutConfigCacheProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static PhasedSolutionRolloutPolicy_Factory create(Provider<RolloutConfigCacheWrapper> rolloutConfigCacheProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new PhasedSolutionRolloutPolicy_Factory(rolloutConfigCacheProvider, clusterMetadataProvider);
    }

    public static PhasedSolutionRolloutPolicy newInstance(RolloutConfigCacheWrapper rolloutConfigCache, ClusterMetadata clusterMetadata) {
        return new PhasedSolutionRolloutPolicy(rolloutConfigCache, clusterMetadata);
    }
}

