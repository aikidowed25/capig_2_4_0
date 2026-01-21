/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.audience.infra.AudienceDatabase
 *  com.facebook.business.audience.infra.AudienceTableManager
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.storage.daos.impl;

import com.facebook.business.audience.daos.interfaces.AudienceTableMetadataDao;
import com.facebook.business.audience.infra.AudienceDatabase;
import com.facebook.business.audience.infra.AudienceTableManager;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.storage.daos.impl.StorageTableCreatorImpl;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class StorageTableCreatorImpl_Factory
implements Factory<StorageTableCreatorImpl> {
    private final Provider<AudienceTableMetadataDao> audienceTableMetadataDaoProvider;
    private final Provider<AudienceTableManager> audienceTableManagerProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<AudienceDatabase> audienceDatabaseProvider;

    public StorageTableCreatorImpl_Factory(Provider<AudienceTableMetadataDao> audienceTableMetadataDaoProvider, Provider<AudienceTableManager> audienceTableManagerProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<AudienceDatabase> audienceDatabaseProvider) {
        this.audienceTableMetadataDaoProvider = audienceTableMetadataDaoProvider;
        this.audienceTableManagerProvider = audienceTableManagerProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.audienceDatabaseProvider = audienceDatabaseProvider;
    }

    public StorageTableCreatorImpl get() {
        return StorageTableCreatorImpl_Factory.newInstance((AudienceTableMetadataDao)this.audienceTableMetadataDaoProvider.get(), (AudienceTableManager)this.audienceTableManagerProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get(), (AudienceDatabase)this.audienceDatabaseProvider.get());
    }

    public static StorageTableCreatorImpl_Factory create(Provider<AudienceTableMetadataDao> audienceTableMetadataDaoProvider, Provider<AudienceTableManager> audienceTableManagerProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<AudienceDatabase> audienceDatabaseProvider) {
        return new StorageTableCreatorImpl_Factory(audienceTableMetadataDaoProvider, audienceTableManagerProvider, clusterMetadataProvider, audienceDatabaseProvider);
    }

    public static StorageTableCreatorImpl newInstance(AudienceTableMetadataDao audienceTableMetadataDao, AudienceTableManager audienceTableManager, ClusterMetadata clusterMetadata, AudienceDatabase audienceDatabase) {
        return new StorageTableCreatorImpl(audienceTableMetadataDao, audienceTableManager, clusterMetadata, audienceDatabase);
    }
}

