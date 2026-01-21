/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.solutions.updates.SolutionUpdates
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.infra.solutions.impl;

import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.solutions.impl.SolutionsModule;
import com.facebook.business.cloudbridge.infra.solutions.updates.SolutionUpdates;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.aws.AWSSolutionUpdates;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.gcp.GKESolutionUpdates;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.noop.NoOpSolutionUpdates;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class SolutionsModule_SolutionUpdatesFactory
implements Factory<SolutionUpdates> {
    private final SolutionsModule module;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<GKESolutionUpdates> gkeSolutionUpdatesProvider;
    private final Provider<AWSSolutionUpdates> awsSolutionUpdatesProvider;
    private final Provider<NoOpSolutionUpdates> noOpSolutionUpdatesProvider;

    public SolutionsModule_SolutionUpdatesFactory(SolutionsModule module, Provider<ClusterMetadata> clusterMetadataProvider, Provider<GKESolutionUpdates> gkeSolutionUpdatesProvider, Provider<AWSSolutionUpdates> awsSolutionUpdatesProvider, Provider<NoOpSolutionUpdates> noOpSolutionUpdatesProvider) {
        this.module = module;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.gkeSolutionUpdatesProvider = gkeSolutionUpdatesProvider;
        this.awsSolutionUpdatesProvider = awsSolutionUpdatesProvider;
        this.noOpSolutionUpdatesProvider = noOpSolutionUpdatesProvider;
    }

    public SolutionUpdates get() {
        return SolutionsModule_SolutionUpdatesFactory.solutionUpdates(this.module, (ClusterMetadata)this.clusterMetadataProvider.get(), this.gkeSolutionUpdatesProvider, this.awsSolutionUpdatesProvider, this.noOpSolutionUpdatesProvider);
    }

    public static SolutionsModule_SolutionUpdatesFactory create(SolutionsModule module, Provider<ClusterMetadata> clusterMetadataProvider, Provider<GKESolutionUpdates> gkeSolutionUpdatesProvider, Provider<AWSSolutionUpdates> awsSolutionUpdatesProvider, Provider<NoOpSolutionUpdates> noOpSolutionUpdatesProvider) {
        return new SolutionsModule_SolutionUpdatesFactory(module, clusterMetadataProvider, gkeSolutionUpdatesProvider, awsSolutionUpdatesProvider, noOpSolutionUpdatesProvider);
    }

    public static SolutionUpdates solutionUpdates(SolutionsModule instance, ClusterMetadata clusterMetadata, Provider<GKESolutionUpdates> gkeSolutionUpdates, Provider<AWSSolutionUpdates> awsSolutionUpdates, Provider<NoOpSolutionUpdates> noOpSolutionUpdates) {
        return (SolutionUpdates)Preconditions.checkNotNullFromProvides((Object)instance.solutionUpdates(clusterMetadata, gkeSolutionUpdates, awsSolutionUpdates, noOpSolutionUpdates));
    }
}

