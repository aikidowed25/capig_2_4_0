/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.config.access.ConfigImageAccessPatterns
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.config.access.cache;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.config.access.ConfigImageAccessPatterns;
import com.facebook.business.cloudbridge.config.access.cache.ConfigImageDaoImpl;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class ConfigImageDaoImpl_Factory
implements Factory<ConfigImageDaoImpl> {
    private final Provider<ConfigImageAccessPatterns> configImageAccessPatternsProvider;
    private final Provider<CloudbridgeMetrics> metricsProvider;
    private final Provider<CloudBridgeScopes> cloudBridgeScopesProvider;

    public ConfigImageDaoImpl_Factory(Provider<ConfigImageAccessPatterns> configImageAccessPatternsProvider, Provider<CloudbridgeMetrics> metricsProvider, Provider<CloudBridgeScopes> cloudBridgeScopesProvider) {
        this.configImageAccessPatternsProvider = configImageAccessPatternsProvider;
        this.metricsProvider = metricsProvider;
        this.cloudBridgeScopesProvider = cloudBridgeScopesProvider;
    }

    public ConfigImageDaoImpl get() {
        return ConfigImageDaoImpl_Factory.newInstance((ConfigImageAccessPatterns)this.configImageAccessPatternsProvider.get(), (CloudbridgeMetrics)this.metricsProvider.get(), (CloudBridgeScopes)this.cloudBridgeScopesProvider.get());
    }

    public static ConfigImageDaoImpl_Factory create(Provider<ConfigImageAccessPatterns> configImageAccessPatternsProvider, Provider<CloudbridgeMetrics> metricsProvider, Provider<CloudBridgeScopes> cloudBridgeScopesProvider) {
        return new ConfigImageDaoImpl_Factory(configImageAccessPatternsProvider, metricsProvider, cloudBridgeScopesProvider);
    }

    public static ConfigImageDaoImpl newInstance(ConfigImageAccessPatterns configImageAccessPatterns, CloudbridgeMetrics metrics, CloudBridgeScopes cloudBridgeScopes) {
        return new ConfigImageDaoImpl(configImageAccessPatterns, metrics, cloudBridgeScopes);
    }
}

