/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.dao.tenant;

import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDaoCacheWrapperImpl;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class TenantDbDaoCacheWrapperImpl_Factory
implements Factory<TenantDbDaoCacheWrapperImpl> {
    private final Provider<TenantDbDao> tenantDbDaoProvider;

    public TenantDbDaoCacheWrapperImpl_Factory(Provider<TenantDbDao> tenantDbDaoProvider) {
        this.tenantDbDaoProvider = tenantDbDaoProvider;
    }

    public TenantDbDaoCacheWrapperImpl get() {
        return TenantDbDaoCacheWrapperImpl_Factory.newInstance((TenantDbDao)this.tenantDbDaoProvider.get());
    }

    public static TenantDbDaoCacheWrapperImpl_Factory create(Provider<TenantDbDao> tenantDbDaoProvider) {
        return new TenantDbDaoCacheWrapperImpl_Factory(tenantDbDaoProvider);
    }

    public static TenantDbDaoCacheWrapperImpl newInstance(TenantDbDao tenantDbDao) {
        return new TenantDbDaoCacheWrapperImpl(tenantDbDao);
    }
}

