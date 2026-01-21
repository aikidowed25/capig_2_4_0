/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.audience.infra.AudienceStreamManager
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.audience.managers.impls;

import com.facebook.business.audience.daos.interfaces.AudienceDao;
import com.facebook.business.audience.daos.interfaces.AudienceRuleDao;
import com.facebook.business.audience.infra.AudienceStreamManager;
import com.facebook.business.audience.managers.impls.AudienceIngestionHelper;
import com.facebook.business.audience.managers.impls.AudienceRuleManagerImpl;
import com.facebook.business.audience.managers.impls.AudienceRuleMatcher;
import com.facebook.business.audience.mapping.AudienceDataObjectMapper;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AudienceRuleManagerImpl_Factory
implements Factory<AudienceRuleManagerImpl> {
    private final Provider<AudienceDataObjectMapper> dataObjectMapperProvider;
    private final Provider<AudienceDao> audienceDaoProvider;
    private final Provider<AudienceRuleDao> audienceRuleDaoProvider;
    private final Provider<AudienceRuleMatcher> ruleMatcherProvider;
    private final Provider<AudienceStreamManager> audienceStreamManagerProvider;
    private final Provider<AudienceIngestionHelper> audienceIngestionHelperProvider;

    public AudienceRuleManagerImpl_Factory(Provider<AudienceDataObjectMapper> dataObjectMapperProvider, Provider<AudienceDao> audienceDaoProvider, Provider<AudienceRuleDao> audienceRuleDaoProvider, Provider<AudienceRuleMatcher> ruleMatcherProvider, Provider<AudienceStreamManager> audienceStreamManagerProvider, Provider<AudienceIngestionHelper> audienceIngestionHelperProvider) {
        this.dataObjectMapperProvider = dataObjectMapperProvider;
        this.audienceDaoProvider = audienceDaoProvider;
        this.audienceRuleDaoProvider = audienceRuleDaoProvider;
        this.ruleMatcherProvider = ruleMatcherProvider;
        this.audienceStreamManagerProvider = audienceStreamManagerProvider;
        this.audienceIngestionHelperProvider = audienceIngestionHelperProvider;
    }

    public AudienceRuleManagerImpl get() {
        return AudienceRuleManagerImpl_Factory.newInstance((AudienceDataObjectMapper)this.dataObjectMapperProvider.get(), (AudienceDao)this.audienceDaoProvider.get(), (AudienceRuleDao)this.audienceRuleDaoProvider.get(), (AudienceRuleMatcher)this.ruleMatcherProvider.get(), (AudienceStreamManager)this.audienceStreamManagerProvider.get(), (AudienceIngestionHelper)this.audienceIngestionHelperProvider.get());
    }

    public static AudienceRuleManagerImpl_Factory create(Provider<AudienceDataObjectMapper> dataObjectMapperProvider, Provider<AudienceDao> audienceDaoProvider, Provider<AudienceRuleDao> audienceRuleDaoProvider, Provider<AudienceRuleMatcher> ruleMatcherProvider, Provider<AudienceStreamManager> audienceStreamManagerProvider, Provider<AudienceIngestionHelper> audienceIngestionHelperProvider) {
        return new AudienceRuleManagerImpl_Factory(dataObjectMapperProvider, audienceDaoProvider, audienceRuleDaoProvider, ruleMatcherProvider, audienceStreamManagerProvider, audienceIngestionHelperProvider);
    }

    public static AudienceRuleManagerImpl newInstance(AudienceDataObjectMapper dataObjectMapper, AudienceDao audienceDao, AudienceRuleDao audienceRuleDao, AudienceRuleMatcher ruleMatcher, AudienceStreamManager audienceStreamManager, AudienceIngestionHelper audienceIngestionHelper) {
        return new AudienceRuleManagerImpl(dataObjectMapper, audienceDao, audienceRuleDao, ruleMatcher, audienceStreamManager, audienceIngestionHelper);
    }
}

