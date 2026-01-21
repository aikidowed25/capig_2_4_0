/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.solutions.updates.SolutionVersionsResolver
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
import com.facebook.business.cloudbridge.infra.solutions.updates.SolutionVersionsResolver;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.aws.AWSSolutionVersionsResolver;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.gcp.GCPSolutionVersionsResolver;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class SolutionsModule_SolutionVersionsResolverFactory
implements Factory<SolutionVersionsResolver> {
    private final SolutionsModule module;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<GCPSolutionVersionsResolver> gcpSolutionVersionsResolverProvider;
    private final Provider<AWSSolutionVersionsResolver> awsSolutionVersionsResolverProvider;

    public SolutionsModule_SolutionVersionsResolverFactory(SolutionsModule module, Provider<ClusterMetadata> clusterMetadataProvider, Provider<GCPSolutionVersionsResolver> gcpSolutionVersionsResolverProvider, Provider<AWSSolutionVersionsResolver> awsSolutionVersionsResolverProvider) {
        this.module = module;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.gcpSolutionVersionsResolverProvider = gcpSolutionVersionsResolverProvider;
        this.awsSolutionVersionsResolverProvider = awsSolutionVersionsResolverProvider;
    }

    public SolutionVersionsResolver get() {
        return SolutionsModule_SolutionVersionsResolverFactory.solutionVersionsResolver(this.module, (ClusterMetadata)this.clusterMetadataProvider.get(), this.gcpSolutionVersionsResolverProvider, this.awsSolutionVersionsResolverProvider);
    }

    public static SolutionsModule_SolutionVersionsResolverFactory create(SolutionsModule module, Provider<ClusterMetadata> clusterMetadataProvider, Provider<GCPSolutionVersionsResolver> gcpSolutionVersionsResolverProvider, Provider<AWSSolutionVersionsResolver> awsSolutionVersionsResolverProvider) {
        return new SolutionsModule_SolutionVersionsResolverFactory(module, clusterMetadataProvider, gcpSolutionVersionsResolverProvider, awsSolutionVersionsResolverProvider);
    }

    public static SolutionVersionsResolver solutionVersionsResolver(SolutionsModule instance, ClusterMetadata clusterMetadata, Provider<GCPSolutionVersionsResolver> gcpSolutionVersionsResolver, Provider<AWSSolutionVersionsResolver> awsSolutionVersionsResolver) {
        return (SolutionVersionsResolver)Preconditions.checkNotNullFromProvides((Object)instance.solutionVersionsResolver(clusterMetadata, gcpSolutionVersionsResolver, awsSolutionVersionsResolver));
    }
}

