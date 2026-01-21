/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.metrics.eventmetrics.Counters
 *  com.meta.business.cloudbridge.pipeline.observers.PurchaseEventValidationObserver
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.meta.business.cloudbridge.pipeline.observers;

import com.facebook.business.cloudbridge.metrics.eventmetrics.Counters;
import com.meta.business.cloudbridge.pipeline.observers.PurchaseEventValidationObserver;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class PurchaseEventValidationObserver_Factory
implements Factory<PurchaseEventValidationObserver> {
    private final Provider<Counters> countersProvider;

    public PurchaseEventValidationObserver_Factory(Provider<Counters> countersProvider) {
        this.countersProvider = countersProvider;
    }

    public PurchaseEventValidationObserver get() {
        return PurchaseEventValidationObserver_Factory.newInstance((Counters)this.countersProvider.get());
    }

    public static PurchaseEventValidationObserver_Factory create(Provider<Counters> countersProvider) {
        return new PurchaseEventValidationObserver_Factory(countersProvider);
    }

    public static PurchaseEventValidationObserver newInstance(Counters counters) {
        return new PurchaseEventValidationObserver(counters);
    }
}

