/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ingress.IngressDomainService
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl.providers.eks;

import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.eks.ALBHostMetricsProvider;
import com.facebook.business.cloudbridge.infra.core.ingress.IngressDomainService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class ALBHostMetricsProvider_Factory
implements Factory<ALBHostMetricsProvider> {
    private final Provider<IngressDomainService> ingressDomainServiceProvider;

    public ALBHostMetricsProvider_Factory(Provider<IngressDomainService> ingressDomainServiceProvider) {
        this.ingressDomainServiceProvider = ingressDomainServiceProvider;
    }

    public ALBHostMetricsProvider get() {
        return ALBHostMetricsProvider_Factory.newInstance((IngressDomainService)this.ingressDomainServiceProvider.get());
    }

    public static ALBHostMetricsProvider_Factory create(Provider<IngressDomainService> ingressDomainServiceProvider) {
        return new ALBHostMetricsProvider_Factory(ingressDomainServiceProvider);
    }

    public static ALBHostMetricsProvider newInstance(IngressDomainService ingressDomainService) {
        return new ALBHostMetricsProvider(ingressDomainService);
    }
}

