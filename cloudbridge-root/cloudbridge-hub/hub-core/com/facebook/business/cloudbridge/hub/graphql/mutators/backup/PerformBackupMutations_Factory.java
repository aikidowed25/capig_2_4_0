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
package com.facebook.business.cloudbridge.hub.graphql.mutators.backup;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.hub.graphql.mutators.backup.PerformBackupMutations;
import com.facebook.business.cloudbridge.hub.web.backup.CloudbridgeBackupService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class PerformBackupMutations_Factory
implements Factory<PerformBackupMutations> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<CloudbridgeBackupService> cloudbridgeBackupServiceProvider;

    public PerformBackupMutations_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<CloudbridgeBackupService> cloudbridgeBackupServiceProvider) {
        this.scopesProvider = scopesProvider;
        this.cloudbridgeBackupServiceProvider = cloudbridgeBackupServiceProvider;
    }

    public PerformBackupMutations get() {
        return PerformBackupMutations_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (CloudbridgeBackupService)this.cloudbridgeBackupServiceProvider.get());
    }

    public static PerformBackupMutations_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<CloudbridgeBackupService> cloudbridgeBackupServiceProvider) {
        return new PerformBackupMutations_Factory(scopesProvider, cloudbridgeBackupServiceProvider);
    }

    public static PerformBackupMutations newInstance(CloudBridgeScopes scopes, CloudbridgeBackupService cloudbridgeBackupService) {
        return new PerformBackupMutations(scopes, cloudbridgeBackupService);
    }
}

