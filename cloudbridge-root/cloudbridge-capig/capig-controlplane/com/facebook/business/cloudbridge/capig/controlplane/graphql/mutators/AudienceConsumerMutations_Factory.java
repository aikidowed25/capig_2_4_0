/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.audience.consumer.services.interfaces.AudienceConsumerService
 *  com.facebook.business.audience.services.interfaces.AudienceService
 *  com.facebook.business.audience.services.interfaces.AudienceStoreService
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.commons.web.WebRequestScreener
 *  com.facebook.business.cloudbridge.infra.core.ClusterSecretService
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators;

import com.facebook.business.audience.consumer.services.interfaces.AudienceConsumerService;
import com.facebook.business.audience.services.interfaces.AudienceService;
import com.facebook.business.audience.services.interfaces.AudienceStoreService;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.AudienceConsumerMutations;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.commons.web.WebRequestScreener;
import com.facebook.business.cloudbridge.infra.core.ClusterSecretService;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AudienceConsumerMutations_Factory
implements Factory<AudienceConsumerMutations> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<AudienceConsumerService> audienceConsumerServiceProvider;
    private final Provider<ClusterSecretService> secretServiceProvider;
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<AudienceService> audienceServiceProvider;
    private final Provider<AudienceStoreService> audienceStoreServiceProvider;
    private final Provider<WebRequestScreener> webRequestScreenerProvider;

    public AudienceConsumerMutations_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<AudienceConsumerService> audienceConsumerServiceProvider, Provider<ClusterSecretService> secretServiceProvider, Provider<ConfigDao> configDaoProvider, Provider<AudienceService> audienceServiceProvider, Provider<AudienceStoreService> audienceStoreServiceProvider, Provider<WebRequestScreener> webRequestScreenerProvider) {
        this.scopesProvider = scopesProvider;
        this.audienceConsumerServiceProvider = audienceConsumerServiceProvider;
        this.secretServiceProvider = secretServiceProvider;
        this.configDaoProvider = configDaoProvider;
        this.audienceServiceProvider = audienceServiceProvider;
        this.audienceStoreServiceProvider = audienceStoreServiceProvider;
        this.webRequestScreenerProvider = webRequestScreenerProvider;
    }

    public AudienceConsumerMutations get() {
        return AudienceConsumerMutations_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (AudienceConsumerService)this.audienceConsumerServiceProvider.get(), (ClusterSecretService)this.secretServiceProvider.get(), (ConfigDao)this.configDaoProvider.get(), (AudienceService)this.audienceServiceProvider.get(), (AudienceStoreService)this.audienceStoreServiceProvider.get(), (WebRequestScreener)this.webRequestScreenerProvider.get());
    }

    public static AudienceConsumerMutations_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<AudienceConsumerService> audienceConsumerServiceProvider, Provider<ClusterSecretService> secretServiceProvider, Provider<ConfigDao> configDaoProvider, Provider<AudienceService> audienceServiceProvider, Provider<AudienceStoreService> audienceStoreServiceProvider, Provider<WebRequestScreener> webRequestScreenerProvider) {
        return new AudienceConsumerMutations_Factory(scopesProvider, audienceConsumerServiceProvider, secretServiceProvider, configDaoProvider, audienceServiceProvider, audienceStoreServiceProvider, webRequestScreenerProvider);
    }

    public static AudienceConsumerMutations newInstance(CloudBridgeScopes scopes, AudienceConsumerService audienceConsumerService, ClusterSecretService secretService, ConfigDao configDao, AudienceService audienceService, AudienceStoreService audienceStoreService, WebRequestScreener webRequestScreener) {
        return new AudienceConsumerMutations(scopes, audienceConsumerService, secretService, configDao, audienceService, audienceStoreService, webRequestScreener);
    }
}

