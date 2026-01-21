/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.eventMetrics.EventMetricsCollectionService
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.eventMetrics;

import com.facebook.business.cloudbridge.eventMetrics.EventMetricsCollectionService;
import com.facebook.business.cloudbridge.eventMetrics.EventMetricsServiceModule;
import com.facebook.business.cloudbridge.eventMetrics.eventMetricsCollection.GkeEventMetricsCollectionService;
import com.facebook.business.cloudbridge.eventMetrics.eventMetricsCollection.NoopEventMetricsCollectionService;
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
public final class EventMetricsServiceModule_ProvideEventMetricsCollectionServiceFactory
implements Factory<EventMetricsCollectionService> {
    private final EventMetricsServiceModule module;
    private final Provider<GkeEventMetricsCollectionService> gkeMetricsCollectionProvider;
    private final Provider<NoopEventMetricsCollectionService> noopMetricsCollectionProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public EventMetricsServiceModule_ProvideEventMetricsCollectionServiceFactory(EventMetricsServiceModule module, Provider<GkeEventMetricsCollectionService> gkeMetricsCollectionProvider, Provider<NoopEventMetricsCollectionService> noopMetricsCollectionProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.module = module;
        this.gkeMetricsCollectionProvider = gkeMetricsCollectionProvider;
        this.noopMetricsCollectionProvider = noopMetricsCollectionProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public EventMetricsCollectionService get() {
        return EventMetricsServiceModule_ProvideEventMetricsCollectionServiceFactory.provideEventMetricsCollectionService(this.module, this.gkeMetricsCollectionProvider, this.noopMetricsCollectionProvider, (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static EventMetricsServiceModule_ProvideEventMetricsCollectionServiceFactory create(EventMetricsServiceModule module, Provider<GkeEventMetricsCollectionService> gkeMetricsCollectionProvider, Provider<NoopEventMetricsCollectionService> noopMetricsCollectionProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new EventMetricsServiceModule_ProvideEventMetricsCollectionServiceFactory(module, gkeMetricsCollectionProvider, noopMetricsCollectionProvider, clusterMetadataProvider);
    }

    public static EventMetricsCollectionService provideEventMetricsCollectionService(EventMetricsServiceModule instance, Provider<GkeEventMetricsCollectionService> gkeMetricsCollection, Provider<NoopEventMetricsCollectionService> noopMetricsCollection, ClusterMetadata clusterMetadata) {
        return (EventMetricsCollectionService)Preconditions.checkNotNullFromProvides((Object)instance.provideEventMetricsCollectionService(gkeMetricsCollection, noopMetricsCollection, clusterMetadata));
    }
}

