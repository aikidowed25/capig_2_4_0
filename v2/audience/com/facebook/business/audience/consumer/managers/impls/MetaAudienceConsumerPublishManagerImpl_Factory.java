/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.audience.consumer.managers.impls;

import com.facebook.business.audience.consumer.client.DfcaApiClient;
import com.facebook.business.audience.consumer.daos.interfaces.AudienceConsumerPublishDAO;
import com.facebook.business.audience.consumer.daos.interfaces.AudienceConsumerSyncStatusDAO;
import com.facebook.business.audience.consumer.managers.impls.MetaAudienceConsumerPublishManagerImpl;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class MetaAudienceConsumerPublishManagerImpl_Factory
implements Factory<MetaAudienceConsumerPublishManagerImpl> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<DfcaApiClient> dfcaClientProvider;
    private final Provider<AudienceConsumerPublishDAO> audienceConsumerPublishDAOProvider;
    private final Provider<AudienceConsumerSyncStatusDAO> audienceConsumerSyncStatusDAOProvider;

    public MetaAudienceConsumerPublishManagerImpl_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<DfcaApiClient> dfcaClientProvider, Provider<AudienceConsumerPublishDAO> audienceConsumerPublishDAOProvider, Provider<AudienceConsumerSyncStatusDAO> audienceConsumerSyncStatusDAOProvider) {
        this.scopesProvider = scopesProvider;
        this.dfcaClientProvider = dfcaClientProvider;
        this.audienceConsumerPublishDAOProvider = audienceConsumerPublishDAOProvider;
        this.audienceConsumerSyncStatusDAOProvider = audienceConsumerSyncStatusDAOProvider;
    }

    public MetaAudienceConsumerPublishManagerImpl get() {
        return MetaAudienceConsumerPublishManagerImpl_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (DfcaApiClient)this.dfcaClientProvider.get(), (AudienceConsumerPublishDAO)this.audienceConsumerPublishDAOProvider.get(), (AudienceConsumerSyncStatusDAO)this.audienceConsumerSyncStatusDAOProvider.get());
    }

    public static MetaAudienceConsumerPublishManagerImpl_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<DfcaApiClient> dfcaClientProvider, Provider<AudienceConsumerPublishDAO> audienceConsumerPublishDAOProvider, Provider<AudienceConsumerSyncStatusDAO> audienceConsumerSyncStatusDAOProvider) {
        return new MetaAudienceConsumerPublishManagerImpl_Factory(scopesProvider, dfcaClientProvider, audienceConsumerPublishDAOProvider, audienceConsumerSyncStatusDAOProvider);
    }

    public static MetaAudienceConsumerPublishManagerImpl newInstance(CloudBridgeScopes scopes, DfcaApiClient dfcaClient, AudienceConsumerPublishDAO audienceConsumerPublishDAO, AudienceConsumerSyncStatusDAO audienceConsumerSyncStatusDAO) {
        return new MetaAudienceConsumerPublishManagerImpl(scopes, dfcaClient, audienceConsumerPublishDAO, audienceConsumerSyncStatusDAO);
    }
}

