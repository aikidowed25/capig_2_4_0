/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.TenantAwareConfigAccessor
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl.providers.common;

import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.common.DomainMetricsProvider;
import com.facebook.business.cloudbridge.storage.config.TenantAwareConfigAccessor;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class DomainMetricsProvider_Factory
implements Factory<DomainMetricsProvider> {
    private final Provider<TenantAwareConfigAccessor> tenantAwareConfigAccessorProvider;

    public DomainMetricsProvider_Factory(Provider<TenantAwareConfigAccessor> tenantAwareConfigAccessorProvider) {
        this.tenantAwareConfigAccessorProvider = tenantAwareConfigAccessorProvider;
    }

    public DomainMetricsProvider get() {
        return DomainMetricsProvider_Factory.newInstance((TenantAwareConfigAccessor)this.tenantAwareConfigAccessorProvider.get());
    }

    public static DomainMetricsProvider_Factory create(Provider<TenantAwareConfigAccessor> tenantAwareConfigAccessorProvider) {
        return new DomainMetricsProvider_Factory(tenantAwareConfigAccessorProvider);
    }

    public static DomainMetricsProvider newInstance(TenantAwareConfigAccessor tenantAwareConfigAccessor) {
        return new DomainMetricsProvider(tenantAwareConfigAccessor);
    }
}

