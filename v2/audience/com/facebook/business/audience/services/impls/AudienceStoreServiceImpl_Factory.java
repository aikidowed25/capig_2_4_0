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

import com.facebook.business.audience.daos.interfaces.AudienceStoreDao;
import com.facebook.business.audience.mapping.AudienceDataObjectMapper;
import com.facebook.business.audience.services.impls.AudienceStoreServiceImpl;
import com.facebook.business.audience.services.interfaces.AudienceService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AudienceStoreServiceImpl_Factory
implements Factory<AudienceStoreServiceImpl> {
    private final Provider<AudienceDataObjectMapper> dataObjectMapperProvider;
    private final Provider<AudienceStoreDao> audienceStoreDaoProvider;
    private final Provider<AudienceService> audienceServiceProvider;

    public AudienceStoreServiceImpl_Factory(Provider<AudienceDataObjectMapper> dataObjectMapperProvider, Provider<AudienceStoreDao> audienceStoreDaoProvider, Provider<AudienceService> audienceServiceProvider) {
        this.dataObjectMapperProvider = dataObjectMapperProvider;
        this.audienceStoreDaoProvider = audienceStoreDaoProvider;
        this.audienceServiceProvider = audienceServiceProvider;
    }

    public AudienceStoreServiceImpl get() {
        return AudienceStoreServiceImpl_Factory.newInstance((AudienceDataObjectMapper)this.dataObjectMapperProvider.get(), (AudienceStoreDao)this.audienceStoreDaoProvider.get(), (AudienceService)this.audienceServiceProvider.get());
    }

    public static AudienceStoreServiceImpl_Factory create(Provider<AudienceDataObjectMapper> dataObjectMapperProvider, Provider<AudienceStoreDao> audienceStoreDaoProvider, Provider<AudienceService> audienceServiceProvider) {
        return new AudienceStoreServiceImpl_Factory(dataObjectMapperProvider, audienceStoreDaoProvider, audienceServiceProvider);
    }

    public static AudienceStoreServiceImpl newInstance(AudienceDataObjectMapper dataObjectMapper, AudienceStoreDao audienceStoreDao, AudienceService audienceService) {
        return new AudienceStoreServiceImpl(dataObjectMapper, audienceStoreDao, audienceService);
    }
}

