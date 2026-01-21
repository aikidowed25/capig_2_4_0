/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.PipelineHealthQuery;
import com.facebook.business.cloudbridge.capig.controlplane.manager.PipelineHealthManager;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class PipelineHealthQuery_Factory
implements Factory<PipelineHealthQuery> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<PipelineHealthManager> pipelineHealthManagerProvider;

    public PipelineHealthQuery_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<PipelineHealthManager> pipelineHealthManagerProvider) {
        this.scopesProvider = scopesProvider;
        this.pipelineHealthManagerProvider = pipelineHealthManagerProvider;
    }

    public PipelineHealthQuery get() {
        return PipelineHealthQuery_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (PipelineHealthManager)this.pipelineHealthManagerProvider.get());
    }

    public static PipelineHealthQuery_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<PipelineHealthManager> pipelineHealthManagerProvider) {
        return new PipelineHealthQuery_Factory(scopesProvider, pipelineHealthManagerProvider);
    }

    public static PipelineHealthQuery newInstance(CloudBridgeScopes scopes, PipelineHealthManager pipelineHealthManager) {
        return new PipelineHealthQuery(scopes, pipelineHealthManager);
    }
}

