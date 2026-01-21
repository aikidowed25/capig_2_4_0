/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.controlplane.account.AuthManager
 *  com.facebook.business.cloudbridge.jobs.AsyncJobTriggerService
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.graphql.mutators.inframigration;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.controlplane.account.AuthManager;
import com.facebook.business.cloudbridge.hub.graphql.mutators.inframigration.MigratePartnerFeaturesMutations;
import com.facebook.business.cloudbridge.jobs.AsyncJobTriggerService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class MigratePartnerFeaturesMutations_Factory
implements Factory<MigratePartnerFeaturesMutations> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<AuthManager> authManagerProvider;
    private final Provider<AsyncJobTriggerService> asyncJobTriggerServiceProvider;

    public MigratePartnerFeaturesMutations_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<AuthManager> authManagerProvider, Provider<AsyncJobTriggerService> asyncJobTriggerServiceProvider) {
        this.scopesProvider = scopesProvider;
        this.authManagerProvider = authManagerProvider;
        this.asyncJobTriggerServiceProvider = asyncJobTriggerServiceProvider;
    }

    public MigratePartnerFeaturesMutations get() {
        return MigratePartnerFeaturesMutations_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (AuthManager)this.authManagerProvider.get(), (AsyncJobTriggerService)this.asyncJobTriggerServiceProvider.get());
    }

    public static MigratePartnerFeaturesMutations_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<AuthManager> authManagerProvider, Provider<AsyncJobTriggerService> asyncJobTriggerServiceProvider) {
        return new MigratePartnerFeaturesMutations_Factory(scopesProvider, authManagerProvider, asyncJobTriggerServiceProvider);
    }

    public static MigratePartnerFeaturesMutations newInstance(CloudBridgeScopes scopes, AuthManager authManager, AsyncJobTriggerService asyncJobTriggerService) {
        return new MigratePartnerFeaturesMutations(scopes, authManager, asyncJobTriggerService);
    }
}

