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

import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.common.CloudflareMetricsProvider;
import com.facebook.business.cloudbridge.storage.config.TenantAwareConfigAccessor;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class CloudflareMetricsProvider_Factory
implements Factory<CloudflareMetricsProvider> {
    private final Provider<TenantAwareConfigAccessor> tenantAwareConfigAccessorProvider;

    public CloudflareMetricsProvider_Factory(Provider<TenantAwareConfigAccessor> tenantAwareConfigAccessorProvider) {
        this.tenantAwareConfigAccessorProvider = tenantAwareConfigAccessorProvider;
    }

    public CloudflareMetricsProvider get() {
        return CloudflareMetricsProvider_Factory.newInstance((TenantAwareConfigAccessor)this.tenantAwareConfigAccessorProvider.get());
    }

    public static CloudflareMetricsProvider_Factory create(Provider<TenantAwareConfigAccessor> tenantAwareConfigAccessorProvider) {
        return new CloudflareMetricsProvider_Factory(tenantAwareConfigAccessorProvider);
    }

    public static CloudflareMetricsProvider newInstance(TenantAwareConfigAccessor tenantAwareConfigAccessor) {
        return new CloudflareMetricsProvider(tenantAwareConfigAccessor);
    }
}

