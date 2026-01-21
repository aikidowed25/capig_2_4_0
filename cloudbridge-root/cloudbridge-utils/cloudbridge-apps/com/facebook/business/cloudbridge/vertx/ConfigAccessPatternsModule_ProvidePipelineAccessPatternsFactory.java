/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.PaginatedConfigRepository
 *  com.facebook.business.cloudbridge.config.access.PipelineAccessPatterns
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.vertx;

import com.facebook.business.cloudbridge.config.access.PaginatedConfigRepository;
import com.facebook.business.cloudbridge.config.access.PipelineAccessPatterns;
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
public final class ConfigAccessPatternsModule_ProvidePipelineAccessPatternsFactory
implements Factory<PipelineAccessPatterns> {
    private final ConfigAccessPatternsModule module;
    private final Provider<PaginatedConfigRepository> configRepositoryProvider;

    public ConfigAccessPatternsModule_ProvidePipelineAccessPatternsFactory(ConfigAccessPatternsModule module, Provider<PaginatedConfigRepository> configRepositoryProvider) {
        this.module = module;
        this.configRepositoryProvider = configRepositoryProvider;
    }

    public PipelineAccessPatterns get() {
        return ConfigAccessPatternsModule_ProvidePipelineAccessPatternsFactory.providePipelineAccessPatterns(this.module, (PaginatedConfigRepository)this.configRepositoryProvider.get());
    }

    public static ConfigAccessPatternsModule_ProvidePipelineAccessPatternsFactory create(ConfigAccessPatternsModule module, Provider<PaginatedConfigRepository> configRepositoryProvider) {
        return new ConfigAccessPatternsModule_ProvidePipelineAccessPatternsFactory(module, configRepositoryProvider);
    }

    public static PipelineAccessPatterns providePipelineAccessPatterns(ConfigAccessPatternsModule instance, PaginatedConfigRepository configRepository) {
        return (PipelineAccessPatterns)Preconditions.checkNotNullFromProvides((Object)instance.providePipelineAccessPatterns(configRepository));
    }
}

