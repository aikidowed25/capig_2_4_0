/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.infra.core.ingress.IngressDomainService
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.domainmanagement.lcs;

import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.domainmanagement.lcs.LCSDomainServiceImpl;
import com.facebook.business.cloudbridge.infra.core.ingress.IngressDomainService;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class LCSDomainServiceImpl_Factory
implements Factory<LCSDomainServiceImpl> {
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<IngressDomainService> ingressDomainServiceProvider;
    private final Provider<TenantDbDao> tenantDBDaoProvider;

    public LCSDomainServiceImpl_Factory(Provider<ConfigDao> configDaoProvider, Provider<IngressDomainService> ingressDomainServiceProvider, Provider<TenantDbDao> tenantDBDaoProvider) {
        this.configDaoProvider = configDaoProvider;
        this.ingressDomainServiceProvider = ingressDomainServiceProvider;
        this.tenantDBDaoProvider = tenantDBDaoProvider;
    }

    public LCSDomainServiceImpl get() {
        return LCSDomainServiceImpl_Factory.newInstance((ConfigDao)this.configDaoProvider.get(), (IngressDomainService)this.ingressDomainServiceProvider.get(), (TenantDbDao)this.tenantDBDaoProvider.get());
    }

    public static LCSDomainServiceImpl_Factory create(Provider<ConfigDao> configDaoProvider, Provider<IngressDomainService> ingressDomainServiceProvider, Provider<TenantDbDao> tenantDBDaoProvider) {
        return new LCSDomainServiceImpl_Factory(configDaoProvider, ingressDomainServiceProvider, tenantDBDaoProvider);
    }

    public static LCSDomainServiceImpl newInstance(ConfigDao configDao, IngressDomainService ingressDomainService, TenantDbDao tenantDBDao) {
        return new LCSDomainServiceImpl(configDao, ingressDomainService, tenantDBDao);
    }
}

