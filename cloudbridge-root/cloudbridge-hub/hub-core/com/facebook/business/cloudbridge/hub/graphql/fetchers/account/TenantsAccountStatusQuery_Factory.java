/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.dao.dataset.DataSetHealthCheckDbDao
 *  com.facebook.business.cloudbridge.dao.partner.PartnerUsageDbDao
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDaoCacheWrapper
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.account;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.dao.dataset.DataSetHealthCheckDbDao;
import com.facebook.business.cloudbridge.dao.partner.PartnerUsageDbDao;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.account.TenantsAccountStatusQuery;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class TenantsAccountStatusQuery_Factory
implements Factory<TenantsAccountStatusQuery> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<PartnerUsageDbDao> partnerUsageDbDaoProvider;
    private final Provider<DataSetHealthCheckDbDao> dataSetHealthCheckDbDaoProvider;
    private final Provider<TenantDbDaoCacheWrapper> tenantDbDaoCacheProvider;

    public TenantsAccountStatusQuery_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<PartnerUsageDbDao> partnerUsageDbDaoProvider, Provider<DataSetHealthCheckDbDao> dataSetHealthCheckDbDaoProvider, Provider<TenantDbDaoCacheWrapper> tenantDbDaoCacheProvider) {
        this.scopesProvider = scopesProvider;
        this.partnerUsageDbDaoProvider = partnerUsageDbDaoProvider;
        this.dataSetHealthCheckDbDaoProvider = dataSetHealthCheckDbDaoProvider;
        this.tenantDbDaoCacheProvider = tenantDbDaoCacheProvider;
    }

    public TenantsAccountStatusQuery get() {
        return TenantsAccountStatusQuery_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (PartnerUsageDbDao)this.partnerUsageDbDaoProvider.get(), (DataSetHealthCheckDbDao)this.dataSetHealthCheckDbDaoProvider.get(), (TenantDbDaoCacheWrapper)this.tenantDbDaoCacheProvider.get());
    }

    public static TenantsAccountStatusQuery_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<PartnerUsageDbDao> partnerUsageDbDaoProvider, Provider<DataSetHealthCheckDbDao> dataSetHealthCheckDbDaoProvider, Provider<TenantDbDaoCacheWrapper> tenantDbDaoCacheProvider) {
        return new TenantsAccountStatusQuery_Factory(scopesProvider, partnerUsageDbDaoProvider, dataSetHealthCheckDbDaoProvider, tenantDbDaoCacheProvider);
    }

    public static TenantsAccountStatusQuery newInstance(CloudBridgeScopes scopes, PartnerUsageDbDao partnerUsageDbDao, DataSetHealthCheckDbDao dataSetHealthCheckDbDao, TenantDbDaoCacheWrapper tenantDbDaoCache) {
        return new TenantsAccountStatusQuery(scopes, partnerUsageDbDao, dataSetHealthCheckDbDao, tenantDbDaoCache);
    }
}

