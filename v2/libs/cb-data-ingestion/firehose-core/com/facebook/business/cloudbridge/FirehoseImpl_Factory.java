/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.audience.infra.CloudResourcesInfo
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge;

import com.facebook.business.audience.infra.CloudResourcesInfo;
import com.facebook.business.cloudbridge.FirehoseImpl;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class FirehoseImpl_Factory
implements Factory<FirehoseImpl> {
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<CloudResourcesInfo> cloudResourcesInfoProvider;

    public FirehoseImpl_Factory(Provider<ClusterMetadata> clusterMetadataProvider, Provider<CloudResourcesInfo> cloudResourcesInfoProvider) {
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.cloudResourcesInfoProvider = cloudResourcesInfoProvider;
    }

    public FirehoseImpl get() {
        return FirehoseImpl_Factory.newInstance((ClusterMetadata)this.clusterMetadataProvider.get(), (CloudResourcesInfo)this.cloudResourcesInfoProvider.get());
    }

    public static FirehoseImpl_Factory create(Provider<ClusterMetadata> clusterMetadataProvider, Provider<CloudResourcesInfo> cloudResourcesInfoProvider) {
        return new FirehoseImpl_Factory(clusterMetadataProvider, cloudResourcesInfoProvider);
    }

    public static FirehoseImpl newInstance(ClusterMetadata clusterMetadata, CloudResourcesInfo cloudResourcesInfo) {
        return new FirehoseImpl(clusterMetadata, cloudResourcesInfo);
    }
}

