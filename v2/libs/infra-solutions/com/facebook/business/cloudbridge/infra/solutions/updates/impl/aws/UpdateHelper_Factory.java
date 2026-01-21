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
package com.facebook.business.cloudbridge.infra.solutions.updates.impl.aws;

import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.aws.UpdateHelper;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class UpdateHelper_Factory
implements Factory<UpdateHelper> {
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public UpdateHelper_Factory(Provider<ClusterMetadata> clusterMetadataProvider) {
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public UpdateHelper get() {
        return UpdateHelper_Factory.newInstance((ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static UpdateHelper_Factory create(Provider<ClusterMetadata> clusterMetadataProvider) {
        return new UpdateHelper_Factory(clusterMetadataProvider);
    }

    public static UpdateHelper newInstance(ClusterMetadata clusterMetadata) {
        return new UpdateHelper(clusterMetadata);
    }
}

