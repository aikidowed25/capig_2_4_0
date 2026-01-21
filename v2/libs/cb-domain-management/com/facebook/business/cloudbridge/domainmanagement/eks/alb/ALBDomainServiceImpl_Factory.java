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
package com.facebook.business.cloudbridge.domainmanagement.eks.alb;

import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.domainmanagement.eks.alb.ALBDomainServiceImpl;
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
public final class ALBDomainServiceImpl_Factory
implements Factory<ALBDomainServiceImpl> {
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<IngressDomainService> ingressDomainServiceProvider;
    private final Provider<TenantDbDao> tenantDBDaoProvider;

    public ALBDomainServiceImpl_Factory(Provider<ConfigDao> configDaoProvider, Provider<IngressDomainService> ingressDomainServiceProvider, Provider<TenantDbDao> tenantDBDaoProvider) {
        this.configDaoProvider = configDaoProvider;
        this.ingressDomainServiceProvider = ingressDomainServiceProvider;
        this.tenantDBDaoProvider = tenantDBDaoProvider;
    }

    public ALBDomainServiceImpl get() {
        return ALBDomainServiceImpl_Factory.newInstance((ConfigDao)this.configDaoProvider.get(), (IngressDomainService)this.ingressDomainServiceProvider.get(), (TenantDbDao)this.tenantDBDaoProvider.get());
    }

    public static ALBDomainServiceImpl_Factory create(Provider<ConfigDao> configDaoProvider, Provider<IngressDomainService> ingressDomainServiceProvider, Provider<TenantDbDao> tenantDBDaoProvider) {
        return new ALBDomainServiceImpl_Factory(configDaoProvider, ingressDomainServiceProvider, tenantDBDaoProvider);
    }

    public static ALBDomainServiceImpl newInstance(ConfigDao configDao, IngressDomainService ingressDomainService, TenantDbDao tenantDBDao) {
        return new ALBDomainServiceImpl(configDao, ingressDomainService, tenantDBDao);
    }
}

