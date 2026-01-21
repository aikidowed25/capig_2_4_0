/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.metrics.eventmetrics.Counters
 *  com.meta.business.cloudbridge.pipeline.observers.MissingRequiredParameterObserver
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.meta.business.cloudbridge.pipeline.observers;

import com.facebook.business.cloudbridge.metrics.eventmetrics.Counters;
import com.meta.business.cloudbridge.pipeline.observers.MissingRequiredParameterObserver;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class MissingRequiredParameterObserver_Factory
implements Factory<MissingRequiredParameterObserver> {
    private final Provider<Counters> countersProvider;

    public MissingRequiredParameterObserver_Factory(Provider<Counters> countersProvider) {
        this.countersProvider = countersProvider;
    }

    public MissingRequiredParameterObserver get() {
        return MissingRequiredParameterObserver_Factory.newInstance((Counters)this.countersProvider.get());
    }

    public static MissingRequiredParameterObserver_Factory create(Provider<Counters> countersProvider) {
        return new MissingRequiredParameterObserver_Factory(countersProvider);
    }

    public static MissingRequiredParameterObserver newInstance(Counters counters) {
        return new MissingRequiredParameterObserver(counters);
    }
}

