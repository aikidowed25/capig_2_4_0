/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.meta.business.cloudbridge.idgenerator.PipelineServiceIdGenerator
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.CustomEventMappingMutations;
import com.facebook.business.cloudbridge.capig.controlplane.manager.CustomEventMappingManager;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.meta.business.cloudbridge.idgenerator.PipelineServiceIdGenerator;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class CustomEventMappingMutations_Factory
implements Factory<CustomEventMappingMutations> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<CustomEventMappingManager> customEventMappingManagerProvider;
    private final Provider<PipelineServiceIdGenerator> idGeneratorProvider;

    public CustomEventMappingMutations_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<CustomEventMappingManager> customEventMappingManagerProvider, Provider<PipelineServiceIdGenerator> idGeneratorProvider) {
        this.scopesProvider = scopesProvider;
        this.customEventMappingManagerProvider = customEventMappingManagerProvider;
        this.idGeneratorProvider = idGeneratorProvider;
    }

    public CustomEventMappingMutations get() {
        return CustomEventMappingMutations_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (CustomEventMappingManager)this.customEventMappingManagerProvider.get(), (PipelineServiceIdGenerator)this.idGeneratorProvider.get());
    }

    public static CustomEventMappingMutations_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<CustomEventMappingManager> customEventMappingManagerProvider, Provider<PipelineServiceIdGenerator> idGeneratorProvider) {
        return new CustomEventMappingMutations_Factory(scopesProvider, customEventMappingManagerProvider, idGeneratorProvider);
    }

    public static CustomEventMappingMutations newInstance(CloudBridgeScopes scopes, CustomEventMappingManager customEventMappingManager, PipelineServiceIdGenerator idGenerator) {
        return new CustomEventMappingMutations(scopes, customEventMappingManager, idGenerator);
    }
}

