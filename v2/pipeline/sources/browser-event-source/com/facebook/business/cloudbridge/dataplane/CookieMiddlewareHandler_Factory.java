/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper
 *  com.facebook.business.cloudbridge.storage.config.TenantAwareConfigAccessor
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.dataplane;

import com.facebook.business.cloudbridge.dataplane.CookieMiddlewareHandler;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper;
import com.facebook.business.cloudbridge.storage.config.TenantAwareConfigAccessor;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class CookieMiddlewareHandler_Factory
implements Factory<CookieMiddlewareHandler> {
    private final Provider<TenantAwareConfigAccessor> configAccessorProvider;
    private final Provider<DataSourceIdHelper> dataSourceIdHelperProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<CloudbridgeMetrics> cbMetricsProvider;

    public CookieMiddlewareHandler_Factory(Provider<TenantAwareConfigAccessor> configAccessorProvider, Provider<DataSourceIdHelper> dataSourceIdHelperProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<CloudbridgeMetrics> cbMetricsProvider) {
        this.configAccessorProvider = configAccessorProvider;
        this.dataSourceIdHelperProvider = dataSourceIdHelperProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.cbMetricsProvider = cbMetricsProvider;
    }

    public CookieMiddlewareHandler get() {
        return CookieMiddlewareHandler_Factory.newInstance((TenantAwareConfigAccessor)this.configAccessorProvider.get(), (DataSourceIdHelper)this.dataSourceIdHelperProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get(), (CloudbridgeMetrics)this.cbMetricsProvider.get());
    }

    public static CookieMiddlewareHandler_Factory create(Provider<TenantAwareConfigAccessor> configAccessorProvider, Provider<DataSourceIdHelper> dataSourceIdHelperProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<CloudbridgeMetrics> cbMetricsProvider) {
        return new CookieMiddlewareHandler_Factory(configAccessorProvider, dataSourceIdHelperProvider, clusterMetadataProvider, cbMetricsProvider);
    }

    public static CookieMiddlewareHandler newInstance(TenantAwareConfigAccessor configAccessor, DataSourceIdHelper dataSourceIdHelper, ClusterMetadata clusterMetadata, CloudbridgeMetrics cbMetrics) {
        return new CookieMiddlewareHandler(configAccessor, dataSourceIdHelper, clusterMetadata, cbMetrics);
    }
}

