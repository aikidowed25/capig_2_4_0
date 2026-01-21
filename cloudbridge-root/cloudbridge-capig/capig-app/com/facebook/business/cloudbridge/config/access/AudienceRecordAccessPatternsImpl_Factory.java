/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.AudienceRecordAccessPatternsImpl
 *  com.facebook.business.cloudbridge.config.access.ConfigRepository
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.config.access;

import com.facebook.business.cloudbridge.config.access.AudienceRecordAccessPatternsImpl;
import com.facebook.business.cloudbridge.config.access.ConfigRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AudienceRecordAccessPatternsImpl_Factory
implements Factory<AudienceRecordAccessPatternsImpl> {
    private final Provider<ConfigRepository> configRepositoryProvider;

    public AudienceRecordAccessPatternsImpl_Factory(Provider<ConfigRepository> configRepositoryProvider) {
        this.configRepositoryProvider = configRepositoryProvider;
    }

    public AudienceRecordAccessPatternsImpl get() {
        return AudienceRecordAccessPatternsImpl_Factory.newInstance((ConfigRepository)this.configRepositoryProvider.get());
    }

    public static AudienceRecordAccessPatternsImpl_Factory create(Provider<ConfigRepository> configRepositoryProvider) {
        return new AudienceRecordAccessPatternsImpl_Factory(configRepositoryProvider);
    }

    public static AudienceRecordAccessPatternsImpl newInstance(ConfigRepository configRepository) {
        return new AudienceRecordAccessPatternsImpl(configRepository);
    }
}

