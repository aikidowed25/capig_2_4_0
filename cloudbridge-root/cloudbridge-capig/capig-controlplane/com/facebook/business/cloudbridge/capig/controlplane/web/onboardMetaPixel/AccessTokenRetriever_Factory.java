/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDao
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.web.onboardMetaPixel;

import com.facebook.business.cloudbridge.capig.controlplane.web.onboardMetaPixel.AccessTokenRetriever;
import com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDao;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AccessTokenRetriever_Factory
implements Factory<AccessTokenRetriever> {
    private final Provider<TenantDbDao> tenantDbDaoProvider;
    private final Provider<DataDestinationDbDao> dataDestinationDbDaoProvider;

    public AccessTokenRetriever_Factory(Provider<TenantDbDao> tenantDbDaoProvider, Provider<DataDestinationDbDao> dataDestinationDbDaoProvider) {
        this.tenantDbDaoProvider = tenantDbDaoProvider;
        this.dataDestinationDbDaoProvider = dataDestinationDbDaoProvider;
    }

    public AccessTokenRetriever get() {
        return AccessTokenRetriever_Factory.newInstance((TenantDbDao)this.tenantDbDaoProvider.get(), (DataDestinationDbDao)this.dataDestinationDbDaoProvider.get());
    }

    public static AccessTokenRetriever_Factory create(Provider<TenantDbDao> tenantDbDaoProvider, Provider<DataDestinationDbDao> dataDestinationDbDaoProvider) {
        return new AccessTokenRetriever_Factory(tenantDbDaoProvider, dataDestinationDbDaoProvider);
    }

    public static AccessTokenRetriever newInstance(TenantDbDao tenantDbDao, DataDestinationDbDao dataDestinationDbDao) {
        return new AccessTokenRetriever(tenantDbDao, dataDestinationDbDao);
    }
}

