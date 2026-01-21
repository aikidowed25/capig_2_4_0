/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterType
 *  com.facebook.business.cloudbridge.infra.core.DatabaseProviders
 *  com.facebook.business.cloudbridge.infra.core.StartupMetadata
 *  dagger.Module
 *  dagger.Provides
 *  javax.inject.Provider
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.lock;

import com.facebook.business.cloudbridge.infra.core.ClusterType;
import com.facebook.business.cloudbridge.infra.core.DatabaseProviders;
import com.facebook.business.cloudbridge.infra.core.StartupMetadata;
import com.facebook.business.cloudbridge.lock.DynamoDbLockService;
import com.facebook.business.cloudbridge.lock.FirestoreDbLockService;
import com.facebook.business.cloudbridge.lock.LockService;
import com.facebook.business.cloudbridge.lock.MariaDBLockService;
import com.facebook.business.cloudbridge.lock.StandaloneLockService;
import dagger.Module;
import dagger.Provides;
import javax.inject.Provider;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Module
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002JP\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u0006H\u0007\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/lock/LockServiceModule;", "", "()V", "provideLockService", "Lcom/facebook/business/cloudbridge/lock/LockService;", "dynamoDbLockProvider", "Ljavax/inject/Provider;", "Lcom/facebook/business/cloudbridge/lock/DynamoDbLockService;", "standaloneLockProvider", "Lcom/facebook/business/cloudbridge/lock/StandaloneLockService;", "mariadbLockProvider", "Lcom/facebook/business/cloudbridge/lock/MariaDBLockService;", "startupMetadata", "Lcom/facebook/business/cloudbridge/infra/core/StartupMetadata;", "databaseProvider", "Lcom/facebook/business/cloudbridge/infra/core/DatabaseProviders;", "firestoreDbLockProvider", "Lcom/facebook/business/cloudbridge/lock/FirestoreDbLockService;", "signals.cloudbridge.v2.services.lock.jar-java17"})
public final class LockServiceModule {
    @Provides
    @Singleton
    @NotNull
    public final LockService provideLockService(@NotNull Provider<DynamoDbLockService> dynamoDbLockProvider, @NotNull Provider<StandaloneLockService> standaloneLockProvider, @NotNull Provider<MariaDBLockService> mariadbLockProvider, @NotNull StartupMetadata startupMetadata, @NotNull DatabaseProviders databaseProvider, @NotNull Provider<FirestoreDbLockService> firestoreDbLockProvider) {
        LockService lockService;
        Intrinsics.checkNotNullParameter(dynamoDbLockProvider, (String)"dynamoDbLockProvider");
        Intrinsics.checkNotNullParameter(standaloneLockProvider, (String)"standaloneLockProvider");
        Intrinsics.checkNotNullParameter(mariadbLockProvider, (String)"mariadbLockProvider");
        Intrinsics.checkNotNullParameter((Object)startupMetadata, (String)"startupMetadata");
        Intrinsics.checkNotNullParameter((Object)databaseProvider, (String)"databaseProvider");
        Intrinsics.checkNotNullParameter(firestoreDbLockProvider, (String)"firestoreDbLockProvider");
        if (startupMetadata.getClusterType() == ClusterType.CBDEV) {
            Object object = standaloneLockProvider.get();
            Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
            lockService = (LockService)object;
        } else if (databaseProvider == DatabaseProviders.DYNAMO_DB) {
            Object object = dynamoDbLockProvider.get();
            Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
            lockService = (LockService)object;
        } else if (databaseProvider == DatabaseProviders.FIRESTORE_DB) {
            Object object = firestoreDbLockProvider.get();
            Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
            lockService = (LockService)object;
        } else if (databaseProvider == DatabaseProviders.MARIA_DB) {
            Object object = mariadbLockProvider.get();
            Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
            lockService = (LockService)object;
        } else {
            throw new Exception("Unable to connect to any database");
        }
        return lockService;
    }
}

