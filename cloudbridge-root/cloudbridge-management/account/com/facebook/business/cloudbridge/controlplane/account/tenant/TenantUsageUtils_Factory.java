/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.TenantAwareConfigDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.controlplane.account.tenant;

import com.facebook.business.cloudbridge.controlplane.account.tenant.TenantManager;
import com.facebook.business.cloudbridge.controlplane.account.tenant.TenantUsageUtils;
import com.facebook.business.cloudbridge.storage.config.TenantAwareConfigDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class TenantUsageUtils_Factory
implements Factory<TenantUsageUtils> {
    private final Provider<TenantAwareConfigDao> configDaoProvider;
    private final Provider<TenantManager> tenantManagerProvider;

    public TenantUsageUtils_Factory(Provider<TenantAwareConfigDao> configDaoProvider, Provider<TenantManager> tenantManagerProvider) {
        this.configDaoProvider = configDaoProvider;
        this.tenantManagerProvider = tenantManagerProvider;
    }

    public TenantUsageUtils get() {
        return TenantUsageUtils_Factory.newInstance((TenantAwareConfigDao)this.configDaoProvider.get(), (TenantManager)this.tenantManagerProvider.get());
    }

    public static TenantUsageUtils_Factory create(Provider<TenantAwareConfigDao> configDaoProvider, Provider<TenantManager> tenantManagerProvider) {
        return new TenantUsageUtils_Factory(configDaoProvider, tenantManagerProvider);
    }

    public static TenantUsageUtils newInstance(TenantAwareConfigDao configDao, TenantManager tenantManager) {
        return new TenantUsageUtils(configDao, tenantManager);
    }
}

