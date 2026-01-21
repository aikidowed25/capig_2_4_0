/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.meta.business.ubaia.partners.GenericPartnerClient
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  io.vertx.ext.web.client.WebClient
 *  javax.inject.Provider
 */
package com.meta.business.ubaia.partners;

import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.meta.business.ubaia.partners.GenericPartnerClient;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.vertx.ext.web.client.WebClient;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class GenericPartnerClient_Factory
implements Factory<GenericPartnerClient> {
    private final Provider<ConfigDao> configAccessorProvider;
    private final Provider<WebClient> webClientProvider;

    public GenericPartnerClient_Factory(Provider<ConfigDao> configAccessorProvider, Provider<WebClient> webClientProvider) {
        this.configAccessorProvider = configAccessorProvider;
        this.webClientProvider = webClientProvider;
    }

    public GenericPartnerClient get() {
        return GenericPartnerClient_Factory.newInstance((ConfigDao)this.configAccessorProvider.get(), (WebClient)this.webClientProvider.get());
    }

    public static GenericPartnerClient_Factory create(Provider<ConfigDao> configAccessorProvider, Provider<WebClient> webClientProvider) {
        return new GenericPartnerClient_Factory(configAccessorProvider, webClientProvider);
    }

    public static GenericPartnerClient newInstance(ConfigDao configAccessor, WebClient webClient) {
        return new GenericPartnerClient(configAccessor, webClient);
    }
}

