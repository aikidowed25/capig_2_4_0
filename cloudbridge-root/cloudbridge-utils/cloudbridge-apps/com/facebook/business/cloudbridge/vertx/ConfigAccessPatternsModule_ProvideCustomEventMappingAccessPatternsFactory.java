/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.CustomEventMappingAccessPatterns
 *  com.facebook.business.cloudbridge.config.access.PaginatedConfigRepository
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.vertx;

import com.facebook.business.cloudbridge.config.access.CustomEventMappingAccessPatterns;
import com.facebook.business.cloudbridge.config.access.PaginatedConfigRepository;
import com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class ConfigAccessPatternsModule_ProvideCustomEventMappingAccessPatternsFactory
implements Factory<CustomEventMappingAccessPatterns> {
    private final ConfigAccessPatternsModule module;
    private final Provider<PaginatedConfigRepository> configRepositoryProvider;

    public ConfigAccessPatternsModule_ProvideCustomEventMappingAccessPatternsFactory(ConfigAccessPatternsModule module, Provider<PaginatedConfigRepository> configRepositoryProvider) {
        this.module = module;
        this.configRepositoryProvider = configRepositoryProvider;
    }

    public CustomEventMappingAccessPatterns get() {
        return ConfigAccessPatternsModule_ProvideCustomEventMappingAccessPatternsFactory.provideCustomEventMappingAccessPatterns(this.module, (PaginatedConfigRepository)this.configRepositoryProvider.get());
    }

    public static ConfigAccessPatternsModule_ProvideCustomEventMappingAccessPatternsFactory create(ConfigAccessPatternsModule module, Provider<PaginatedConfigRepository> configRepositoryProvider) {
        return new ConfigAccessPatternsModule_ProvideCustomEventMappingAccessPatternsFactory(module, configRepositoryProvider);
    }

    public static CustomEventMappingAccessPatterns provideCustomEventMappingAccessPatterns(ConfigAccessPatternsModule instance, PaginatedConfigRepository configRepository) {
        return (CustomEventMappingAccessPatterns)Preconditions.checkNotNullFromProvides((Object)instance.provideCustomEventMappingAccessPatterns(configRepository));
    }
}

