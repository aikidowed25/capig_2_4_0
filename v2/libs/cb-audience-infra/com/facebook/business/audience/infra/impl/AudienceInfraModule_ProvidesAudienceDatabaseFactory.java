/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.audience.infra.AudienceDatabase
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.audience.infra.impl;

import com.facebook.business.audience.infra.AudienceDatabase;
import com.facebook.business.audience.infra.impl.AWSAudienceDatabase;
import com.facebook.business.audience.infra.impl.AudienceInfraModule;
import com.facebook.business.audience.infra.impl.NoopAudienceDatabase;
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
public final class AudienceInfraModule_ProvidesAudienceDatabaseFactory
implements Factory<AudienceDatabase> {
    private final AudienceInfraModule module;
    private final Provider<AWSAudienceDatabase> awsAudienceDatabaseProvider;
    private final Provider<NoopAudienceDatabase> noopAudienceDatabaseProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public AudienceInfraModule_ProvidesAudienceDatabaseFactory(AudienceInfraModule module, Provider<AWSAudienceDatabase> awsAudienceDatabaseProvider, Provider<NoopAudienceDatabase> noopAudienceDatabaseProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.module = module;
        this.awsAudienceDatabaseProvider = awsAudienceDatabaseProvider;
        this.noopAudienceDatabaseProvider = noopAudienceDatabaseProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public AudienceDatabase get() {
        return AudienceInfraModule_ProvidesAudienceDatabaseFactory.providesAudienceDatabase(this.module, (AWSAudienceDatabase)this.awsAudienceDatabaseProvider.get(), (NoopAudienceDatabase)this.noopAudienceDatabaseProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static AudienceInfraModule_ProvidesAudienceDatabaseFactory create(AudienceInfraModule module, Provider<AWSAudienceDatabase> awsAudienceDatabaseProvider, Provider<NoopAudienceDatabase> noopAudienceDatabaseProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new AudienceInfraModule_ProvidesAudienceDatabaseFactory(module, awsAudienceDatabaseProvider, noopAudienceDatabaseProvider, clusterMetadataProvider);
    }

    public static AudienceDatabase providesAudienceDatabase(AudienceInfraModule instance, AWSAudienceDatabase awsAudienceDatabase, NoopAudienceDatabase noopAudienceDatabase, ClusterMetadata clusterMetadata) {
        return (AudienceDatabase)Preconditions.checkNotNullFromProvides((Object)instance.providesAudienceDatabase(awsAudienceDatabase, noopAudienceDatabase, clusterMetadata));
    }
}

