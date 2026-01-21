/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.flags.impl.ConfigBasedCloudbridgeFlags
 *  com.facebook.business.cloudbridge.storage.config.ConfigAccessor
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.flags.impl;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.flags.impl.ConfigBasedCloudbridgeFlags;
import com.facebook.business.cloudbridge.storage.config.ConfigAccessor;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class ConfigBasedCloudbridgeFlags_Factory
implements Factory<ConfigBasedCloudbridgeFlags> {
    private final Provider<ConfigAccessor> configAccessorProvider;
    private final Provider<CloudBridgeScopes> scopesProvider;

    public ConfigBasedCloudbridgeFlags_Factory(Provider<ConfigAccessor> configAccessorProvider, Provider<CloudBridgeScopes> scopesProvider) {
        this.configAccessorProvider = configAccessorProvider;
        this.scopesProvider = scopesProvider;
    }

    public ConfigBasedCloudbridgeFlags get() {
        return ConfigBasedCloudbridgeFlags_Factory.newInstance((ConfigAccessor)this.configAccessorProvider.get(), (CloudBridgeScopes)this.scopesProvider.get());
    }

    public static ConfigBasedCloudbridgeFlags_Factory create(Provider<ConfigAccessor> configAccessorProvider, Provider<CloudBridgeScopes> scopesProvider) {
        return new ConfigBasedCloudbridgeFlags_Factory(configAccessorProvider, scopesProvider);
    }

    public static ConfigBasedCloudbridgeFlags newInstance(ConfigAccessor configAccessor, CloudBridgeScopes scopes) {
        return new ConfigBasedCloudbridgeFlags(configAccessor, scopes);
    }
}

