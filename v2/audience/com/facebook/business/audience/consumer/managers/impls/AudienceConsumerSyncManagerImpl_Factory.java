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
package com.facebook.business.audience.consumer.managers.impls;

import com.facebook.business.audience.consumer.daos.interfaces.AudienceConsumerSyncStatusDAO;
import com.facebook.business.audience.consumer.managers.impls.AudienceConsumerSyncManagerImpl;
import com.facebook.business.audience.services.interfaces.AudienceService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AudienceConsumerSyncManagerImpl_Factory
implements Factory<AudienceConsumerSyncManagerImpl> {
    private final Provider<AudienceService> audienceServiceProvider;
    private final Provider<AudienceConsumerSyncStatusDAO> audienceConsumerSyncStatusDAOProvider;

    public AudienceConsumerSyncManagerImpl_Factory(Provider<AudienceService> audienceServiceProvider, Provider<AudienceConsumerSyncStatusDAO> audienceConsumerSyncStatusDAOProvider) {
        this.audienceServiceProvider = audienceServiceProvider;
        this.audienceConsumerSyncStatusDAOProvider = audienceConsumerSyncStatusDAOProvider;
    }

    public AudienceConsumerSyncManagerImpl get() {
        return AudienceConsumerSyncManagerImpl_Factory.newInstance((AudienceService)this.audienceServiceProvider.get(), (AudienceConsumerSyncStatusDAO)this.audienceConsumerSyncStatusDAOProvider.get());
    }

    public static AudienceConsumerSyncManagerImpl_Factory create(Provider<AudienceService> audienceServiceProvider, Provider<AudienceConsumerSyncStatusDAO> audienceConsumerSyncStatusDAOProvider) {
        return new AudienceConsumerSyncManagerImpl_Factory(audienceServiceProvider, audienceConsumerSyncStatusDAOProvider);
    }

    public static AudienceConsumerSyncManagerImpl newInstance(AudienceService audienceService, AudienceConsumerSyncStatusDAO audienceConsumerSyncStatusDAO) {
        return new AudienceConsumerSyncManagerImpl(audienceService, audienceConsumerSyncStatusDAO);
    }
}

