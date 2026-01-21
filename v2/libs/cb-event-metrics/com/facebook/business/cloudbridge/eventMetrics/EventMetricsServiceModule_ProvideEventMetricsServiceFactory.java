/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.eventMetrics.EventMetricsService
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.eventMetrics;

import com.facebook.business.cloudbridge.eventMetrics.EventMetricsService;
import com.facebook.business.cloudbridge.eventMetrics.EventMetricsServiceImpl;
import com.facebook.business.cloudbridge.eventMetrics.EventMetricsServiceModule;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class EventMetricsServiceModule_ProvideEventMetricsServiceFactory
implements Factory<EventMetricsService> {
    private final EventMetricsServiceModule module;
    private final Provider<EventMetricsServiceImpl> eventMetricsServiceImplProvider;

    public EventMetricsServiceModule_ProvideEventMetricsServiceFactory(EventMetricsServiceModule module, Provider<EventMetricsServiceImpl> eventMetricsServiceImplProvider) {
        this.module = module;
        this.eventMetricsServiceImplProvider = eventMetricsServiceImplProvider;
    }

    public EventMetricsService get() {
        return EventMetricsServiceModule_ProvideEventMetricsServiceFactory.provideEventMetricsService(this.module, (EventMetricsServiceImpl)this.eventMetricsServiceImplProvider.get());
    }

    public static EventMetricsServiceModule_ProvideEventMetricsServiceFactory create(EventMetricsServiceModule module, Provider<EventMetricsServiceImpl> eventMetricsServiceImplProvider) {
        return new EventMetricsServiceModule_ProvideEventMetricsServiceFactory(module, eventMetricsServiceImplProvider);
    }

    public static EventMetricsService provideEventMetricsService(EventMetricsServiceModule instance, EventMetricsServiceImpl eventMetricsServiceImpl) {
        return (EventMetricsService)Preconditions.checkNotNullFromProvides((Object)instance.provideEventMetricsService(eventMetricsServiceImpl));
    }
}

