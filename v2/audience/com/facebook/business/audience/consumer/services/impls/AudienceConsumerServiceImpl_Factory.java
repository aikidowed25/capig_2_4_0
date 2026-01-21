/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.audience.consumer.services.impls;

import com.facebook.business.audience.consumer.daos.interfaces.AudienceConsumerDAO;
import com.facebook.business.audience.consumer.managers.impls.AudienceConsumerPublishManagerImpl;
import com.facebook.business.audience.consumer.managers.impls.MetaAudienceConsumerPublishManagerImpl;
import com.facebook.business.audience.consumer.managers.interfaces.AudienceConsumerSyncManager;
import com.facebook.business.audience.consumer.mapping.AudienceConsumerObjectMapper;
import com.facebook.business.audience.consumer.services.impls.AudienceConsumerServiceImpl;
import com.facebook.business.audience.services.interfaces.AudienceService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AudienceConsumerServiceImpl_Factory
implements Factory<AudienceConsumerServiceImpl> {
    private final Provider<AudienceConsumerDAO> audienceConsumerDAOProvider;
    private final Provider<AudienceConsumerSyncManager> audienceConsumerSyncManagerProvider;
    private final Provider<MetaAudienceConsumerPublishManagerImpl> metaConsumerPublishManagerProvider;
    private final Provider<AudienceConsumerPublishManagerImpl> customConsumerPublishManagerProvider;
    private final Provider<AudienceConsumerObjectMapper> audienceConsumerObjectMapperProvider;
    private final Provider<AudienceService> audienceServiceProvider;

    public AudienceConsumerServiceImpl_Factory(Provider<AudienceConsumerDAO> audienceConsumerDAOProvider, Provider<AudienceConsumerSyncManager> audienceConsumerSyncManagerProvider, Provider<MetaAudienceConsumerPublishManagerImpl> metaConsumerPublishManagerProvider, Provider<AudienceConsumerPublishManagerImpl> customConsumerPublishManagerProvider, Provider<AudienceConsumerObjectMapper> audienceConsumerObjectMapperProvider, Provider<AudienceService> audienceServiceProvider) {
        this.audienceConsumerDAOProvider = audienceConsumerDAOProvider;
        this.audienceConsumerSyncManagerProvider = audienceConsumerSyncManagerProvider;
        this.metaConsumerPublishManagerProvider = metaConsumerPublishManagerProvider;
        this.customConsumerPublishManagerProvider = customConsumerPublishManagerProvider;
        this.audienceConsumerObjectMapperProvider = audienceConsumerObjectMapperProvider;
        this.audienceServiceProvider = audienceServiceProvider;
    }

    public AudienceConsumerServiceImpl get() {
        return AudienceConsumerServiceImpl_Factory.newInstance((AudienceConsumerDAO)this.audienceConsumerDAOProvider.get(), (AudienceConsumerSyncManager)this.audienceConsumerSyncManagerProvider.get(), (MetaAudienceConsumerPublishManagerImpl)this.metaConsumerPublishManagerProvider.get(), (AudienceConsumerPublishManagerImpl)this.customConsumerPublishManagerProvider.get(), (AudienceConsumerObjectMapper)this.audienceConsumerObjectMapperProvider.get(), (AudienceService)this.audienceServiceProvider.get());
    }

    public static AudienceConsumerServiceImpl_Factory create(Provider<AudienceConsumerDAO> audienceConsumerDAOProvider, Provider<AudienceConsumerSyncManager> audienceConsumerSyncManagerProvider, Provider<MetaAudienceConsumerPublishManagerImpl> metaConsumerPublishManagerProvider, Provider<AudienceConsumerPublishManagerImpl> customConsumerPublishManagerProvider, Provider<AudienceConsumerObjectMapper> audienceConsumerObjectMapperProvider, Provider<AudienceService> audienceServiceProvider) {
        return new AudienceConsumerServiceImpl_Factory(audienceConsumerDAOProvider, audienceConsumerSyncManagerProvider, metaConsumerPublishManagerProvider, customConsumerPublishManagerProvider, audienceConsumerObjectMapperProvider, audienceServiceProvider);
    }

    public static AudienceConsumerServiceImpl newInstance(AudienceConsumerDAO audienceConsumerDAO, AudienceConsumerSyncManager audienceConsumerSyncManager, MetaAudienceConsumerPublishManagerImpl metaConsumerPublishManager, AudienceConsumerPublishManagerImpl customConsumerPublishManager, AudienceConsumerObjectMapper audienceConsumerObjectMapper, AudienceService audienceService) {
        return new AudienceConsumerServiceImpl(audienceConsumerDAO, audienceConsumerSyncManager, metaConsumerPublishManager, customConsumerPublishManager, audienceConsumerObjectMapper, audienceService);
    }
}

