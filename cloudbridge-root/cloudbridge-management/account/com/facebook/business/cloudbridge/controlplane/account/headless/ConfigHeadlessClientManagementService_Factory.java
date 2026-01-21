/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.HeadlessClientAccessPatterns
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  io.vertx.core.Vertx
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.controlplane.account.headless;

import com.facebook.business.cloudbridge.config.access.HeadlessClientAccessPatterns;
import com.facebook.business.cloudbridge.controlplane.account.headless.ConfigHeadlessClientManagementService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.vertx.core.Vertx;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class ConfigHeadlessClientManagementService_Factory
implements Factory<ConfigHeadlessClientManagementService> {
    private final Provider<Vertx> vertxProvider;
    private final Provider<HeadlessClientAccessPatterns> clientAccessPatternsProvider;
    private final Provider<String> appSecretProvider;

    public ConfigHeadlessClientManagementService_Factory(Provider<Vertx> vertxProvider, Provider<HeadlessClientAccessPatterns> clientAccessPatternsProvider, Provider<String> appSecretProvider) {
        this.vertxProvider = vertxProvider;
        this.clientAccessPatternsProvider = clientAccessPatternsProvider;
        this.appSecretProvider = appSecretProvider;
    }

    public ConfigHeadlessClientManagementService get() {
        return ConfigHeadlessClientManagementService_Factory.newInstance((Vertx)this.vertxProvider.get(), (HeadlessClientAccessPatterns)this.clientAccessPatternsProvider.get(), (String)this.appSecretProvider.get());
    }

    public static ConfigHeadlessClientManagementService_Factory create(Provider<Vertx> vertxProvider, Provider<HeadlessClientAccessPatterns> clientAccessPatternsProvider, Provider<String> appSecretProvider) {
        return new ConfigHeadlessClientManagementService_Factory(vertxProvider, clientAccessPatternsProvider, appSecretProvider);
    }

    public static ConfigHeadlessClientManagementService newInstance(Vertx vertx, HeadlessClientAccessPatterns clientAccessPatterns, String appSecret) {
        return new ConfigHeadlessClientManagementService(vertx, clientAccessPatterns, appSecret);
    }
}

