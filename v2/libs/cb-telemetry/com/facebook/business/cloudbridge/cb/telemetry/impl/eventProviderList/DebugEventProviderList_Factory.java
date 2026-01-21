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

import com.facebook.business.cloudbridge.cb.telemetry.impl.eventProviderList.DebugEventProviderList;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.events.EventBreakdownProvider;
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
public final class DebugEventProviderList_Factory
implements Factory<DebugEventProviderList> {
    private final Provider<EventCountProvider> eventCountProvider;
    private final Provider<EventPublishErrorCodeProvider> eventPublishErrorCodeProvider;
    private final Provider<EventBreakdownProvider> eventBreakdownProvider;

    public DebugEventProviderList_Factory(Provider<EventCountProvider> eventCountProvider, Provider<EventPublishErrorCodeProvider> eventPublishErrorCodeProvider, Provider<EventBreakdownProvider> eventBreakdownProvider) {
        this.eventCountProvider = eventCountProvider;
        this.eventPublishErrorCodeProvider = eventPublishErrorCodeProvider;
        this.eventBreakdownProvider = eventBreakdownProvider;
    }

    public DebugEventProviderList get() {
        return DebugEventProviderList_Factory.newInstance((EventCountProvider)this.eventCountProvider.get(), (EventPublishErrorCodeProvider)this.eventPublishErrorCodeProvider.get(), (EventBreakdownProvider)this.eventBreakdownProvider.get());
    }

    public static DebugEventProviderList_Factory create(Provider<EventCountProvider> eventCountProvider, Provider<EventPublishErrorCodeProvider> eventPublishErrorCodeProvider, Provider<EventBreakdownProvider> eventBreakdownProvider) {
        return new DebugEventProviderList_Factory(eventCountProvider, eventPublishErrorCodeProvider, eventBreakdownProvider);
    }

    public static DebugEventProviderList newInstance(EventCountProvider eventCountProvider, EventPublishErrorCodeProvider eventPublishErrorCodeProvider, EventBreakdownProvider eventBreakdownProvider) {
        return new DebugEventProviderList(eventCountProvider, eventPublishErrorCodeProvider, eventBreakdownProvider);
    }
}

