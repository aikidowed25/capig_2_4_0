/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.backup.AutomaticBackupConsentQuery
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.backup.BackupPrivateKeyQuery
 *  com.facebook.business.cloudbridge.hub.graphql.mutators.backup.AutomaticBackupConsentMutations
 *  com.facebook.business.cloudbridge.hub.graphql.mutators.backup.BackupPrivateKeyMutations
 *  com.facebook.business.cloudbridge.hub.graphql.mutators.backup.PerformBackupMutations
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.graphql.controlplane.platform.wiring;

import com.facebook.business.cloudbridge.graphql.controlplane.platform.wiring.BackupWiring;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.backup.AutomaticBackupConsentQuery;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.backup.BackupPrivateKeyQuery;
import com.facebook.business.cloudbridge.hub.graphql.mutators.backup.AutomaticBackupConsentMutations;
import com.facebook.business.cloudbridge.hub.graphql.mutators.backup.BackupPrivateKeyMutations;
import com.facebook.business.cloudbridge.hub.graphql.mutators.backup.PerformBackupMutations;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class BackupWiring_Factory
implements Factory<BackupWiring> {
    private final Provider<AutomaticBackupConsentQuery> automaticBackupConsentQueryProvider;
    private final Provider<AutomaticBackupConsentMutations> automaticBackupConsentMutationsProvider;
    private final Provider<PerformBackupMutations> performBackupMutationsProvider;
    private final Provider<BackupPrivateKeyQuery> backupPrivateKeyQueryProvider;
    private final Provider<BackupPrivateKeyMutations> backupPrivateKeyMutationsProvider;

    public BackupWiring_Factory(Provider<AutomaticBackupConsentQuery> automaticBackupConsentQueryProvider, Provider<AutomaticBackupConsentMutations> automaticBackupConsentMutationsProvider, Provider<PerformBackupMutations> performBackupMutationsProvider, Provider<BackupPrivateKeyQuery> backupPrivateKeyQueryProvider, Provider<BackupPrivateKeyMutations> backupPrivateKeyMutationsProvider) {
        this.automaticBackupConsentQueryProvider = automaticBackupConsentQueryProvider;
        this.automaticBackupConsentMutationsProvider = automaticBackupConsentMutationsProvider;
        this.performBackupMutationsProvider = performBackupMutationsProvider;
        this.backupPrivateKeyQueryProvider = backupPrivateKeyQueryProvider;
        this.backupPrivateKeyMutationsProvider = backupPrivateKeyMutationsProvider;
    }

    public BackupWiring get() {
        return BackupWiring_Factory.newInstance((AutomaticBackupConsentQuery)this.automaticBackupConsentQueryProvider.get(), (AutomaticBackupConsentMutations)this.automaticBackupConsentMutationsProvider.get(), (PerformBackupMutations)this.performBackupMutationsProvider.get(), (BackupPrivateKeyQuery)this.backupPrivateKeyQueryProvider.get(), (BackupPrivateKeyMutations)this.backupPrivateKeyMutationsProvider.get());
    }

    public static BackupWiring_Factory create(Provider<AutomaticBackupConsentQuery> automaticBackupConsentQueryProvider, Provider<AutomaticBackupConsentMutations> automaticBackupConsentMutationsProvider, Provider<PerformBackupMutations> performBackupMutationsProvider, Provider<BackupPrivateKeyQuery> backupPrivateKeyQueryProvider, Provider<BackupPrivateKeyMutations> backupPrivateKeyMutationsProvider) {
        return new BackupWiring_Factory(automaticBackupConsentQueryProvider, automaticBackupConsentMutationsProvider, performBackupMutationsProvider, backupPrivateKeyQueryProvider, backupPrivateKeyMutationsProvider);
    }

    public static BackupWiring newInstance(AutomaticBackupConsentQuery automaticBackupConsentQuery, AutomaticBackupConsentMutations automaticBackupConsentMutations, PerformBackupMutations performBackupMutations, BackupPrivateKeyQuery backupPrivateKeyQuery, BackupPrivateKeyMutations backupPrivateKeyMutations) {
        return new BackupWiring(automaticBackupConsentQuery, automaticBackupConsentMutations, performBackupMutations, backupPrivateKeyQuery, backupPrivateKeyMutations);
    }
}

