/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterSecretService
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.infra.core.impl;

import com.facebook.business.cloudbridge.infra.core.ClusterSecretService;
import com.facebook.business.cloudbridge.infra.core.impl.InfraCoreModule;
import com.facebook.business.cloudbridge.infra.core.impl.db.DbClusterSecretService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class InfraCoreModule_ProvideClusterSecretServiceFactory
implements Factory<ClusterSecretService> {
    private final InfraCoreModule module;
    private final Provider<DbClusterSecretService> serviceProvider;

    public InfraCoreModule_ProvideClusterSecretServiceFactory(InfraCoreModule module, Provider<DbClusterSecretService> serviceProvider) {
        this.module = module;
        this.serviceProvider = serviceProvider;
    }

    public ClusterSecretService get() {
        return InfraCoreModule_ProvideClusterSecretServiceFactory.provideClusterSecretService(this.module, this.serviceProvider);
    }

    public static InfraCoreModule_ProvideClusterSecretServiceFactory create(InfraCoreModule module, Provider<DbClusterSecretService> serviceProvider) {
        return new InfraCoreModule_ProvideClusterSecretServiceFactory(module, serviceProvider);
    }

    public static ClusterSecretService provideClusterSecretService(InfraCoreModule instance, Provider<DbClusterSecretService> service) {
        return (ClusterSecretService)Preconditions.checkNotNullFromProvides((Object)instance.provideClusterSecretService(service));
    }
}

