/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  io.fabric8.kubernetes.client.KubernetesClient
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.jobs;

import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.jobs.K8sAsyncJobTriggerServiceImpl;
import com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.fabric8.kubernetes.client.KubernetesClient;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class K8sAsyncJobTriggerServiceImpl_Factory
implements Factory<K8sAsyncJobTriggerServiceImpl> {
    private final Provider<KubernetesClient> kubernetesClientProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<CloudbridgeFlags> flagsProvider;
    private final Provider<InfraTelemetryPublisher> telemetryPublisherProvider;

    public K8sAsyncJobTriggerServiceImpl_Factory(Provider<KubernetesClient> kubernetesClientProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<CloudbridgeFlags> flagsProvider, Provider<InfraTelemetryPublisher> telemetryPublisherProvider) {
        this.kubernetesClientProvider = kubernetesClientProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.flagsProvider = flagsProvider;
        this.telemetryPublisherProvider = telemetryPublisherProvider;
    }

    public K8sAsyncJobTriggerServiceImpl get() {
        return K8sAsyncJobTriggerServiceImpl_Factory.newInstance((KubernetesClient)this.kubernetesClientProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get(), (CloudbridgeFlags)this.flagsProvider.get(), (InfraTelemetryPublisher)this.telemetryPublisherProvider.get());
    }

    public static K8sAsyncJobTriggerServiceImpl_Factory create(Provider<KubernetesClient> kubernetesClientProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<CloudbridgeFlags> flagsProvider, Provider<InfraTelemetryPublisher> telemetryPublisherProvider) {
        return new K8sAsyncJobTriggerServiceImpl_Factory(kubernetesClientProvider, clusterMetadataProvider, flagsProvider, telemetryPublisherProvider);
    }

    public static K8sAsyncJobTriggerServiceImpl newInstance(KubernetesClient kubernetesClient, ClusterMetadata clusterMetadata, CloudbridgeFlags flags, InfraTelemetryPublisher telemetryPublisher) {
        return new K8sAsyncJobTriggerServiceImpl(kubernetesClient, clusterMetadata, flags, telemetryPublisher);
    }
}

