/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl.eventProviderList;

import com.facebook.business.cloudbridge.cb.telemetry.impl.eventProviderList.EventProviderList;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.events.EventCountProvider;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.events.EventPublishErrorCodeProvider;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class EventProviderList_Factory
implements Factory<EventProviderList> {
    private final Provider<EventCountProvider> eventCountProvider;
    private final Provider<EventPublishErrorCodeProvider> eventPublishErrorCodeProvider;

    public EventProviderList_Factory(Provider<EventCountProvider> eventCountProvider, Provider<EventPublishErrorCodeProvider> eventPublishErrorCodeProvider) {
        this.eventCountProvider = eventCountProvider;
        this.eventPublishErrorCodeProvider = eventPublishErrorCodeProvider;
    }

    public EventProviderList get() {
        return EventProviderList_Factory.newInstance((EventCountProvider)this.eventCountProvider.get(), (EventPublishErrorCodeProvider)this.eventPublishErrorCodeProvider.get());
    }

    public static EventProviderList_Factory create(Provider<EventCountProvider> eventCountProvider, Provider<EventPublishErrorCodeProvider> eventPublishErrorCodeProvider) {
        return new EventProviderList_Factory(eventCountProvider, eventPublishErrorCodeProvider);
    }

    public static EventProviderList newInstance(EventCountProvider eventCountProvider, EventPublishErrorCodeProvider eventPublishErrorCodeProvider) {
        return new EventProviderList(eventCountProvider, eventPublishErrorCodeProvider);
    }
}

