/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.domainmanagement.DomainHelper
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl.providers.common;

import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.common.HostUrlMetricsProvider;
import com.facebook.business.cloudbridge.domainmanagement.DomainHelper;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class HostUrlMetricsProvider_Factory
implements Factory<HostUrlMetricsProvider> {
    private final Provider<DomainHelper> domainHelperProvider;

    public HostUrlMetricsProvider_Factory(Provider<DomainHelper> domainHelperProvider) {
        this.domainHelperProvider = domainHelperProvider;
    }

    public HostUrlMetricsProvider get() {
        return HostUrlMetricsProvider_Factory.newInstance((DomainHelper)this.domainHelperProvider.get());
    }

    public static HostUrlMetricsProvider_Factory create(Provider<DomainHelper> domainHelperProvider) {
        return new HostUrlMetricsProvider_Factory(domainHelperProvider);
    }

    public static HostUrlMetricsProvider newInstance(DomainHelper domainHelper) {
        return new HostUrlMetricsProvider(domainHelper);
    }
}

