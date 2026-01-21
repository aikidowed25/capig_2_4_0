/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.metrics.impl.CachingCloudbridgeMetricsMeters
 *  com.facebook.business.cloudbridge.metrics.impl.CloudbridgeMetricsEnabledChecker
 *  com.facebook.business.cloudbridge.metrics.impl.CloudbridgeMetricsImpl
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.metrics.impl;

import com.facebook.business.cloudbridge.metrics.impl.CachingCloudbridgeMetricsMeters;
import com.facebook.business.cloudbridge.metrics.impl.CloudbridgeMetricsEnabledChecker;
import com.facebook.business.cloudbridge.metrics.impl.CloudbridgeMetricsImpl;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class CloudbridgeMetricsImpl_Factory
implements Factory<CloudbridgeMetricsImpl> {
    private final Provider<CachingCloudbridgeMetricsMeters> cacheProvider;
    private final Provider<CloudbridgeMetricsEnabledChecker> checkerProvider;

    public CloudbridgeMetricsImpl_Factory(Provider<CachingCloudbridgeMetricsMeters> cacheProvider, Provider<CloudbridgeMetricsEnabledChecker> checkerProvider) {
        this.cacheProvider = cacheProvider;
        this.checkerProvider = checkerProvider;
    }

    public CloudbridgeMetricsImpl get() {
        return CloudbridgeMetricsImpl_Factory.newInstance((CachingCloudbridgeMetricsMeters)this.cacheProvider.get(), (CloudbridgeMetricsEnabledChecker)this.checkerProvider.get());
    }

    public static CloudbridgeMetricsImpl_Factory create(Provider<CachingCloudbridgeMetricsMeters> cacheProvider, Provider<CloudbridgeMetricsEnabledChecker> checkerProvider) {
        return new CloudbridgeMetricsImpl_Factory(cacheProvider, checkerProvider);
    }

    public static CloudbridgeMetricsImpl newInstance(CachingCloudbridgeMetricsMeters cache, CloudbridgeMetricsEnabledChecker checker) {
        return new CloudbridgeMetricsImpl(cache, checker);
    }
}

