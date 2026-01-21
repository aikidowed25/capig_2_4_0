/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.config.access.core.CoreAccessPatterns
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.config.access.tenant;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.config.access.core.CoreAccessPatterns;
import com.facebook.business.cloudbridge.config.access.tenant.TenantAccessDaoImpl;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class TenantAccessDaoImpl_Factory
implements Factory<TenantAccessDaoImpl> {
    private final Provider<CoreAccessPatterns> coreAccessPatternsProvider;
    private final Provider<CloudbridgeMetrics> metricsProvider;
    private final Provider<CloudBridgeScopes> scopesProvider;

    public TenantAccessDaoImpl_Factory(Provider<CoreAccessPatterns> coreAccessPatternsProvider, Provider<CloudbridgeMetrics> metricsProvider, Provider<CloudBridgeScopes> scopesProvider) {
        this.coreAccessPatternsProvider = coreAccessPatternsProvider;
        this.metricsProvider = metricsProvider;
        this.scopesProvider = scopesProvider;
    }

    public TenantAccessDaoImpl get() {
        return TenantAccessDaoImpl_Factory.newInstance((CoreAccessPatterns)this.coreAccessPatternsProvider.get(), (CloudbridgeMetrics)this.metricsProvider.get(), (CloudBridgeScopes)this.scopesProvider.get());
    }

    public static TenantAccessDaoImpl_Factory create(Provider<CoreAccessPatterns> coreAccessPatternsProvider, Provider<CloudbridgeMetrics> metricsProvider, Provider<CloudBridgeScopes> scopesProvider) {
        return new TenantAccessDaoImpl_Factory(coreAccessPatternsProvider, metricsProvider, scopesProvider);
    }

    public static TenantAccessDaoImpl newInstance(CoreAccessPatterns coreAccessPatterns, CloudbridgeMetrics metrics, CloudBridgeScopes scopes) {
        return new TenantAccessDaoImpl(coreAccessPatterns, metrics, scopes);
    }
}

