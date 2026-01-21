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
 */
package com.facebook.business.cloudbridge.infra.solutions.impl;

import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.solutions.executor.CloudExecutor;
import com.facebook.business.cloudbridge.infra.solutions.executor.aws.AWSExecutor;
import com.facebook.business.cloudbridge.infra.solutions.executor.gcp.GCPExecutor;
import com.facebook.business.cloudbridge.infra.solutions.impl.SolutionsModule;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class SolutionsModule_CloudExecutorProviderFactory
implements Factory<CloudExecutor> {
    private final SolutionsModule module;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<GCPExecutor> gcpExecutorProvider;
    private final Provider<AWSExecutor> awsExecutorProvider;

    public SolutionsModule_CloudExecutorProviderFactory(SolutionsModule module, Provider<ClusterMetadata> clusterMetadataProvider, Provider<GCPExecutor> gcpExecutorProvider, Provider<AWSExecutor> awsExecutorProvider) {
        this.module = module;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.gcpExecutorProvider = gcpExecutorProvider;
        this.awsExecutorProvider = awsExecutorProvider;
    }

    public CloudExecutor get() {
        return SolutionsModule_CloudExecutorProviderFactory.cloudExecutorProvider(this.module, (ClusterMetadata)this.clusterMetadataProvider.get(), this.gcpExecutorProvider, this.awsExecutorProvider);
    }

    public static SolutionsModule_CloudExecutorProviderFactory create(SolutionsModule module, Provider<ClusterMetadata> clusterMetadataProvider, Provider<GCPExecutor> gcpExecutorProvider, Provider<AWSExecutor> awsExecutorProvider) {
        return new SolutionsModule_CloudExecutorProviderFactory(module, clusterMetadataProvider, gcpExecutorProvider, awsExecutorProvider);
    }

    public static CloudExecutor cloudExecutorProvider(SolutionsModule instance, ClusterMetadata clusterMetadata, Provider<GCPExecutor> gcpExecutor, Provider<AWSExecutor> awsExecutor) {
        return (CloudExecutor)Preconditions.checkNotNullFromProvides((Object)instance.cloudExecutorProvider(clusterMetadata, gcpExecutor, awsExecutor));
    }
}

