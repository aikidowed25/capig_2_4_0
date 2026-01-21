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

import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.DomainFiltersQuery;
import com.facebook.business.cloudbridge.capig.controlplane.manager.PipelineManager;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class DomainFiltersQuery_Factory
implements Factory<DomainFiltersQuery> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<PipelineManager> pipelineManagerProvider;

    public DomainFiltersQuery_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<PipelineManager> pipelineManagerProvider) {
        this.scopesProvider = scopesProvider;
        this.pipelineManagerProvider = pipelineManagerProvider;
    }

    public DomainFiltersQuery get() {
        return DomainFiltersQuery_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (PipelineManager)this.pipelineManagerProvider.get());
    }

    public static DomainFiltersQuery_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<PipelineManager> pipelineManagerProvider) {
        return new DomainFiltersQuery_Factory(scopesProvider, pipelineManagerProvider);
    }

    public static DomainFiltersQuery newInstance(CloudBridgeScopes scopes, PipelineManager pipelineManager) {
        return new DomainFiltersQuery(scopes, pipelineManager);
    }
}

