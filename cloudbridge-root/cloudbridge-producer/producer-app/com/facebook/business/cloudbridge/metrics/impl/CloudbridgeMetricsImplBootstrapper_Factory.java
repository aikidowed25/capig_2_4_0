/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.metrics.impl.CloudbridgeMetricsImplBootstrapper
 *  com.facebook.business.cloudbridge.metrics.impl.LateBindingCloudbridgeMetricsEnabledChecker
 *  com.facebook.business.cloudbridge.storage.config.ConfigAccessor
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.metrics.impl;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.metrics.impl.CloudbridgeMetricsImplBootstrapper;
import com.facebook.business.cloudbridge.metrics.impl.LateBindingCloudbridgeMetricsEnabledChecker;
import com.facebook.business.cloudbridge.storage.config.ConfigAccessor;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class CloudbridgeMetricsImplBootstrapper_Factory
implements Factory<CloudbridgeMetricsImplBootstrapper> {
    private final Provider<LateBindingCloudbridgeMetricsEnabledChecker> bindingProvider;
    private final Provider<ConfigAccessor> configAccessorProvider;
    private final Provider<CloudBridgeScopes> scopesProvider;

    public CloudbridgeMetricsImplBootstrapper_Factory(Provider<LateBindingCloudbridgeMetricsEnabledChecker> bindingProvider, Provider<ConfigAccessor> configAccessorProvider, Provider<CloudBridgeScopes> scopesProvider) {
        this.bindingProvider = bindingProvider;
        this.configAccessorProvider = configAccessorProvider;
        this.scopesProvider = scopesProvider;
    }

    public CloudbridgeMetricsImplBootstrapper get() {
        return CloudbridgeMetricsImplBootstrapper_Factory.newInstance((LateBindingCloudbridgeMetricsEnabledChecker)this.bindingProvider.get(), (ConfigAccessor)this.configAccessorProvider.get(), (CloudBridgeScopes)this.scopesProvider.get());
    }

    public static CloudbridgeMetricsImplBootstrapper_Factory create(Provider<LateBindingCloudbridgeMetricsEnabledChecker> bindingProvider, Provider<ConfigAccessor> configAccessorProvider, Provider<CloudBridgeScopes> scopesProvider) {
        return new CloudbridgeMetricsImplBootstrapper_Factory(bindingProvider, configAccessorProvider, scopesProvider);
    }

    public static CloudbridgeMetricsImplBootstrapper newInstance(LateBindingCloudbridgeMetricsEnabledChecker binding, ConfigAccessor configAccessor, CloudBridgeScopes scopes) {
        return new CloudbridgeMetricsImplBootstrapper(binding, configAccessor, scopes);
    }
}

