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

import com.facebook.business.cloudbridge.cb.telemetry.impl.eventProviderList.AhpEventProviderList;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.events.AhpEventCountProvider;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.events.AhpEventSourceAndDestinationCountProvider;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.events.EventPublishErrorCodeProvider;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AhpEventProviderList_Factory
implements Factory<AhpEventProviderList> {
    private final Provider<AhpEventCountProvider> ahpEventCountProvider;
    private final Provider<EventPublishErrorCodeProvider> eventPublishErrorCodeProvider;
    private final Provider<AhpEventSourceAndDestinationCountProvider> ahpEventSourceAndDestinationCountProvider;

    public AhpEventProviderList_Factory(Provider<AhpEventCountProvider> ahpEventCountProvider, Provider<EventPublishErrorCodeProvider> eventPublishErrorCodeProvider, Provider<AhpEventSourceAndDestinationCountProvider> ahpEventSourceAndDestinationCountProvider) {
        this.ahpEventCountProvider = ahpEventCountProvider;
        this.eventPublishErrorCodeProvider = eventPublishErrorCodeProvider;
        this.ahpEventSourceAndDestinationCountProvider = ahpEventSourceAndDestinationCountProvider;
    }

    public AhpEventProviderList get() {
        return AhpEventProviderList_Factory.newInstance((AhpEventCountProvider)this.ahpEventCountProvider.get(), (EventPublishErrorCodeProvider)this.eventPublishErrorCodeProvider.get(), (AhpEventSourceAndDestinationCountProvider)this.ahpEventSourceAndDestinationCountProvider.get());
    }

    public static AhpEventProviderList_Factory create(Provider<AhpEventCountProvider> ahpEventCountProvider, Provider<EventPublishErrorCodeProvider> eventPublishErrorCodeProvider, Provider<AhpEventSourceAndDestinationCountProvider> ahpEventSourceAndDestinationCountProvider) {
        return new AhpEventProviderList_Factory(ahpEventCountProvider, eventPublishErrorCodeProvider, ahpEventSourceAndDestinationCountProvider);
    }

    public static AhpEventProviderList newInstance(AhpEventCountProvider ahpEventCountProvider, EventPublishErrorCodeProvider eventPublishErrorCodeProvider, AhpEventSourceAndDestinationCountProvider ahpEventSourceAndDestinationCountProvider) {
        return new AhpEventProviderList(ahpEventCountProvider, eventPublishErrorCodeProvider, ahpEventSourceAndDestinationCountProvider);
    }
}

