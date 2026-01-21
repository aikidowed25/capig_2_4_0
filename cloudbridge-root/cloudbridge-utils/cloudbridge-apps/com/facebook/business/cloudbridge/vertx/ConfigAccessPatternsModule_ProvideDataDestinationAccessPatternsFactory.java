/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.DataDestinationAccessPatterns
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

import com.facebook.business.cloudbridge.config.access.DataDestinationAccessPatterns;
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
public final class ConfigAccessPatternsModule_ProvideDataDestinationAccessPatternsFactory
implements Factory<DataDestinationAccessPatterns> {
    private final ConfigAccessPatternsModule module;
    private final Provider<PaginatedConfigRepository> configRepositoryProvider;
    private final Provider<PipelineAccessPatterns> pipelineAccessPatternsProvider;

    public ConfigAccessPatternsModule_ProvideDataDestinationAccessPatternsFactory(ConfigAccessPatternsModule module, Provider<PaginatedConfigRepository> configRepositoryProvider, Provider<PipelineAccessPatterns> pipelineAccessPatternsProvider) {
        this.module = module;
        this.configRepositoryProvider = configRepositoryProvider;
        this.pipelineAccessPatternsProvider = pipelineAccessPatternsProvider;
    }

    public DataDestinationAccessPatterns get() {
        return ConfigAccessPatternsModule_ProvideDataDestinationAccessPatternsFactory.provideDataDestinationAccessPatterns(this.module, (PaginatedConfigRepository)this.configRepositoryProvider.get(), (PipelineAccessPatterns)this.pipelineAccessPatternsProvider.get());
    }

    public static ConfigAccessPatternsModule_ProvideDataDestinationAccessPatternsFactory create(ConfigAccessPatternsModule module, Provider<PaginatedConfigRepository> configRepositoryProvider, Provider<PipelineAccessPatterns> pipelineAccessPatternsProvider) {
        return new ConfigAccessPatternsModule_ProvideDataDestinationAccessPatternsFactory(module, configRepositoryProvider, pipelineAccessPatternsProvider);
    }

    public static DataDestinationAccessPatterns provideDataDestinationAccessPatterns(ConfigAccessPatternsModule instance, PaginatedConfigRepository configRepository, PipelineAccessPatterns pipelineAccessPatterns) {
        return (DataDestinationAccessPatterns)Preconditions.checkNotNullFromProvides((Object)instance.provideDataDestinationAccessPatterns(configRepository, pipelineAccessPatterns));
    }
}

