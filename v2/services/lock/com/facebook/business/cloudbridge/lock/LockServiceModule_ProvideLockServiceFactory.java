/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.DatabaseProviders
 *  com.facebook.business.cloudbridge.infra.core.StartupMetadata
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.lock;

import com.facebook.business.cloudbridge.infra.core.DatabaseProviders;
import com.facebook.business.cloudbridge.infra.core.StartupMetadata;
import com.facebook.business.cloudbridge.lock.DynamoDbLockService;
import com.facebook.business.cloudbridge.lock.FirestoreDbLockService;
import com.facebook.business.cloudbridge.lock.LockService;
import com.facebook.business.cloudbridge.lock.LockServiceModule;
import com.facebook.business.cloudbridge.lock.MariaDBLockService;
import com.facebook.business.cloudbridge.lock.StandaloneLockService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class LockServiceModule_ProvideLockServiceFactory
implements Factory<LockService> {
    private final LockServiceModule module;
    private final Provider<DynamoDbLockService> dynamoDbLockProvider;
    private final Provider<StandaloneLockService> standaloneLockProvider;
    private final Provider<MariaDBLockService> mariadbLockProvider;
    private final Provider<StartupMetadata> startupMetadataProvider;
    private final Provider<DatabaseProviders> databaseProvider;
    private final Provider<FirestoreDbLockService> firestoreDbLockProvider;

    public LockServiceModule_ProvideLockServiceFactory(LockServiceModule module, Provider<DynamoDbLockService> dynamoDbLockProvider, Provider<StandaloneLockService> standaloneLockProvider, Provider<MariaDBLockService> mariadbLockProvider, Provider<StartupMetadata> startupMetadataProvider, Provider<DatabaseProviders> databaseProvider, Provider<FirestoreDbLockService> firestoreDbLockProvider) {
        this.module = module;
        this.dynamoDbLockProvider = dynamoDbLockProvider;
        this.standaloneLockProvider = standaloneLockProvider;
        this.mariadbLockProvider = mariadbLockProvider;
        this.startupMetadataProvider = startupMetadataProvider;
        this.databaseProvider = databaseProvider;
        this.firestoreDbLockProvider = firestoreDbLockProvider;
    }

    public LockService get() {
        return LockServiceModule_ProvideLockServiceFactory.provideLockService(this.module, this.dynamoDbLockProvider, this.standaloneLockProvider, this.mariadbLockProvider, (StartupMetadata)this.startupMetadataProvider.get(), (DatabaseProviders)this.databaseProvider.get(), this.firestoreDbLockProvider);
    }

    public static LockServiceModule_ProvideLockServiceFactory create(LockServiceModule module, Provider<DynamoDbLockService> dynamoDbLockProvider, Provider<StandaloneLockService> standaloneLockProvider, Provider<MariaDBLockService> mariadbLockProvider, Provider<StartupMetadata> startupMetadataProvider, Provider<DatabaseProviders> databaseProvider, Provider<FirestoreDbLockService> firestoreDbLockProvider) {
        return new LockServiceModule_ProvideLockServiceFactory(module, dynamoDbLockProvider, standaloneLockProvider, mariadbLockProvider, startupMetadataProvider, databaseProvider, firestoreDbLockProvider);
    }

    public static LockService provideLockService(LockServiceModule instance, Provider<DynamoDbLockService> dynamoDbLockProvider, Provider<StandaloneLockService> standaloneLockProvider, Provider<MariaDBLockService> mariadbLockProvider, StartupMetadata startupMetadata, DatabaseProviders databaseProvider, Provider<FirestoreDbLockService> firestoreDbLockProvider) {
        return (LockService)Preconditions.checkNotNullFromProvides((Object)instance.provideLockService(dynamoDbLockProvider, standaloneLockProvider, mariadbLockProvider, startupMetadata, databaseProvider, firestoreDbLockProvider));
    }
}

