/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.infra.core.ingress.IngressDomainService
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.domainmanagement.eks.nlb;

import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.domainmanagement.eks.nlb.NLBDomainServiceImpl;
import com.facebook.business.cloudbridge.infra.core.ingress.IngressDomainService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class NLBDomainServiceImpl_Factory
implements Factory<NLBDomainServiceImpl> {
    private final Provider<IngressDomainService> ingressDomainServiceProvider;
    private final Provider<TenantDbDao> tenantDBDaoProvider;

    public NLBDomainServiceImpl_Factory(Provider<IngressDomainService> ingressDomainServiceProvider, Provider<TenantDbDao> tenantDBDaoProvider) {
        this.ingressDomainServiceProvider = ingressDomainServiceProvider;
        this.tenantDBDaoProvider = tenantDBDaoProvider;
    }

    public NLBDomainServiceImpl get() {
        return NLBDomainServiceImpl_Factory.newInstance((IngressDomainService)this.ingressDomainServiceProvider.get(), (TenantDbDao)this.tenantDBDaoProvider.get());
    }

    public static NLBDomainServiceImpl_Factory create(Provider<IngressDomainService> ingressDomainServiceProvider, Provider<TenantDbDao> tenantDBDaoProvider) {
        return new NLBDomainServiceImpl_Factory(ingressDomainServiceProvider, tenantDBDaoProvider);
    }

    public static NLBDomainServiceImpl newInstance(IngressDomainService ingressDomainService, TenantDbDao tenantDBDao) {
        return new NLBDomainServiceImpl(ingressDomainService, tenantDBDao);
    }
}

