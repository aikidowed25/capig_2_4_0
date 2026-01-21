/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.cloudflare.cloudflareclient.CloudflareClient
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher
 *  com.fasterxml.jackson.databind.ObjectMapper
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare;

import com.facebook.business.cloudbridge.cloudflare.cloudflareclient.CloudflareClient;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.CloudflareSnippetCreator;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher;
import com.fasterxml.jackson.databind.ObjectMapper;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class CloudflareSnippetCreator_Factory
implements Factory<CloudflareSnippetCreator> {
    private final Provider<CloudflareClient> cloudflareClientProvider;
    private final Provider<ObjectMapper> objectMapperProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<InfraTelemetryPublisher> infraTelemetryPublisherProvider;

    public CloudflareSnippetCreator_Factory(Provider<CloudflareClient> cloudflareClientProvider, Provider<ObjectMapper> objectMapperProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<InfraTelemetryPublisher> infraTelemetryPublisherProvider) {
        this.cloudflareClientProvider = cloudflareClientProvider;
        this.objectMapperProvider = objectMapperProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.infraTelemetryPublisherProvider = infraTelemetryPublisherProvider;
    }

    public CloudflareSnippetCreator get() {
        return CloudflareSnippetCreator_Factory.newInstance((CloudflareClient)this.cloudflareClientProvider.get(), (ObjectMapper)this.objectMapperProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get(), (InfraTelemetryPublisher)this.infraTelemetryPublisherProvider.get());
    }

    public static CloudflareSnippetCreator_Factory create(Provider<CloudflareClient> cloudflareClientProvider, Provider<ObjectMapper> objectMapperProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<InfraTelemetryPublisher> infraTelemetryPublisherProvider) {
        return new CloudflareSnippetCreator_Factory(cloudflareClientProvider, objectMapperProvider, clusterMetadataProvider, infraTelemetryPublisherProvider);
    }

    public static CloudflareSnippetCreator newInstance(CloudflareClient cloudflareClient, ObjectMapper objectMapper, ClusterMetadata clusterMetadata, InfraTelemetryPublisher infraTelemetryPublisher) {
        return new CloudflareSnippetCreator(cloudflareClient, objectMapper, clusterMetadata, infraTelemetryPublisher);
    }
}

