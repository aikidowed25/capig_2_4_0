/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.web.activeTelemetry;

import com.facebook.business.cloudbridge.hub.web.activeTelemetry.InitializeApiEndpointsService;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class InitializeApiEndpointsService_Factory
implements Factory<InitializeApiEndpointsService> {
    private final Provider<ConfigDao> configDaoProvider;

    public InitializeApiEndpointsService_Factory(Provider<ConfigDao> configDaoProvider) {
        this.configDaoProvider = configDaoProvider;
    }

    public InitializeApiEndpointsService get() {
        return InitializeApiEndpointsService_Factory.newInstance((ConfigDao)this.configDaoProvider.get());
    }

    public static InitializeApiEndpointsService_Factory create(Provider<ConfigDao> configDaoProvider) {
        return new InitializeApiEndpointsService_Factory(configDaoProvider);
    }

    public static InitializeApiEndpointsService newInstance(ConfigDao configDao) {
        return new InitializeApiEndpointsService(configDao);
    }
}

