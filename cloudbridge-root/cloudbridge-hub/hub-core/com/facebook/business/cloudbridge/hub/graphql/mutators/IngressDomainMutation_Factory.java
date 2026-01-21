/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.cloudflare.cloudflareclient.CloudflareClient
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.commons.web.DNSValidator
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.domainmanagement.DomainHelper
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ingress.IngressDomainService
 *  com.facebook.business.cloudbridge.openbridge.OpenBridgeClientDomainService
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.fasterxml.jackson.databind.ObjectMapper
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.graphql.mutators;

import com.facebook.business.cloudbridge.cloudflare.cloudflareclient.CloudflareClient;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.commons.web.DNSValidator;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.domainmanagement.DomainHelper;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.CloudflareSnippetCreator;
import com.facebook.business.cloudbridge.hub.graphql.mutators.IngressDomainMutation;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.ingress.IngressDomainService;
import com.facebook.business.cloudbridge.openbridge.OpenBridgeClientDomainService;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.fasterxml.jackson.databind.ObjectMapper;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class IngressDomainMutation_Factory
implements Factory<IngressDomainMutation> {
    private final Provider<DNSValidator> dnsValidatorProvider;
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<TenantDbDao> tenantDbDaoProvider;
    private final Provider<IngressDomainService> ingressDomainServiceProvider;
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<OpenBridgeClientDomainService> openBridgeClientDomainServiceProvider;
    private final Provider<CloudflareClient> cloudflareClientProvider;
    private final Provider<ObjectMapper> objectMapperProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<DomainHelper> domainHelperProvider;
    private final Provider<CloudflareSnippetCreator> cloudflareSnippetCreatorProvider;

    public IngressDomainMutation_Factory(Provider<DNSValidator> dnsValidatorProvider, Provider<CloudBridgeScopes> scopesProvider, Provider<TenantDbDao> tenantDbDaoProvider, Provider<IngressDomainService> ingressDomainServiceProvider, Provider<ConfigDao> configDaoProvider, Provider<OpenBridgeClientDomainService> openBridgeClientDomainServiceProvider, Provider<CloudflareClient> cloudflareClientProvider, Provider<ObjectMapper> objectMapperProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<DomainHelper> domainHelperProvider, Provider<CloudflareSnippetCreator> cloudflareSnippetCreatorProvider) {
        this.dnsValidatorProvider = dnsValidatorProvider;
        this.scopesProvider = scopesProvider;
        this.tenantDbDaoProvider = tenantDbDaoProvider;
        this.ingressDomainServiceProvider = ingressDomainServiceProvider;
        this.configDaoProvider = configDaoProvider;
        this.openBridgeClientDomainServiceProvider = openBridgeClientDomainServiceProvider;
        this.cloudflareClientProvider = cloudflareClientProvider;
        this.objectMapperProvider = objectMapperProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.domainHelperProvider = domainHelperProvider;
        this.cloudflareSnippetCreatorProvider = cloudflareSnippetCreatorProvider;
    }

    public IngressDomainMutation get() {
        return IngressDomainMutation_Factory.newInstance((DNSValidator)this.dnsValidatorProvider.get(), (CloudBridgeScopes)this.scopesProvider.get(), (TenantDbDao)this.tenantDbDaoProvider.get(), (IngressDomainService)this.ingressDomainServiceProvider.get(), (ConfigDao)this.configDaoProvider.get(), (OpenBridgeClientDomainService)this.openBridgeClientDomainServiceProvider.get(), (CloudflareClient)this.cloudflareClientProvider.get(), (ObjectMapper)this.objectMapperProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get(), (DomainHelper)this.domainHelperProvider.get(), (CloudflareSnippetCreator)this.cloudflareSnippetCreatorProvider.get());
    }

    public static IngressDomainMutation_Factory create(Provider<DNSValidator> dnsValidatorProvider, Provider<CloudBridgeScopes> scopesProvider, Provider<TenantDbDao> tenantDbDaoProvider, Provider<IngressDomainService> ingressDomainServiceProvider, Provider<ConfigDao> configDaoProvider, Provider<OpenBridgeClientDomainService> openBridgeClientDomainServiceProvider, Provider<CloudflareClient> cloudflareClientProvider, Provider<ObjectMapper> objectMapperProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<DomainHelper> domainHelperProvider, Provider<CloudflareSnippetCreator> cloudflareSnippetCreatorProvider) {
        return new IngressDomainMutation_Factory(dnsValidatorProvider, scopesProvider, tenantDbDaoProvider, ingressDomainServiceProvider, configDaoProvider, openBridgeClientDomainServiceProvider, cloudflareClientProvider, objectMapperProvider, clusterMetadataProvider, domainHelperProvider, cloudflareSnippetCreatorProvider);
    }

    public static IngressDomainMutation newInstance(DNSValidator dnsValidator, CloudBridgeScopes scopes, TenantDbDao tenantDbDao, IngressDomainService ingressDomainService, ConfigDao configDao, OpenBridgeClientDomainService openBridgeClientDomainService, CloudflareClient cloudflareClient, ObjectMapper objectMapper, ClusterMetadata clusterMetadata, DomainHelper domainHelper, CloudflareSnippetCreator cloudflareSnippetCreator) {
        return new IngressDomainMutation(dnsValidator, scopes, tenantDbDao, ingressDomainService, configDao, openBridgeClientDomainService, cloudflareClient, objectMapper, clusterMetadata, domainHelper, cloudflareSnippetCreator);
    }
}

