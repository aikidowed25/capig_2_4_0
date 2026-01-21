/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.autoscale.QPSService
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl.providers.common;

import com.facebook.business.cloudbridge.autoscale.QPSService;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.common.PeakQPSProvider;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class PeakQPSProvider_Factory
implements Factory<PeakQPSProvider> {
    private final Provider<QPSService> qpsServiceProvider;

    public PeakQPSProvider_Factory(Provider<QPSService> qpsServiceProvider) {
        this.qpsServiceProvider = qpsServiceProvider;
    }

    public PeakQPSProvider get() {
        return PeakQPSProvider_Factory.newInstance((QPSService)this.qpsServiceProvider.get());
    }

    public static PeakQPSProvider_Factory create(Provider<QPSService> qpsServiceProvider) {
        return new PeakQPSProvider_Factory(qpsServiceProvider);
    }

    public static PeakQPSProvider newInstance(QPSService qpsService) {
        return new PeakQPSProvider(qpsService);
    }
}

