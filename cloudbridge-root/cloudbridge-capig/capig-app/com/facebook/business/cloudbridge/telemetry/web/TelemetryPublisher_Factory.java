/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.domainmanagement.DomainHelper
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.storage.config.ConfigAccessor
 *  com.facebook.business.cloudbridge.telemetry.web.TelemetryPublisher
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  io.vertx.ext.web.client.WebClient
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.telemetry.web;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.domainmanagement.DomainHelper;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.storage.config.ConfigAccessor;
import com.facebook.business.cloudbridge.telemetry.web.TelemetryPublisher;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.vertx.ext.web.client.WebClient;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class TelemetryPublisher_Factory
implements Factory<TelemetryPublisher> {
    private final Provider<WebClient> webClientProvider;
    private final Provider<ConfigAccessor> configAccessorProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<DomainHelper> domainHelperProvider;
    private final Provider<CloudBridgeScopes> scopesProvider;

    public TelemetryPublisher_Factory(Provider<WebClient> webClientProvider, Provider<ConfigAccessor> configAccessorProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<DomainHelper> domainHelperProvider, Provider<CloudBridgeScopes> scopesProvider) {
        this.webClientProvider = webClientProvider;
        this.configAccessorProvider = configAccessorProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.domainHelperProvider = domainHelperProvider;
        this.scopesProvider = scopesProvider;
    }

    public TelemetryPublisher get() {
        return TelemetryPublisher_Factory.newInstance((WebClient)this.webClientProvider.get(), (ConfigAccessor)this.configAccessorProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get(), (DomainHelper)this.domainHelperProvider.get(), (CloudBridgeScopes)this.scopesProvider.get());
    }

    public static TelemetryPublisher_Factory create(Provider<WebClient> webClientProvider, Provider<ConfigAccessor> configAccessorProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<DomainHelper> domainHelperProvider, Provider<CloudBridgeScopes> scopesProvider) {
        return new TelemetryPublisher_Factory(webClientProvider, configAccessorProvider, clusterMetadataProvider, domainHelperProvider, scopesProvider);
    }

    public static TelemetryPublisher newInstance(WebClient webClient, ConfigAccessor configAccessor, ClusterMetadata clusterMetadata, DomainHelper domainHelper, CloudBridgeScopes scopes) {
        return new TelemetryPublisher(webClient, configAccessor, clusterMetadata, domainHelper, scopes);
    }
}

