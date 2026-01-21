/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors.UserDataFieldProcessor
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.dataplane;

import com.facebook.business.cloudbridge.dataplane.EventHandlerUtils;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors.UserDataFieldProcessor;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class EventHandlerUtils_Factory
implements Factory<EventHandlerUtils> {
    private final Provider<UserDataFieldProcessor> userDataFieldProcessorProvider;
    private final Provider<CloudbridgeMetrics> metricsProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public EventHandlerUtils_Factory(Provider<UserDataFieldProcessor> userDataFieldProcessorProvider, Provider<CloudbridgeMetrics> metricsProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.userDataFieldProcessorProvider = userDataFieldProcessorProvider;
        this.metricsProvider = metricsProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public EventHandlerUtils get() {
        return EventHandlerUtils_Factory.newInstance((UserDataFieldProcessor)this.userDataFieldProcessorProvider.get(), (CloudbridgeMetrics)this.metricsProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static EventHandlerUtils_Factory create(Provider<UserDataFieldProcessor> userDataFieldProcessorProvider, Provider<CloudbridgeMetrics> metricsProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new EventHandlerUtils_Factory(userDataFieldProcessorProvider, metricsProvider, clusterMetadataProvider);
    }

    public static EventHandlerUtils newInstance(UserDataFieldProcessor userDataFieldProcessor, CloudbridgeMetrics metrics, ClusterMetadata clusterMetadata) {
        return new EventHandlerUtils(userDataFieldProcessor, metrics, clusterMetadata);
    }
}

