/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDaoCacheWrapper
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDaoCacheWrapper
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.pipeline.source.util;

import com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class DataSourceIdHelper_Factory
implements Factory<DataSourceIdHelper> {
    private final Provider<TenantDbDaoCacheWrapper> tenantDbDaoProvider;
    private final Provider<DataSourceDbDaoCacheWrapper> dataSourceDbDaoProvider;
    private final Provider<CloudbridgeMetrics> cbMetricsProvider;

    public DataSourceIdHelper_Factory(Provider<TenantDbDaoCacheWrapper> tenantDbDaoProvider, Provider<DataSourceDbDaoCacheWrapper> dataSourceDbDaoProvider, Provider<CloudbridgeMetrics> cbMetricsProvider) {
        this.tenantDbDaoProvider = tenantDbDaoProvider;
        this.dataSourceDbDaoProvider = dataSourceDbDaoProvider;
        this.cbMetricsProvider = cbMetricsProvider;
    }

    public DataSourceIdHelper get() {
        return DataSourceIdHelper_Factory.newInstance((TenantDbDaoCacheWrapper)this.tenantDbDaoProvider.get(), (DataSourceDbDaoCacheWrapper)this.dataSourceDbDaoProvider.get(), (CloudbridgeMetrics)this.cbMetricsProvider.get());
    }

    public static DataSourceIdHelper_Factory create(Provider<TenantDbDaoCacheWrapper> tenantDbDaoProvider, Provider<DataSourceDbDaoCacheWrapper> dataSourceDbDaoProvider, Provider<CloudbridgeMetrics> cbMetricsProvider) {
        return new DataSourceIdHelper_Factory(tenantDbDaoProvider, dataSourceDbDaoProvider, cbMetricsProvider);
    }

    public static DataSourceIdHelper newInstance(TenantDbDaoCacheWrapper tenantDbDao, DataSourceDbDaoCacheWrapper dataSourceDbDao, CloudbridgeMetrics cbMetrics) {
        return new DataSourceIdHelper(tenantDbDao, dataSourceDbDao, cbMetrics);
    }
}

