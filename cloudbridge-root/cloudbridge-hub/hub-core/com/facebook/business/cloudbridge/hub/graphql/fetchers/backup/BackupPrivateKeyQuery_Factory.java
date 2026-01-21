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
package com.facebook.business.cloudbridge.hub.graphql.fetchers.backup;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.backup.BackupPrivateKeyQuery;
import com.facebook.business.cloudbridge.hub.web.backup.encryption.BackupEncryptionService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class BackupPrivateKeyQuery_Factory
implements Factory<BackupPrivateKeyQuery> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<BackupEncryptionService> backupEncryptionServiceProvider;

    public BackupPrivateKeyQuery_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<BackupEncryptionService> backupEncryptionServiceProvider) {
        this.scopesProvider = scopesProvider;
        this.backupEncryptionServiceProvider = backupEncryptionServiceProvider;
    }

    public BackupPrivateKeyQuery get() {
        return BackupPrivateKeyQuery_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (BackupEncryptionService)this.backupEncryptionServiceProvider.get());
    }

    public static BackupPrivateKeyQuery_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<BackupEncryptionService> backupEncryptionServiceProvider) {
        return new BackupPrivateKeyQuery_Factory(scopesProvider, backupEncryptionServiceProvider);
    }

    public static BackupPrivateKeyQuery newInstance(CloudBridgeScopes scopes, BackupEncryptionService backupEncryptionService) {
        return new BackupPrivateKeyQuery(scopes, backupEncryptionService);
    }
}

