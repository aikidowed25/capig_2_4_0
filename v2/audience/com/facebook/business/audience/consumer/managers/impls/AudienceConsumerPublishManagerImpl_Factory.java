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

import com.facebook.business.audience.consumer.client.AudienceConsumerApiClient;
import com.facebook.business.audience.consumer.client.AudienceCustomSchemaParser;
import com.facebook.business.audience.consumer.daos.interfaces.AudienceConsumerPublishDAO;
import com.facebook.business.audience.consumer.daos.interfaces.AudienceConsumerSyncStatusDAO;
import com.facebook.business.audience.consumer.managers.impls.AudienceConsumerPublishManagerImpl;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AudienceConsumerPublishManagerImpl_Factory
implements Factory<AudienceConsumerPublishManagerImpl> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<AudienceConsumerApiClient> audienceConsumerApiClientProvider;
    private final Provider<AudienceConsumerPublishDAO> audienceConsumerPublishDAOProvider;
    private final Provider<AudienceCustomSchemaParser> schemaParserProvider;
    private final Provider<AudienceConsumerSyncStatusDAO> audienceConsumerSyncStatusDAOProvider;

    public AudienceConsumerPublishManagerImpl_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<AudienceConsumerApiClient> audienceConsumerApiClientProvider, Provider<AudienceConsumerPublishDAO> audienceConsumerPublishDAOProvider, Provider<AudienceCustomSchemaParser> schemaParserProvider, Provider<AudienceConsumerSyncStatusDAO> audienceConsumerSyncStatusDAOProvider) {
        this.scopesProvider = scopesProvider;
        this.audienceConsumerApiClientProvider = audienceConsumerApiClientProvider;
        this.audienceConsumerPublishDAOProvider = audienceConsumerPublishDAOProvider;
        this.schemaParserProvider = schemaParserProvider;
        this.audienceConsumerSyncStatusDAOProvider = audienceConsumerSyncStatusDAOProvider;
    }

    public AudienceConsumerPublishManagerImpl get() {
        return AudienceConsumerPublishManagerImpl_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (AudienceConsumerApiClient)this.audienceConsumerApiClientProvider.get(), (AudienceConsumerPublishDAO)this.audienceConsumerPublishDAOProvider.get(), (AudienceCustomSchemaParser)this.schemaParserProvider.get(), (AudienceConsumerSyncStatusDAO)this.audienceConsumerSyncStatusDAOProvider.get());
    }

    public static AudienceConsumerPublishManagerImpl_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<AudienceConsumerApiClient> audienceConsumerApiClientProvider, Provider<AudienceConsumerPublishDAO> audienceConsumerPublishDAOProvider, Provider<AudienceCustomSchemaParser> schemaParserProvider, Provider<AudienceConsumerSyncStatusDAO> audienceConsumerSyncStatusDAOProvider) {
        return new AudienceConsumerPublishManagerImpl_Factory(scopesProvider, audienceConsumerApiClientProvider, audienceConsumerPublishDAOProvider, schemaParserProvider, audienceConsumerSyncStatusDAOProvider);
    }

    public static AudienceConsumerPublishManagerImpl newInstance(CloudBridgeScopes scopes, AudienceConsumerApiClient audienceConsumerApiClient, AudienceConsumerPublishDAO audienceConsumerPublishDAO, AudienceCustomSchemaParser schemaParser, AudienceConsumerSyncStatusDAO audienceConsumerSyncStatusDAO) {
        return new AudienceConsumerPublishManagerImpl(scopes, audienceConsumerApiClient, audienceConsumerPublishDAO, schemaParser, audienceConsumerSyncStatusDAO);
    }
}

