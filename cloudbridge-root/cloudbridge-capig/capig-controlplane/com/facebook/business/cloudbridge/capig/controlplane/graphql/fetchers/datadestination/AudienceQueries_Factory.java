/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.audience.consumer.services.interfaces.AudienceConsumerService
 *  com.facebook.business.audience.services.interfaces.AudienceService
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.infra.core.ClusterSecretService
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.datadestination;

import com.facebook.business.audience.consumer.services.interfaces.AudienceConsumerService;
import com.facebook.business.audience.services.interfaces.AudienceService;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.datadestination.AudienceQueries;
import com.facebook.business.cloudbridge.capig.controlplane.manager.DataDestinationManager;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.infra.core.ClusterSecretService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AudienceQueries_Factory
implements Factory<AudienceQueries> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<DataDestinationManager> dataDestinationManagerProvider;
    private final Provider<AudienceService> audienceServiceProvider;
    private final Provider<AudienceConsumerService> audienceConsumerServiceProvider;
    private final Provider<ClusterSecretService> secretServiceProvider;

    public AudienceQueries_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<DataDestinationManager> dataDestinationManagerProvider, Provider<AudienceService> audienceServiceProvider, Provider<AudienceConsumerService> audienceConsumerServiceProvider, Provider<ClusterSecretService> secretServiceProvider) {
        this.scopesProvider = scopesProvider;
        this.dataDestinationManagerProvider = dataDestinationManagerProvider;
        this.audienceServiceProvider = audienceServiceProvider;
        this.audienceConsumerServiceProvider = audienceConsumerServiceProvider;
        this.secretServiceProvider = secretServiceProvider;
    }

    public AudienceQueries get() {
        return AudienceQueries_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (DataDestinationManager)this.dataDestinationManagerProvider.get(), (AudienceService)this.audienceServiceProvider.get(), (AudienceConsumerService)this.audienceConsumerServiceProvider.get(), (ClusterSecretService)this.secretServiceProvider.get());
    }

    public static AudienceQueries_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<DataDestinationManager> dataDestinationManagerProvider, Provider<AudienceService> audienceServiceProvider, Provider<AudienceConsumerService> audienceConsumerServiceProvider, Provider<ClusterSecretService> secretServiceProvider) {
        return new AudienceQueries_Factory(scopesProvider, dataDestinationManagerProvider, audienceServiceProvider, audienceConsumerServiceProvider, secretServiceProvider);
    }

    public static AudienceQueries newInstance(CloudBridgeScopes scopes, DataDestinationManager dataDestinationManager, AudienceService audienceService, AudienceConsumerService audienceConsumerService, ClusterSecretService secretService) {
        return new AudienceQueries(scopes, dataDestinationManager, audienceService, audienceConsumerService, secretService);
    }
}

