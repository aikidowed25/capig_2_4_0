/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.controlplane.account.AuthManager
 *  com.facebook.business.cloudbridge.pipeline.source.customEventMapping.CustomEventMapper
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.CustomEventMappingPreviewQuery;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.controlplane.account.AuthManager;
import com.facebook.business.cloudbridge.pipeline.source.customEventMapping.CustomEventMapper;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class CustomEventMappingPreviewQuery_Factory
implements Factory<CustomEventMappingPreviewQuery> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<AuthManager> authManagerProvider;
    private final Provider<CustomEventMapper> customEventMapperProvider;

    public CustomEventMappingPreviewQuery_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<AuthManager> authManagerProvider, Provider<CustomEventMapper> customEventMapperProvider) {
        this.scopesProvider = scopesProvider;
        this.authManagerProvider = authManagerProvider;
        this.customEventMapperProvider = customEventMapperProvider;
    }

    public CustomEventMappingPreviewQuery get() {
        return CustomEventMappingPreviewQuery_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (AuthManager)this.authManagerProvider.get(), (CustomEventMapper)this.customEventMapperProvider.get());
    }

    public static CustomEventMappingPreviewQuery_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<AuthManager> authManagerProvider, Provider<CustomEventMapper> customEventMapperProvider) {
        return new CustomEventMappingPreviewQuery_Factory(scopesProvider, authManagerProvider, customEventMapperProvider);
    }

    public static CustomEventMappingPreviewQuery newInstance(CloudBridgeScopes scopes, AuthManager authManager, CustomEventMapper customEventMapper) {
        return new CustomEventMappingPreviewQuery(scopes, authManager, customEventMapper);
    }
}

