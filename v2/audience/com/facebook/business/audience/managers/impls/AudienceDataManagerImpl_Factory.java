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
package com.facebook.business.audience.managers.impls;

import com.facebook.business.audience.managers.impls.AudienceDataManagerImpl;
import com.facebook.business.audience.managers.interfaces.AudienceRuleManager;
import com.facebook.business.audience.mapping.AudienceDataObjectMapper;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AudienceDataManagerImpl_Factory
implements Factory<AudienceDataManagerImpl> {
    private final Provider<AudienceDataObjectMapper> dataObjectMapperProvider;
    private final Provider<AudienceRuleManager> audienceRuleManagerProvider;

    public AudienceDataManagerImpl_Factory(Provider<AudienceDataObjectMapper> dataObjectMapperProvider, Provider<AudienceRuleManager> audienceRuleManagerProvider) {
        this.dataObjectMapperProvider = dataObjectMapperProvider;
        this.audienceRuleManagerProvider = audienceRuleManagerProvider;
    }

    public AudienceDataManagerImpl get() {
        return AudienceDataManagerImpl_Factory.newInstance((AudienceDataObjectMapper)this.dataObjectMapperProvider.get(), (AudienceRuleManager)this.audienceRuleManagerProvider.get());
    }

    public static AudienceDataManagerImpl_Factory create(Provider<AudienceDataObjectMapper> dataObjectMapperProvider, Provider<AudienceRuleManager> audienceRuleManagerProvider) {
        return new AudienceDataManagerImpl_Factory(dataObjectMapperProvider, audienceRuleManagerProvider);
    }

    public static AudienceDataManagerImpl newInstance(AudienceDataObjectMapper dataObjectMapper, AudienceRuleManager audienceRuleManager) {
        return new AudienceDataManagerImpl(dataObjectMapper, audienceRuleManager);
    }
}

