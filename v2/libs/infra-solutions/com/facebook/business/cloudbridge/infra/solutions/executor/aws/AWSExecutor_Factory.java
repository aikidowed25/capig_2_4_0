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
package com.facebook.business.cloudbridge.infra.solutions.executor.aws;

import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.solutions.executor.aws.AWSExecutor;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AWSExecutor_Factory
implements Factory<AWSExecutor> {
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public AWSExecutor_Factory(Provider<ClusterMetadata> clusterMetadataProvider) {
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public AWSExecutor get() {
        return AWSExecutor_Factory.newInstance((ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static AWSExecutor_Factory create(Provider<ClusterMetadata> clusterMetadataProvider) {
        return new AWSExecutor_Factory(clusterMetadataProvider);
    }

    public static AWSExecutor newInstance(ClusterMetadata clusterMetadata) {
        return new AWSExecutor(clusterMetadata);
    }
}

