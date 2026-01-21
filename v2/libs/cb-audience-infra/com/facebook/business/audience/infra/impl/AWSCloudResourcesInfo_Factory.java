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
package com.facebook.business.audience.infra.impl;

import com.facebook.business.audience.infra.impl.AWSCloudResourcesInfo;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AWSCloudResourcesInfo_Factory
implements Factory<AWSCloudResourcesInfo> {
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public AWSCloudResourcesInfo_Factory(Provider<ClusterMetadata> clusterMetadataProvider) {
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public AWSCloudResourcesInfo get() {
        return AWSCloudResourcesInfo_Factory.newInstance((ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static AWSCloudResourcesInfo_Factory create(Provider<ClusterMetadata> clusterMetadataProvider) {
        return new AWSCloudResourcesInfo_Factory(clusterMetadataProvider);
    }

    public static AWSCloudResourcesInfo newInstance(ClusterMetadata clusterMetadata) {
        return new AWSCloudResourcesInfo(clusterMetadata);
    }
}

