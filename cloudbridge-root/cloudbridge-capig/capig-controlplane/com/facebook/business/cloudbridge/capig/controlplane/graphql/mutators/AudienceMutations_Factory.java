/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.audience.consumer.services.interfaces.AudienceConsumerService
 *  com.facebook.business.audience.services.interfaces.AudienceService
 *  com.facebook.business.audience.services.interfaces.AudienceStoreService
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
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
import com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.AudienceMutations;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AudienceMutations_Factory
implements Factory<AudienceMutations> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<AudienceStoreService> audienceStoreServiceProvider;
    private final Provider<AudienceService> audienceServiceProvider;
    private final Provider<AudienceConsumerService> audienceConsumerServiceProvider;

    public AudienceMutations_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<AudienceStoreService> audienceStoreServiceProvider, Provider<AudienceService> audienceServiceProvider, Provider<AudienceConsumerService> audienceConsumerServiceProvider) {
        this.scopesProvider = scopesProvider;
        this.audienceStoreServiceProvider = audienceStoreServiceProvider;
        this.audienceServiceProvider = audienceServiceProvider;
        this.audienceConsumerServiceProvider = audienceConsumerServiceProvider;
    }

    public AudienceMutations get() {
        return AudienceMutations_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (AudienceStoreService)this.audienceStoreServiceProvider.get(), (AudienceService)this.audienceServiceProvider.get(), (AudienceConsumerService)this.audienceConsumerServiceProvider.get());
    }

    public static AudienceMutations_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<AudienceStoreService> audienceStoreServiceProvider, Provider<AudienceService> audienceServiceProvider, Provider<AudienceConsumerService> audienceConsumerServiceProvider) {
        return new AudienceMutations_Factory(scopesProvider, audienceStoreServiceProvider, audienceServiceProvider, audienceConsumerServiceProvider);
    }

    public static AudienceMutations newInstance(CloudBridgeScopes scopes, AudienceStoreService audienceStoreService, AudienceService audienceService, AudienceConsumerService audienceConsumerService) {
        return new AudienceMutations(scopes, audienceStoreService, audienceService, audienceConsumerService);
    }
}

