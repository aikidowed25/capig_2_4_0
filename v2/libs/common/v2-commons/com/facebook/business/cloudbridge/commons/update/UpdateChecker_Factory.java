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
package com.facebook.business.cloudbridge.commons.update;

import com.facebook.business.cloudbridge.commons.update.UpdateChecker;
import com.facebook.business.cloudbridge.commons.web.GraphApiClient;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class UpdateChecker_Factory
implements Factory<UpdateChecker> {
    private final Provider<GraphApiClient> graphApiClientProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public UpdateChecker_Factory(Provider<GraphApiClient> graphApiClientProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.graphApiClientProvider = graphApiClientProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public UpdateChecker get() {
        return UpdateChecker_Factory.newInstance((GraphApiClient)this.graphApiClientProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static UpdateChecker_Factory create(Provider<GraphApiClient> graphApiClientProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new UpdateChecker_Factory(graphApiClientProvider, clusterMetadataProvider);
    }

    public static UpdateChecker newInstance(GraphApiClient graphApiClient, ClusterMetadata clusterMetadata) {
        return new UpdateChecker(graphApiClient, clusterMetadata);
    }
}

