/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.cb.telemetry.ContainerLogService
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.controlplane.account.AuthzEngine
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.graphql.mutators;

import com.facebook.business.cloudbridge.cb.telemetry.ContainerLogService;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.controlplane.account.AuthzEngine;
import com.facebook.business.cloudbridge.hub.graphql.mutators.DownloadSystemLogsMutations;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class DownloadSystemLogsMutations_Factory
implements Factory<DownloadSystemLogsMutations> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<ContainerLogService> containerLogServiceProvider;
    private final Provider<AuthzEngine> authzEngineProvider;

    public DownloadSystemLogsMutations_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<ContainerLogService> containerLogServiceProvider, Provider<AuthzEngine> authzEngineProvider) {
        this.scopesProvider = scopesProvider;
        this.containerLogServiceProvider = containerLogServiceProvider;
        this.authzEngineProvider = authzEngineProvider;
    }

    public DownloadSystemLogsMutations get() {
        return DownloadSystemLogsMutations_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (ContainerLogService)this.containerLogServiceProvider.get(), (AuthzEngine)this.authzEngineProvider.get());
    }

    public static DownloadSystemLogsMutations_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<ContainerLogService> containerLogServiceProvider, Provider<AuthzEngine> authzEngineProvider) {
        return new DownloadSystemLogsMutations_Factory(scopesProvider, containerLogServiceProvider, authzEngineProvider);
    }

    public static DownloadSystemLogsMutations newInstance(CloudBridgeScopes scopes, ContainerLogService containerLogService, AuthzEngine authzEngine) {
        return new DownloadSystemLogsMutations(scopes, containerLogService, authzEngine);
    }
}

