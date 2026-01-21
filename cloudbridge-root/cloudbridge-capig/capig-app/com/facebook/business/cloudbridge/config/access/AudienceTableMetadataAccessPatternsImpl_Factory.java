/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.AudienceTableMetadataAccessPatternsImpl
 *  com.facebook.business.cloudbridge.config.access.ConfigRepository
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.config.access;

import com.facebook.business.cloudbridge.config.access.AudienceTableMetadataAccessPatternsImpl;
import com.facebook.business.cloudbridge.config.access.ConfigRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AudienceTableMetadataAccessPatternsImpl_Factory
implements Factory<AudienceTableMetadataAccessPatternsImpl> {
    private final Provider<ConfigRepository> configRepositoryProvider;

    public AudienceTableMetadataAccessPatternsImpl_Factory(Provider<ConfigRepository> configRepositoryProvider) {
        this.configRepositoryProvider = configRepositoryProvider;
    }

    public AudienceTableMetadataAccessPatternsImpl get() {
        return AudienceTableMetadataAccessPatternsImpl_Factory.newInstance((ConfigRepository)this.configRepositoryProvider.get());
    }

    public static AudienceTableMetadataAccessPatternsImpl_Factory create(Provider<ConfigRepository> configRepositoryProvider) {
        return new AudienceTableMetadataAccessPatternsImpl_Factory(configRepositoryProvider);
    }

    public static AudienceTableMetadataAccessPatternsImpl newInstance(ConfigRepository configRepository) {
        return new AudienceTableMetadataAccessPatternsImpl(configRepository);
    }
}

