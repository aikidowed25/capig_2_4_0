/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.controlplane.account.AuthManager
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.pipeline;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.pipeline.PipelinesQuery;
import com.facebook.business.cloudbridge.capig.controlplane.manager.PipelineManager;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.controlplane.account.AuthManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class PipelinesQuery_Factory
implements Factory<PipelinesQuery> {
    private final Provider<PipelineManager> pipelineManagerProvider;
    private final Provider<AuthManager> authManagerProvider;
    private final Provider<CloudBridgeScopes> scopesProvider;

    public PipelinesQuery_Factory(Provider<PipelineManager> pipelineManagerProvider, Provider<AuthManager> authManagerProvider, Provider<CloudBridgeScopes> scopesProvider) {
        this.pipelineManagerProvider = pipelineManagerProvider;
        this.authManagerProvider = authManagerProvider;
        this.scopesProvider = scopesProvider;
    }

    public PipelinesQuery get() {
        return PipelinesQuery_Factory.newInstance((PipelineManager)this.pipelineManagerProvider.get(), (AuthManager)this.authManagerProvider.get(), (CloudBridgeScopes)this.scopesProvider.get());
    }

    public static PipelinesQuery_Factory create(Provider<PipelineManager> pipelineManagerProvider, Provider<AuthManager> authManagerProvider, Provider<CloudBridgeScopes> scopesProvider) {
        return new PipelinesQuery_Factory(pipelineManagerProvider, authManagerProvider, scopesProvider);
    }

    public static PipelinesQuery newInstance(PipelineManager pipelineManager, AuthManager authManager, CloudBridgeScopes scopes) {
        return new PipelinesQuery(pipelineManager, authManager, scopes);
    }
}

