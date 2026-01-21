/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.BootstrapActionAccessPatterns
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.vertx;

import com.facebook.business.cloudbridge.config.access.BootstrapActionAccessPatterns;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution;
import com.facebook.business.cloudbridge.vertx.CloudbridgeAppBootstrapService;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class CloudbridgeAppBootstrapService_Factory {
    private final Provider<BootstrapActionAccessPatterns> bootstrapActionAccessPatternsProvider;

    public CloudbridgeAppBootstrapService_Factory(Provider<BootstrapActionAccessPatterns> bootstrapActionAccessPatternsProvider) {
        this.bootstrapActionAccessPatternsProvider = bootstrapActionAccessPatternsProvider;
    }

    public CloudbridgeAppBootstrapService get(BuiltinSolution solution) {
        return CloudbridgeAppBootstrapService_Factory.newInstance((BootstrapActionAccessPatterns)this.bootstrapActionAccessPatternsProvider.get(), solution);
    }

    public static CloudbridgeAppBootstrapService_Factory create(Provider<BootstrapActionAccessPatterns> bootstrapActionAccessPatternsProvider) {
        return new CloudbridgeAppBootstrapService_Factory(bootstrapActionAccessPatternsProvider);
    }

    public static CloudbridgeAppBootstrapService newInstance(BootstrapActionAccessPatterns bootstrapActionAccessPatterns, BuiltinSolution solution) {
        return new CloudbridgeAppBootstrapService(bootstrapActionAccessPatterns, solution);
    }
}

