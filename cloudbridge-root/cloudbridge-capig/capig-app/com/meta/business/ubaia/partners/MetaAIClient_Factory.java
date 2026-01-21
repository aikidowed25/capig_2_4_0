/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.meta.business.ubaia.partners.GenericPartnerClient
 *  com.meta.business.ubaia.partners.MetaAIClient
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.meta.business.ubaia.partners;

import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.meta.business.ubaia.partners.GenericPartnerClient;
import com.meta.business.ubaia.partners.MetaAIClient;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class MetaAIClient_Factory
implements Factory<MetaAIClient> {
    private final Provider<GenericPartnerClient> partnerClientProvider;
    private final Provider<ConfigDao> configAccessorProvider;

    public MetaAIClient_Factory(Provider<GenericPartnerClient> partnerClientProvider, Provider<ConfigDao> configAccessorProvider) {
        this.partnerClientProvider = partnerClientProvider;
        this.configAccessorProvider = configAccessorProvider;
    }

    public MetaAIClient get() {
        return MetaAIClient_Factory.newInstance((GenericPartnerClient)this.partnerClientProvider.get(), (ConfigDao)this.configAccessorProvider.get());
    }

    public static MetaAIClient_Factory create(Provider<GenericPartnerClient> partnerClientProvider, Provider<ConfigDao> configAccessorProvider) {
        return new MetaAIClient_Factory(partnerClientProvider, configAccessorProvider);
    }

    public static MetaAIClient newInstance(GenericPartnerClient partnerClient, ConfigDao configAccessor) {
        return new MetaAIClient(partnerClient, configAccessor);
    }
}

