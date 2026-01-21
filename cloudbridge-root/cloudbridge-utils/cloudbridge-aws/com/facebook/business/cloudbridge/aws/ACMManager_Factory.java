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
 *  software.amazon.awssdk.services.acm.AcmClient
 */
package com.facebook.business.cloudbridge.aws;

import com.facebook.business.cloudbridge.aws.ACMManager;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import software.amazon.awssdk.services.acm.AcmClient;

@ScopeMetadata
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class ACMManager_Factory
implements Factory<ACMManager> {
    private final Provider<AcmClient> acmClientCloudfrontProvider;
    private final Provider<AcmClient> acmClientProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public ACMManager_Factory(Provider<AcmClient> acmClientCloudfrontProvider, Provider<AcmClient> acmClientProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.acmClientCloudfrontProvider = acmClientCloudfrontProvider;
        this.acmClientProvider = acmClientProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public ACMManager get() {
        return ACMManager_Factory.newInstance((AcmClient)this.acmClientCloudfrontProvider.get(), (AcmClient)this.acmClientProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static ACMManager_Factory create(Provider<AcmClient> acmClientCloudfrontProvider, Provider<AcmClient> acmClientProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new ACMManager_Factory(acmClientCloudfrontProvider, acmClientProvider, clusterMetadataProvider);
    }

    public static ACMManager newInstance(AcmClient acmClientCloudfront, AcmClient acmClient, ClusterMetadata clusterMetadata) {
        return new ACMManager(acmClientCloudfront, acmClient, clusterMetadata);
    }
}

