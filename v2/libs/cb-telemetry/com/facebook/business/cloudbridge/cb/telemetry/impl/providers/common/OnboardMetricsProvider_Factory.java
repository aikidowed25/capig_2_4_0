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

import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.common.OnboardMetricsProvider;
import com.facebook.business.cloudbridge.storage.config.TenantAwareConfigAccessor;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class OnboardMetricsProvider_Factory
implements Factory<OnboardMetricsProvider> {
    private final Provider<TenantAwareConfigAccessor> tenantAwareConfigAccessorProvider;

    public OnboardMetricsProvider_Factory(Provider<TenantAwareConfigAccessor> tenantAwareConfigAccessorProvider) {
        this.tenantAwareConfigAccessorProvider = tenantAwareConfigAccessorProvider;
    }

    public OnboardMetricsProvider get() {
        return OnboardMetricsProvider_Factory.newInstance((TenantAwareConfigAccessor)this.tenantAwareConfigAccessorProvider.get());
    }

    public static OnboardMetricsProvider_Factory create(Provider<TenantAwareConfigAccessor> tenantAwareConfigAccessorProvider) {
        return new OnboardMetricsProvider_Factory(tenantAwareConfigAccessorProvider);
    }

    public static OnboardMetricsProvider newInstance(TenantAwareConfigAccessor tenantAwareConfigAccessor) {
        return new OnboardMetricsProvider(tenantAwareConfigAccessor);
    }
}

