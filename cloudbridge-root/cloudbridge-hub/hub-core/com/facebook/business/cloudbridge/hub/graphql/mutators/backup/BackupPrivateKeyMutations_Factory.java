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
import com.facebook.business.cloudbridge.hub.graphql.mutators.backup.BackupPrivateKeyMutations;
import com.facebook.business.cloudbridge.hub.web.backup.encryption.BackupEncryptionService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class BackupPrivateKeyMutations_Factory
implements Factory<BackupPrivateKeyMutations> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<BackupEncryptionService> backupEncryptionServiceProvider;

    public BackupPrivateKeyMutations_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<BackupEncryptionService> backupEncryptionServiceProvider) {
        this.scopesProvider = scopesProvider;
        this.backupEncryptionServiceProvider = backupEncryptionServiceProvider;
    }

    public BackupPrivateKeyMutations get() {
        return BackupPrivateKeyMutations_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (BackupEncryptionService)this.backupEncryptionServiceProvider.get());
    }

    public static BackupPrivateKeyMutations_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<BackupEncryptionService> backupEncryptionServiceProvider) {
        return new BackupPrivateKeyMutations_Factory(scopesProvider, backupEncryptionServiceProvider);
    }

    public static BackupPrivateKeyMutations newInstance(CloudBridgeScopes scopes, BackupEncryptionService backupEncryptionService) {
        return new BackupPrivateKeyMutations(scopes, backupEncryptionService);
    }
}

