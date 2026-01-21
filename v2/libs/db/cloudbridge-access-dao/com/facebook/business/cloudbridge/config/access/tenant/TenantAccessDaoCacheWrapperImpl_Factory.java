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
package com.facebook.business.cloudbridge.config.access.tenant;

import com.facebook.business.cloudbridge.config.access.tenant.TenantAccessDaoCacheWrapperImpl;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class TenantAccessDaoCacheWrapperImpl_Factory
implements Factory<TenantAccessDaoCacheWrapperImpl> {
    private final Provider<TenantDbDao> tenantDbDaoProvider;

    public TenantAccessDaoCacheWrapperImpl_Factory(Provider<TenantDbDao> tenantDbDaoProvider) {
        this.tenantDbDaoProvider = tenantDbDaoProvider;
    }

    public TenantAccessDaoCacheWrapperImpl get() {
        return TenantAccessDaoCacheWrapperImpl_Factory.newInstance((TenantDbDao)this.tenantDbDaoProvider.get());
    }

    public static TenantAccessDaoCacheWrapperImpl_Factory create(Provider<TenantDbDao> tenantDbDaoProvider) {
        return new TenantAccessDaoCacheWrapperImpl_Factory(tenantDbDaoProvider);
    }

    public static TenantAccessDaoCacheWrapperImpl newInstance(TenantDbDao tenantDbDao) {
        return new TenantAccessDaoCacheWrapperImpl(tenantDbDao);
    }
}

