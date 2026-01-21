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
package com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.UpdateDomainFilterMutation;
import com.facebook.business.cloudbridge.capig.controlplane.manager.PipelineFilterManager;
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
public final class UpdateDomainFilterMutation_Factory
implements Factory<UpdateDomainFilterMutation> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<PipelineManager> pipelineManagerProvider;
    private final Provider<PipelineFilterManager> pipelineFilterManagerProvider;

    public UpdateDomainFilterMutation_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<PipelineManager> pipelineManagerProvider, Provider<PipelineFilterManager> pipelineFilterManagerProvider) {
        this.scopesProvider = scopesProvider;
        this.pipelineManagerProvider = pipelineManagerProvider;
        this.pipelineFilterManagerProvider = pipelineFilterManagerProvider;
    }

    public UpdateDomainFilterMutation get() {
        return UpdateDomainFilterMutation_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (PipelineManager)this.pipelineManagerProvider.get(), (PipelineFilterManager)this.pipelineFilterManagerProvider.get());
    }

    public static UpdateDomainFilterMutation_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<PipelineManager> pipelineManagerProvider, Provider<PipelineFilterManager> pipelineFilterManagerProvider) {
        return new UpdateDomainFilterMutation_Factory(scopesProvider, pipelineManagerProvider, pipelineFilterManagerProvider);
    }

    public static UpdateDomainFilterMutation newInstance(CloudBridgeScopes scopes, PipelineManager pipelineManager, PipelineFilterManager pipelineFilterManager) {
        return new UpdateDomainFilterMutation(scopes, pipelineManager, pipelineFilterManager);
    }
}

