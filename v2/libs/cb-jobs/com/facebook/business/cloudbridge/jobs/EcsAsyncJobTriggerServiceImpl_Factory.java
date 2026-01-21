/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.JobMetadata
 *  com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 *  software.amazon.awssdk.services.ecs.EcsClient
 */
package com.facebook.business.cloudbridge.jobs;

import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.JobMetadata;
import com.facebook.business.cloudbridge.jobs.EcsAsyncJobTriggerServiceImpl;
import com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import software.amazon.awssdk.services.ecs.EcsClient;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class EcsAsyncJobTriggerServiceImpl_Factory
implements Factory<EcsAsyncJobTriggerServiceImpl> {
    private final Provider<EcsClient> ecsClientProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<JobMetadata> jobMetadataProvider;
    private final Provider<CloudbridgeFlags> flagsProvider;
    private final Provider<InfraTelemetryPublisher> telemetryPublisherProvider;

    public EcsAsyncJobTriggerServiceImpl_Factory(Provider<EcsClient> ecsClientProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<JobMetadata> jobMetadataProvider, Provider<CloudbridgeFlags> flagsProvider, Provider<InfraTelemetryPublisher> telemetryPublisherProvider) {
        this.ecsClientProvider = ecsClientProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.jobMetadataProvider = jobMetadataProvider;
        this.flagsProvider = flagsProvider;
        this.telemetryPublisherProvider = telemetryPublisherProvider;
    }

    public EcsAsyncJobTriggerServiceImpl get() {
        return EcsAsyncJobTriggerServiceImpl_Factory.newInstance((EcsClient)this.ecsClientProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get(), (JobMetadata)this.jobMetadataProvider.get(), (CloudbridgeFlags)this.flagsProvider.get(), (InfraTelemetryPublisher)this.telemetryPublisherProvider.get());
    }

    public static EcsAsyncJobTriggerServiceImpl_Factory create(Provider<EcsClient> ecsClientProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<JobMetadata> jobMetadataProvider, Provider<CloudbridgeFlags> flagsProvider, Provider<InfraTelemetryPublisher> telemetryPublisherProvider) {
        return new EcsAsyncJobTriggerServiceImpl_Factory(ecsClientProvider, clusterMetadataProvider, jobMetadataProvider, flagsProvider, telemetryPublisherProvider);
    }

    public static EcsAsyncJobTriggerServiceImpl newInstance(EcsClient ecsClient, ClusterMetadata clusterMetadata, JobMetadata jobMetadata, CloudbridgeFlags flags, InfraTelemetryPublisher telemetryPublisher) {
        return new EcsAsyncJobTriggerServiceImpl(ecsClient, clusterMetadata, jobMetadata, flags, telemetryPublisher);
    }
}

