/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.DnsCNameResolver
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.DomainConfigQuery
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.PartnerDomainNameQuery
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.PartnerIntegrationsQuery
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.graphql.controlplane.product;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.DnsCNameResolver;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.DomainConfigQuery;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.PartnerDomainNameQuery;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.PartnerIntegrationsQuery;
import com.facebook.business.cloudbridge.graphql.controlplane.product.CapigQueries;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class CapigQueries_Factory
implements Factory<CapigQueries> {
    private final Provider<DnsCNameResolver> dnsCNameResolverProvider;
    private final Provider<PartnerIntegrationsQuery> partnerIntegrationsQueryProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<PartnerDomainNameQuery> partnerDomainNameQueryProvider;
    private final Provider<DomainConfigQuery> domainConfigQueryProvider;

    public CapigQueries_Factory(Provider<DnsCNameResolver> dnsCNameResolverProvider, Provider<PartnerIntegrationsQuery> partnerIntegrationsQueryProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<PartnerDomainNameQuery> partnerDomainNameQueryProvider, Provider<DomainConfigQuery> domainConfigQueryProvider) {
        this.dnsCNameResolverProvider = dnsCNameResolverProvider;
        this.partnerIntegrationsQueryProvider = partnerIntegrationsQueryProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.partnerDomainNameQueryProvider = partnerDomainNameQueryProvider;
        this.domainConfigQueryProvider = domainConfigQueryProvider;
    }

    public CapigQueries get() {
        return CapigQueries_Factory.newInstance((DnsCNameResolver)this.dnsCNameResolverProvider.get(), (PartnerIntegrationsQuery)this.partnerIntegrationsQueryProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get(), (PartnerDomainNameQuery)this.partnerDomainNameQueryProvider.get(), (DomainConfigQuery)this.domainConfigQueryProvider.get());
    }

    public static CapigQueries_Factory create(Provider<DnsCNameResolver> dnsCNameResolverProvider, Provider<PartnerIntegrationsQuery> partnerIntegrationsQueryProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<PartnerDomainNameQuery> partnerDomainNameQueryProvider, Provider<DomainConfigQuery> domainConfigQueryProvider) {
        return new CapigQueries_Factory(dnsCNameResolverProvider, partnerIntegrationsQueryProvider, clusterMetadataProvider, partnerDomainNameQueryProvider, domainConfigQueryProvider);
    }

    public static CapigQueries newInstance(DnsCNameResolver dnsCNameResolver, PartnerIntegrationsQuery partnerIntegrationsQuery, ClusterMetadata clusterMetadata, PartnerDomainNameQuery partnerDomainNameQuery, DomainConfigQuery domainConfigQuery) {
        return new CapigQueries(dnsCNameResolver, partnerIntegrationsQuery, clusterMetadata, partnerDomainNameQuery, domainConfigQuery);
    }
}

