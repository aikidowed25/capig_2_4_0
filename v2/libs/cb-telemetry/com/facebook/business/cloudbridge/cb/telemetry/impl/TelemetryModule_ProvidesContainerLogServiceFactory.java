/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.cb.telemetry.ContainerLogService
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl;

import com.facebook.business.cloudbridge.cb.telemetry.ContainerLogService;
import com.facebook.business.cloudbridge.cb.telemetry.impl.TelemetryModule;
import com.facebook.business.cloudbridge.cb.telemetry.impl.containerlogs.AppRunnerContainerLogService;
import com.facebook.business.cloudbridge.cb.telemetry.impl.containerlogs.K8sContainerLogService;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class TelemetryModule_ProvidesContainerLogServiceFactory
implements Factory<ContainerLogService> {
    private final TelemetryModule module;
    private final Provider<K8sContainerLogService> k8sContainerLogServiceProvider;
    private final Provider<AppRunnerContainerLogService> appRunnerContainerLogServiceProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public TelemetryModule_ProvidesContainerLogServiceFactory(TelemetryModule module, Provider<K8sContainerLogService> k8sContainerLogServiceProvider, Provider<AppRunnerContainerLogService> appRunnerContainerLogServiceProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.module = module;
        this.k8sContainerLogServiceProvider = k8sContainerLogServiceProvider;
        this.appRunnerContainerLogServiceProvider = appRunnerContainerLogServiceProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public ContainerLogService get() {
        return TelemetryModule_ProvidesContainerLogServiceFactory.providesContainerLogService(this.module, this.k8sContainerLogServiceProvider, this.appRunnerContainerLogServiceProvider, (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static TelemetryModule_ProvidesContainerLogServiceFactory create(TelemetryModule module, Provider<K8sContainerLogService> k8sContainerLogServiceProvider, Provider<AppRunnerContainerLogService> appRunnerContainerLogServiceProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new TelemetryModule_ProvidesContainerLogServiceFactory(module, k8sContainerLogServiceProvider, appRunnerContainerLogServiceProvider, clusterMetadataProvider);
    }

    public static ContainerLogService providesContainerLogService(TelemetryModule instance, Provider<K8sContainerLogService> k8sContainerLogService, Provider<AppRunnerContainerLogService> appRunnerContainerLogService, ClusterMetadata clusterMetadata) {
        return (ContainerLogService)Preconditions.checkNotNullFromProvides((Object)instance.providesContainerLogService(k8sContainerLogService, appRunnerContainerLogService, clusterMetadata));
    }
}

