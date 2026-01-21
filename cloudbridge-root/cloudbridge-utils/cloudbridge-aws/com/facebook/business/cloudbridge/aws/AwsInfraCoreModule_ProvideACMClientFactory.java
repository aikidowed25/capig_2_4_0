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
 *  software.amazon.awssdk.services.acm.AcmClient
 */
package com.facebook.business.cloudbridge.aws;

import com.facebook.business.cloudbridge.aws.AwsInfraCoreModule;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import software.amazon.awssdk.services.acm.AcmClient;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class AwsInfraCoreModule_ProvideACMClientFactory
implements Factory<AcmClient> {
    private final AwsInfraCoreModule module;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public AwsInfraCoreModule_ProvideACMClientFactory(AwsInfraCoreModule module, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.module = module;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public AcmClient get() {
        return AwsInfraCoreModule_ProvideACMClientFactory.provideACMClient(this.module, (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static AwsInfraCoreModule_ProvideACMClientFactory create(AwsInfraCoreModule module, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new AwsInfraCoreModule_ProvideACMClientFactory(module, clusterMetadataProvider);
    }

    public static AcmClient provideACMClient(AwsInfraCoreModule instance, ClusterMetadata clusterMetadata) {
        return (AcmClient)Preconditions.checkNotNullFromProvides((Object)instance.provideACMClient(clusterMetadata));
    }
}

