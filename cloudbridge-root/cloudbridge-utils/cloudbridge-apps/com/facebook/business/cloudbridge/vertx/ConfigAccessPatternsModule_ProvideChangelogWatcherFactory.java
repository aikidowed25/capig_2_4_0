/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.ConfigRepository
 *  com.facebook.business.cloudbridge.config.watch.ChangelogWatcher
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  io.vertx.core.Vertx
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.vertx;

import com.facebook.business.cloudbridge.config.access.ConfigRepository;
import com.facebook.business.cloudbridge.config.watch.ChangelogWatcher;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.vertx.core.Vertx;
import java.time.Clock;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class ConfigAccessPatternsModule_ProvideChangelogWatcherFactory
implements Factory<ChangelogWatcher> {
    private final ConfigAccessPatternsModule module;
    private final Provider<Vertx> vertxProvider;
    private final Provider<Clock> clockProvider;
    private final Provider<ConfigRepository> configRepositoryProvider;
    private final Provider<CloudbridgeMetrics> metricsProvider;

    public ConfigAccessPatternsModule_ProvideChangelogWatcherFactory(ConfigAccessPatternsModule module, Provider<Vertx> vertxProvider, Provider<Clock> clockProvider, Provider<ConfigRepository> configRepositoryProvider, Provider<CloudbridgeMetrics> metricsProvider) {
        this.module = module;
        this.vertxProvider = vertxProvider;
        this.clockProvider = clockProvider;
        this.configRepositoryProvider = configRepositoryProvider;
        this.metricsProvider = metricsProvider;
    }

    public ChangelogWatcher get() {
        return ConfigAccessPatternsModule_ProvideChangelogWatcherFactory.provideChangelogWatcher(this.module, (Vertx)this.vertxProvider.get(), (Clock)this.clockProvider.get(), (ConfigRepository)this.configRepositoryProvider.get(), (CloudbridgeMetrics)this.metricsProvider.get());
    }

    public static ConfigAccessPatternsModule_ProvideChangelogWatcherFactory create(ConfigAccessPatternsModule module, Provider<Vertx> vertxProvider, Provider<Clock> clockProvider, Provider<ConfigRepository> configRepositoryProvider, Provider<CloudbridgeMetrics> metricsProvider) {
        return new ConfigAccessPatternsModule_ProvideChangelogWatcherFactory(module, vertxProvider, clockProvider, configRepositoryProvider, metricsProvider);
    }

    public static ChangelogWatcher provideChangelogWatcher(ConfigAccessPatternsModule instance, Vertx vertx2, Clock clock, ConfigRepository configRepository, CloudbridgeMetrics metrics) {
        return (ChangelogWatcher)Preconditions.checkNotNullFromProvides((Object)instance.provideChangelogWatcher(vertx2, clock, configRepository, metrics));
    }
}

