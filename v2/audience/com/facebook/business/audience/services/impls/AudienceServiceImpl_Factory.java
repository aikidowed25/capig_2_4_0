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
package com.facebook.business.audience.services.impls;

import com.facebook.business.audience.consumer.daos.interfaces.AudienceConsumerDAO;
import com.facebook.business.audience.daos.interfaces.AudienceDao;
import com.facebook.business.audience.daos.interfaces.AudienceRuleDao;
import com.facebook.business.audience.mapping.AudienceDataObjectMapper;
import com.facebook.business.audience.services.impls.AudienceServiceImpl;
import com.facebook.business.storage.daos.interfaces.StorageTableCreator;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AudienceServiceImpl_Factory
implements Factory<AudienceServiceImpl> {
    private final Provider<AudienceDataObjectMapper> dataObjectMapperProvider;
    private final Provider<AudienceRuleDao> audienceRuleDaoProvider;
    private final Provider<AudienceDao> audienceDaoProvider;
    private final Provider<AudienceConsumerDAO> audienceConsumerDaoProvider;
    private final Provider<StorageTableCreator> storageTableCreatorProvider;

    public AudienceServiceImpl_Factory(Provider<AudienceDataObjectMapper> dataObjectMapperProvider, Provider<AudienceRuleDao> audienceRuleDaoProvider, Provider<AudienceDao> audienceDaoProvider, Provider<AudienceConsumerDAO> audienceConsumerDaoProvider, Provider<StorageTableCreator> storageTableCreatorProvider) {
        this.dataObjectMapperProvider = dataObjectMapperProvider;
        this.audienceRuleDaoProvider = audienceRuleDaoProvider;
        this.audienceDaoProvider = audienceDaoProvider;
        this.audienceConsumerDaoProvider = audienceConsumerDaoProvider;
        this.storageTableCreatorProvider = storageTableCreatorProvider;
    }

    public AudienceServiceImpl get() {
        return AudienceServiceImpl_Factory.newInstance((AudienceDataObjectMapper)this.dataObjectMapperProvider.get(), (AudienceRuleDao)this.audienceRuleDaoProvider.get(), (AudienceDao)this.audienceDaoProvider.get(), (AudienceConsumerDAO)this.audienceConsumerDaoProvider.get(), (StorageTableCreator)this.storageTableCreatorProvider.get());
    }

    public static AudienceServiceImpl_Factory create(Provider<AudienceDataObjectMapper> dataObjectMapperProvider, Provider<AudienceRuleDao> audienceRuleDaoProvider, Provider<AudienceDao> audienceDaoProvider, Provider<AudienceConsumerDAO> audienceConsumerDaoProvider, Provider<StorageTableCreator> storageTableCreatorProvider) {
        return new AudienceServiceImpl_Factory(dataObjectMapperProvider, audienceRuleDaoProvider, audienceDaoProvider, audienceConsumerDaoProvider, storageTableCreatorProvider);
    }

    public static AudienceServiceImpl newInstance(AudienceDataObjectMapper dataObjectMapper, AudienceRuleDao audienceRuleDao, AudienceDao audienceDao, AudienceConsumerDAO audienceConsumerDao, StorageTableCreator storageTableCreator) {
        return new AudienceServiceImpl(dataObjectMapper, audienceRuleDao, audienceDao, audienceConsumerDao, storageTableCreator);
    }
}

