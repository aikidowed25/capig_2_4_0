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

import com.facebook.business.cloudbridge.cb.telemetry.impl.eventProviderList.AhpDebugEventProviderList;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.events.AhpEventCountProvider;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.events.AhpEventSourceAndDestinationCountProvider;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.events.EventBreakdownProvider;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.events.EventPublishErrorCodeProvider;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AhpDebugEventProviderList_Factory
implements Factory<AhpDebugEventProviderList> {
    private final Provider<AhpEventCountProvider> ahpEventCountProvider;
    private final Provider<EventPublishErrorCodeProvider> eventPublishErrorCodeProvider;
    private final Provider<EventBreakdownProvider> eventBreakdownProvider;
    private final Provider<AhpEventSourceAndDestinationCountProvider> ahpEventSourceAndDestinationCountProvider;

    public AhpDebugEventProviderList_Factory(Provider<AhpEventCountProvider> ahpEventCountProvider, Provider<EventPublishErrorCodeProvider> eventPublishErrorCodeProvider, Provider<EventBreakdownProvider> eventBreakdownProvider, Provider<AhpEventSourceAndDestinationCountProvider> ahpEventSourceAndDestinationCountProvider) {
        this.ahpEventCountProvider = ahpEventCountProvider;
        this.eventPublishErrorCodeProvider = eventPublishErrorCodeProvider;
        this.eventBreakdownProvider = eventBreakdownProvider;
        this.ahpEventSourceAndDestinationCountProvider = ahpEventSourceAndDestinationCountProvider;
    }

    public AhpDebugEventProviderList get() {
        return AhpDebugEventProviderList_Factory.newInstance((AhpEventCountProvider)this.ahpEventCountProvider.get(), (EventPublishErrorCodeProvider)this.eventPublishErrorCodeProvider.get(), (EventBreakdownProvider)this.eventBreakdownProvider.get(), (AhpEventSourceAndDestinationCountProvider)this.ahpEventSourceAndDestinationCountProvider.get());
    }

    public static AhpDebugEventProviderList_Factory create(Provider<AhpEventCountProvider> ahpEventCountProvider, Provider<EventPublishErrorCodeProvider> eventPublishErrorCodeProvider, Provider<EventBreakdownProvider> eventBreakdownProvider, Provider<AhpEventSourceAndDestinationCountProvider> ahpEventSourceAndDestinationCountProvider) {
        return new AhpDebugEventProviderList_Factory(ahpEventCountProvider, eventPublishErrorCodeProvider, eventBreakdownProvider, ahpEventSourceAndDestinationCountProvider);
    }

    public static AhpDebugEventProviderList newInstance(AhpEventCountProvider ahpEventCountProvider, EventPublishErrorCodeProvider eventPublishErrorCodeProvider, EventBreakdownProvider eventBreakdownProvider, AhpEventSourceAndDestinationCountProvider ahpEventSourceAndDestinationCountProvider) {
        return new AhpDebugEventProviderList(ahpEventCountProvider, eventPublishErrorCodeProvider, eventBreakdownProvider, ahpEventSourceAndDestinationCountProvider);
    }
}

