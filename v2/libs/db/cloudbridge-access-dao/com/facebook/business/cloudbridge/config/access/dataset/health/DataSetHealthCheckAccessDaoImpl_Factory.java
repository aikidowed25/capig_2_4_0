/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.config.access.DataSetAccessPatterns
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.config.access.dataset.health;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.config.access.DataSetAccessPatterns;
import com.facebook.business.cloudbridge.config.access.dataset.health.DataSetHealthCheckAccessDaoImpl;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class DataSetHealthCheckAccessDaoImpl_Factory
implements Factory<DataSetHealthCheckAccessDaoImpl> {
    private final Provider<DataSetAccessPatterns> dataSetAccessPatternsProvider;
    private final Provider<CloudbridgeMetrics> metricsProvider;
    private final Provider<CloudBridgeScopes> scopesProvider;

    public DataSetHealthCheckAccessDaoImpl_Factory(Provider<DataSetAccessPatterns> dataSetAccessPatternsProvider, Provider<CloudbridgeMetrics> metricsProvider, Provider<CloudBridgeScopes> scopesProvider) {
        this.dataSetAccessPatternsProvider = dataSetAccessPatternsProvider;
        this.metricsProvider = metricsProvider;
        this.scopesProvider = scopesProvider;
    }

    public DataSetHealthCheckAccessDaoImpl get() {
        return DataSetHealthCheckAccessDaoImpl_Factory.newInstance((DataSetAccessPatterns)this.dataSetAccessPatternsProvider.get(), (CloudbridgeMetrics)this.metricsProvider.get(), (CloudBridgeScopes)this.scopesProvider.get());
    }

    public static DataSetHealthCheckAccessDaoImpl_Factory create(Provider<DataSetAccessPatterns> dataSetAccessPatternsProvider, Provider<CloudbridgeMetrics> metricsProvider, Provider<CloudBridgeScopes> scopesProvider) {
        return new DataSetHealthCheckAccessDaoImpl_Factory(dataSetAccessPatternsProvider, metricsProvider, scopesProvider);
    }

    public static DataSetHealthCheckAccessDaoImpl newInstance(DataSetAccessPatterns dataSetAccessPatterns, CloudbridgeMetrics metrics, CloudBridgeScopes scopes) {
        return new DataSetHealthCheckAccessDaoImpl(dataSetAccessPatterns, metrics, scopes);
    }
}

