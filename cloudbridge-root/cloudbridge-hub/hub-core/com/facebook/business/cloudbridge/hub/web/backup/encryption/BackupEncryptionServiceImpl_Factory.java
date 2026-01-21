/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterSecretService
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.web.backup.encryption;

import com.facebook.business.cloudbridge.hub.web.backup.encryption.BackupEncryptionServiceImpl;
import com.facebook.business.cloudbridge.infra.core.ClusterSecretService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class BackupEncryptionServiceImpl_Factory
implements Factory<BackupEncryptionServiceImpl> {
    private final Provider<ClusterSecretService> secretServiceProvider;

    public BackupEncryptionServiceImpl_Factory(Provider<ClusterSecretService> secretServiceProvider) {
        this.secretServiceProvider = secretServiceProvider;
    }

    public BackupEncryptionServiceImpl get() {
        return BackupEncryptionServiceImpl_Factory.newInstance((ClusterSecretService)this.secretServiceProvider.get());
    }

    public static BackupEncryptionServiceImpl_Factory create(Provider<ClusterSecretService> secretServiceProvider) {
        return new BackupEncryptionServiceImpl_Factory(secretServiceProvider);
    }

    public static BackupEncryptionServiceImpl newInstance(ClusterSecretService secretService) {
        return new BackupEncryptionServiceImpl(secretService);
    }
}

