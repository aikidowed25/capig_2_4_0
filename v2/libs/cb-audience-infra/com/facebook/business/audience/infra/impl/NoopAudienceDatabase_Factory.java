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

import com.facebook.business.audience.infra.impl.NoopAudienceDatabase;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class NoopAudienceDatabase_Factory
implements Factory<NoopAudienceDatabase> {
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public NoopAudienceDatabase_Factory(Provider<ClusterMetadata> clusterMetadataProvider) {
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public NoopAudienceDatabase get() {
        return NoopAudienceDatabase_Factory.newInstance((ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static NoopAudienceDatabase_Factory create(Provider<ClusterMetadata> clusterMetadataProvider) {
        return new NoopAudienceDatabase_Factory(clusterMetadataProvider);
    }

    public static NoopAudienceDatabase newInstance(ClusterMetadata clusterMetadata) {
        return new NoopAudienceDatabase(clusterMetadata);
    }
}

