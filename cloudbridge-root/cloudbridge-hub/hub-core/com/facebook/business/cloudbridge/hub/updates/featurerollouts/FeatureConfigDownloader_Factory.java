/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.web.GraphApiClient
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.storage.config.ConfigAccessor
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.updates.featurerollouts;

import com.facebook.business.cloudbridge.commons.web.GraphApiClient;
import com.facebook.business.cloudbridge.hub.updates.featurerollouts.FeatureConfigDownloader;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.storage.config.ConfigAccessor;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class FeatureConfigDownloader_Factory
implements Factory<FeatureConfigDownloader> {
    private final Provider<GraphApiClient> graphApiClientProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<ConfigAccessor> configAccessorProvider;

    public FeatureConfigDownloader_Factory(Provider<GraphApiClient> graphApiClientProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<ConfigAccessor> configAccessorProvider) {
        this.graphApiClientProvider = graphApiClientProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.configAccessorProvider = configAccessorProvider;
    }

    public FeatureConfigDownloader get() {
        return FeatureConfigDownloader_Factory.newInstance((GraphApiClient)this.graphApiClientProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get(), (ConfigAccessor)this.configAccessorProvider.get());
    }

    public static FeatureConfigDownloader_Factory create(Provider<GraphApiClient> graphApiClientProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<ConfigAccessor> configAccessorProvider) {
        return new FeatureConfigDownloader_Factory(graphApiClientProvider, clusterMetadataProvider, configAccessorProvider);
    }

    public static FeatureConfigDownloader newInstance(GraphApiClient graphApiClient, ClusterMetadata clusterMetadata, ConfigAccessor configAccessor) {
        return new FeatureConfigDownloader(graphApiClient, clusterMetadata, configAccessor);
    }
}

