/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.audience.infra.CloudResourcesInfo
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.audience.infra.impl;

import com.facebook.business.audience.infra.CloudResourcesInfo;
import com.facebook.business.audience.infra.impl.AWSCloudResourcesInfo;
import com.facebook.business.audience.infra.impl.AudienceInfraModule;
import com.facebook.business.audience.infra.impl.NoopCloudResourcesInfo;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class AudienceInfraModule_ProvidesCloudResourcesInfoFactory
implements Factory<CloudResourcesInfo> {
    private final AudienceInfraModule module;
    private final Provider<AWSCloudResourcesInfo> awsCloudResourcesInfoProvider;
    private final Provider<NoopCloudResourcesInfo> noopCloudResourcesInfoProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public AudienceInfraModule_ProvidesCloudResourcesInfoFactory(AudienceInfraModule module, Provider<AWSCloudResourcesInfo> awsCloudResourcesInfoProvider, Provider<NoopCloudResourcesInfo> noopCloudResourcesInfoProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.module = module;
        this.awsCloudResourcesInfoProvider = awsCloudResourcesInfoProvider;
        this.noopCloudResourcesInfoProvider = noopCloudResourcesInfoProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public CloudResourcesInfo get() {
        return AudienceInfraModule_ProvidesCloudResourcesInfoFactory.providesCloudResourcesInfo(this.module, (AWSCloudResourcesInfo)this.awsCloudResourcesInfoProvider.get(), (NoopCloudResourcesInfo)this.noopCloudResourcesInfoProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static AudienceInfraModule_ProvidesCloudResourcesInfoFactory create(AudienceInfraModule module, Provider<AWSCloudResourcesInfo> awsCloudResourcesInfoProvider, Provider<NoopCloudResourcesInfo> noopCloudResourcesInfoProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new AudienceInfraModule_ProvidesCloudResourcesInfoFactory(module, awsCloudResourcesInfoProvider, noopCloudResourcesInfoProvider, clusterMetadataProvider);
    }

    public static CloudResourcesInfo providesCloudResourcesInfo(AudienceInfraModule instance, AWSCloudResourcesInfo awsCloudResourcesInfo, NoopCloudResourcesInfo noopCloudResourcesInfo, ClusterMetadata clusterMetadata) {
        return (CloudResourcesInfo)Preconditions.checkNotNullFromProvides((Object)instance.providesCloudResourcesInfo(awsCloudResourcesInfo, noopCloudResourcesInfo, clusterMetadata));
    }
}

