/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.AudienceRuleAccessPatternsImpl
 *  com.facebook.business.cloudbridge.config.access.ConfigRepository
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.config.access;

import com.facebook.business.cloudbridge.config.access.AudienceRuleAccessPatternsImpl;
import com.facebook.business.cloudbridge.config.access.ConfigRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AudienceRuleAccessPatternsImpl_Factory
implements Factory<AudienceRuleAccessPatternsImpl> {
    private final Provider<ConfigRepository> configRepositoryProvider;

    public AudienceRuleAccessPatternsImpl_Factory(Provider<ConfigRepository> configRepositoryProvider) {
        this.configRepositoryProvider = configRepositoryProvider;
    }

    public AudienceRuleAccessPatternsImpl get() {
        return AudienceRuleAccessPatternsImpl_Factory.newInstance((ConfigRepository)this.configRepositoryProvider.get());
    }

    public static AudienceRuleAccessPatternsImpl_Factory create(Provider<ConfigRepository> configRepositoryProvider) {
        return new AudienceRuleAccessPatternsImpl_Factory(configRepositoryProvider);
    }

    public static AudienceRuleAccessPatternsImpl newInstance(ConfigRepository configRepository) {
        return new AudienceRuleAccessPatternsImpl(configRepository);
    }
}

