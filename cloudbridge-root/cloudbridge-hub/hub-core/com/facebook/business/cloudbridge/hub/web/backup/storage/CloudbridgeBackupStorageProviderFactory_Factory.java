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
package com.facebook.business.cloudbridge.hub.web.backup.storage;

import com.facebook.business.cloudbridge.hub.web.backup.storage.CloudbridgeBackupStorageProviderFactory;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class CloudbridgeBackupStorageProviderFactory_Factory
implements Factory<CloudbridgeBackupStorageProviderFactory> {
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<String> storageBucketNameProvider;

    public CloudbridgeBackupStorageProviderFactory_Factory(Provider<ClusterMetadata> clusterMetadataProvider, Provider<String> storageBucketNameProvider) {
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.storageBucketNameProvider = storageBucketNameProvider;
    }

    public CloudbridgeBackupStorageProviderFactory get() {
        return CloudbridgeBackupStorageProviderFactory_Factory.newInstance((ClusterMetadata)this.clusterMetadataProvider.get(), (String)this.storageBucketNameProvider.get());
    }

    public static CloudbridgeBackupStorageProviderFactory_Factory create(Provider<ClusterMetadata> clusterMetadataProvider, Provider<String> storageBucketNameProvider) {
        return new CloudbridgeBackupStorageProviderFactory_Factory(clusterMetadataProvider, storageBucketNameProvider);
    }

    public static CloudbridgeBackupStorageProviderFactory newInstance(ClusterMetadata clusterMetadata, String storageBucketName) {
        return new CloudbridgeBackupStorageProviderFactory(clusterMetadata, storageBucketName);
    }
}

