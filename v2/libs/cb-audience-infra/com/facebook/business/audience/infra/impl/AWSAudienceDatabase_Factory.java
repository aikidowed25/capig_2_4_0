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

import com.facebook.business.audience.infra.impl.AWSAudienceDatabase;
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
public final class AWSAudienceDatabase_Factory
implements Factory<AWSAudienceDatabase> {
    private final Provider<AWSCloudResourcesInfo> cloudResourcesInfoProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public AWSAudienceDatabase_Factory(Provider<AWSCloudResourcesInfo> cloudResourcesInfoProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.cloudResourcesInfoProvider = cloudResourcesInfoProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public AWSAudienceDatabase get() {
        return AWSAudienceDatabase_Factory.newInstance((AWSCloudResourcesInfo)this.cloudResourcesInfoProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static AWSAudienceDatabase_Factory create(Provider<AWSCloudResourcesInfo> cloudResourcesInfoProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new AWSAudienceDatabase_Factory(cloudResourcesInfoProvider, clusterMetadataProvider);
    }

    public static AWSAudienceDatabase newInstance(AWSCloudResourcesInfo cloudResourcesInfo, ClusterMetadata clusterMetadata) {
        return new AWSAudienceDatabase(cloudResourcesInfo, clusterMetadata);
    }
}

