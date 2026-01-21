/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.web.inframigration;

import com.facebook.business.cloudbridge.hub.web.inframigration.InfraMigrationModule;
import com.facebook.business.cloudbridge.hub.web.inframigration.common.RemoteInstanceClient;
import com.facebook.business.cloudbridge.hub.web.inframigration.common.RemoteInstanceClientImpl;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class InfraMigrationModule_ProvideRemoteInstanceClientServiceProviderFactory
implements Factory<RemoteInstanceClient> {
    private final InfraMigrationModule module;
    private final Provider<RemoteInstanceClientImpl> remoteInstanceClientProvider;

    public InfraMigrationModule_ProvideRemoteInstanceClientServiceProviderFactory(InfraMigrationModule module, Provider<RemoteInstanceClientImpl> remoteInstanceClientProvider) {
        this.module = module;
        this.remoteInstanceClientProvider = remoteInstanceClientProvider;
    }

    public RemoteInstanceClient get() {
        return InfraMigrationModule_ProvideRemoteInstanceClientServiceProviderFactory.provideRemoteInstanceClientServiceProvider(this.module, this.remoteInstanceClientProvider);
    }

    public static InfraMigrationModule_ProvideRemoteInstanceClientServiceProviderFactory create(InfraMigrationModule module, Provider<RemoteInstanceClientImpl> remoteInstanceClientProvider) {
        return new InfraMigrationModule_ProvideRemoteInstanceClientServiceProviderFactory(module, remoteInstanceClientProvider);
    }

    public static RemoteInstanceClient provideRemoteInstanceClientServiceProvider(InfraMigrationModule instance, Provider<RemoteInstanceClientImpl> remoteInstanceClient) {
        return (RemoteInstanceClient)Preconditions.checkNotNullFromProvides((Object)instance.provideRemoteInstanceClientServiceProvider(remoteInstanceClient));
    }
}

