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

import com.facebook.business.cloudbridge.cb.telemetry.impl.eventProviderList.ProducerEventProviderList;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.events.ProducerEventCountProvider;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class ProducerEventProviderList_Factory
implements Factory<ProducerEventProviderList> {
    private final Provider<ProducerEventCountProvider> producerEventCountProvider;

    public ProducerEventProviderList_Factory(Provider<ProducerEventCountProvider> producerEventCountProvider) {
        this.producerEventCountProvider = producerEventCountProvider;
    }

    public ProducerEventProviderList get() {
        return ProducerEventProviderList_Factory.newInstance((ProducerEventCountProvider)this.producerEventCountProvider.get());
    }

    public static ProducerEventProviderList_Factory create(Provider<ProducerEventCountProvider> producerEventCountProvider) {
        return new ProducerEventProviderList_Factory(producerEventCountProvider);
    }

    public static ProducerEventProviderList newInstance(ProducerEventCountProvider producerEventCountProvider) {
        return new ProducerEventProviderList(producerEventCountProvider);
    }
}

