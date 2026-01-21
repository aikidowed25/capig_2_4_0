/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.commons.web.DNSValidator
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.domainmanagement.DomainHelper
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.commons.web.DNSValidator;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.domainmanagement.DomainHelper;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.IngressDomainQuery;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class IngressDomainQuery_Factory
implements Factory<IngressDomainQuery> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<DNSValidator> dnsValidatorProvider;
    private final Provider<TenantDbDao> tenantDbDaoProvider;
    private final Provider<DomainHelper> domainHelperProvider;

    public IngressDomainQuery_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<DNSValidator> dnsValidatorProvider, Provider<TenantDbDao> tenantDbDaoProvider, Provider<DomainHelper> domainHelperProvider) {
        this.scopesProvider = scopesProvider;
        this.dnsValidatorProvider = dnsValidatorProvider;
        this.tenantDbDaoProvider = tenantDbDaoProvider;
        this.domainHelperProvider = domainHelperProvider;
    }

    public IngressDomainQuery get() {
        return IngressDomainQuery_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (DNSValidator)this.dnsValidatorProvider.get(), (TenantDbDao)this.tenantDbDaoProvider.get(), (DomainHelper)this.domainHelperProvider.get());
    }

    public static IngressDomainQuery_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<DNSValidator> dnsValidatorProvider, Provider<TenantDbDao> tenantDbDaoProvider, Provider<DomainHelper> domainHelperProvider) {
        return new IngressDomainQuery_Factory(scopesProvider, dnsValidatorProvider, tenantDbDaoProvider, domainHelperProvider);
    }

    public static IngressDomainQuery newInstance(CloudBridgeScopes scopes, DNSValidator dnsValidator, TenantDbDao tenantDbDao, DomainHelper domainHelper) {
        return new IngressDomainQuery(scopes, dnsValidator, tenantDbDao, domainHelper);
    }
}

