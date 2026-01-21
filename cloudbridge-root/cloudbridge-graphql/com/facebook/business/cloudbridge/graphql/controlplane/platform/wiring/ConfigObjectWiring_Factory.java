/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.config.ConfigCacheQuery
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.config.PartnerConfigObjectQuery
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.config.TenantCacheQuery
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.config.TenantConfigObjectQuery
 *  com.facebook.business.cloudbridge.hub.graphql.mutators.config.PartnerConfigObjectMutations
 *  com.facebook.business.cloudbridge.hub.graphql.mutators.config.TenantConfigObjectMutations
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.graphql.controlplane.platform.wiring;

import com.facebook.business.cloudbridge.graphql.controlplane.platform.wiring.ConfigObjectWiring;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.config.ConfigCacheQuery;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.config.PartnerConfigObjectQuery;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.config.TenantCacheQuery;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.config.TenantConfigObjectQuery;
import com.facebook.business.cloudbridge.hub.graphql.mutators.config.PartnerConfigObjectMutations;
import com.facebook.business.cloudbridge.hub.graphql.mutators.config.TenantConfigObjectMutations;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class ConfigObjectWiring_Factory
implements Factory<ConfigObjectWiring> {
    private final Provider<PartnerConfigObjectQuery> partnerConfigObjectQueryProvider;
    private final Provider<ConfigCacheQuery> configCacheQueryProvider;
    private final Provider<TenantConfigObjectQuery> tenantConfigObjectQueryProvider;
    private final Provider<PartnerConfigObjectMutations> partnerConfigObjectMutationsProvider;
    private final Provider<TenantConfigObjectMutations> tenantConfigObjectMutationsProvider;
    private final Provider<TenantCacheQuery> tenantCacheQueryProvider;

    public ConfigObjectWiring_Factory(Provider<PartnerConfigObjectQuery> partnerConfigObjectQueryProvider, Provider<ConfigCacheQuery> configCacheQueryProvider, Provider<TenantConfigObjectQuery> tenantConfigObjectQueryProvider, Provider<PartnerConfigObjectMutations> partnerConfigObjectMutationsProvider, Provider<TenantConfigObjectMutations> tenantConfigObjectMutationsProvider, Provider<TenantCacheQuery> tenantCacheQueryProvider) {
        this.partnerConfigObjectQueryProvider = partnerConfigObjectQueryProvider;
        this.configCacheQueryProvider = configCacheQueryProvider;
        this.tenantConfigObjectQueryProvider = tenantConfigObjectQueryProvider;
        this.partnerConfigObjectMutationsProvider = partnerConfigObjectMutationsProvider;
        this.tenantConfigObjectMutationsProvider = tenantConfigObjectMutationsProvider;
        this.tenantCacheQueryProvider = tenantCacheQueryProvider;
    }

    public ConfigObjectWiring get() {
        return ConfigObjectWiring_Factory.newInstance((PartnerConfigObjectQuery)this.partnerConfigObjectQueryProvider.get(), (ConfigCacheQuery)this.configCacheQueryProvider.get(), (TenantConfigObjectQuery)this.tenantConfigObjectQueryProvider.get(), (PartnerConfigObjectMutations)this.partnerConfigObjectMutationsProvider.get(), (TenantConfigObjectMutations)this.tenantConfigObjectMutationsProvider.get(), (TenantCacheQuery)this.tenantCacheQueryProvider.get());
    }

    public static ConfigObjectWiring_Factory create(Provider<PartnerConfigObjectQuery> partnerConfigObjectQueryProvider, Provider<ConfigCacheQuery> configCacheQueryProvider, Provider<TenantConfigObjectQuery> tenantConfigObjectQueryProvider, Provider<PartnerConfigObjectMutations> partnerConfigObjectMutationsProvider, Provider<TenantConfigObjectMutations> tenantConfigObjectMutationsProvider, Provider<TenantCacheQuery> tenantCacheQueryProvider) {
        return new ConfigObjectWiring_Factory(partnerConfigObjectQueryProvider, configCacheQueryProvider, tenantConfigObjectQueryProvider, partnerConfigObjectMutationsProvider, tenantConfigObjectMutationsProvider, tenantCacheQueryProvider);
    }

    public static ConfigObjectWiring newInstance(PartnerConfigObjectQuery partnerConfigObjectQuery, ConfigCacheQuery configCacheQuery, TenantConfigObjectQuery tenantConfigObjectQuery, PartnerConfigObjectMutations partnerConfigObjectMutations, TenantConfigObjectMutations tenantConfigObjectMutations, TenantCacheQuery tenantCacheQuery) {
        return new ConfigObjectWiring(partnerConfigObjectQuery, configCacheQuery, tenantConfigObjectQuery, partnerConfigObjectMutations, tenantConfigObjectMutations, tenantCacheQuery);
    }
}

