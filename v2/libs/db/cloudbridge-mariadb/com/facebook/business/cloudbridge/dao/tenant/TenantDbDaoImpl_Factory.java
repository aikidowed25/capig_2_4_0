/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 *  org.hibernate.SessionFactory
 */
package com.facebook.business.cloudbridge.dao.tenant;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDaoImpl;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import org.hibernate.SessionFactory;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class TenantDbDaoImpl_Factory
implements Factory<TenantDbDaoImpl> {
    private final Provider<SessionFactory> sessionFactoryProvider;
    private final Provider<CloudbridgeMetrics> metricsProvider;
    private final Provider<CloudBridgeScopes> scopesProvider;

    public TenantDbDaoImpl_Factory(Provider<SessionFactory> sessionFactoryProvider, Provider<CloudbridgeMetrics> metricsProvider, Provider<CloudBridgeScopes> scopesProvider) {
        this.sessionFactoryProvider = sessionFactoryProvider;
        this.metricsProvider = metricsProvider;
        this.scopesProvider = scopesProvider;
    }

    public TenantDbDaoImpl get() {
        return TenantDbDaoImpl_Factory.newInstance((SessionFactory)this.sessionFactoryProvider.get(), (CloudbridgeMetrics)this.metricsProvider.get(), (CloudBridgeScopes)this.scopesProvider.get());
    }

    public static TenantDbDaoImpl_Factory create(Provider<SessionFactory> sessionFactoryProvider, Provider<CloudbridgeMetrics> metricsProvider, Provider<CloudBridgeScopes> scopesProvider) {
        return new TenantDbDaoImpl_Factory(sessionFactoryProvider, metricsProvider, scopesProvider);
    }

    public static TenantDbDaoImpl newInstance(SessionFactory sessionFactory, CloudbridgeMetrics metrics, CloudBridgeScopes scopes) {
        return new TenantDbDaoImpl(sessionFactory, metrics, scopes);
    }
}

