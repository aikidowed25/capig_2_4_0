/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.BackupData
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.InstanceMetadata
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.TenantMigrationConfig
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.web.inframigration;

import com.facebook.business.cloudbridge.hub.web.inframigration.data.MigrationOperationStatus;
import com.facebook.business.cloudbridge.storage.config.dataobjects.BackupData;
import com.facebook.business.cloudbridge.storage.config.dataobjects.InstanceMetadata;
import com.facebook.business.cloudbridge.storage.config.dataobjects.TenantMigrationConfig;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u00a6@\u00a2\u0006\u0002\u0010\tJ\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\fJ\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u00a6@\u00a2\u0006\u0002\u0010\u0011J\u000e\u0010\u0012\u001a\u00020\u000eH\u00a6@\u00a2\u0006\u0002\u0010\u0013J&\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0018J\u0016\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u000eH\u00a6@\u00a2\u0006\u0002\u0010\u001bJF\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020 H\u00a6@\u00a2\u0006\u0002\u0010!J\u0016\u0010\"\u001a\u00020#2\u0006\u0010\u001a\u001a\u00020\u000eH\u00a6@\u00a2\u0006\u0002\u0010\u001b\u00a8\u0006$"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraMigrationBackupService;", "", "backupTenant", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/data/MigrationOperationStatus;", "migrationId", "", "oldTenantId", "tenantConfig", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/TenantMigrationConfig;", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/TenantMigrationConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "backupTenantsForMigration", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "decryptBackup", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/BackupData;", "data", "", "([BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCurrentSystemBackup", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFileBasedBackupFromRemoteHostEC2Legacy", "url", "username", "password", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveBackup", "backupData", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/BackupData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveBackupFromRemoteHostIntoOneTenant", "currentHostTenantId", "migratingClusterType", "instanceMetadata", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/InstanceMetadata;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/InstanceMetadata;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "validateBackupData", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public interface InfraMigrationBackupService {
    @Nullable
    public Object backupTenantsForMigration(@NotNull String var1, @NotNull Continuation<? super Unit> var2);

    @Nullable
    public Object backupTenant(@NotNull String var1, @NotNull String var2, @Nullable TenantMigrationConfig var3, @NotNull Continuation<? super MigrationOperationStatus> var4);

    @Nullable
    public Object getFileBasedBackupFromRemoteHostEC2Legacy(@NotNull String var1, @NotNull String var2, @NotNull String var3, @NotNull Continuation<? super BackupData> var4);

    @Nullable
    public Object decryptBackup(@NotNull byte[] var1, @NotNull Continuation<? super BackupData> var2);

    @Nullable
    public Object saveBackup(@NotNull BackupData var1, @NotNull Continuation<? super String> var2);

    @Nullable
    public Object getCurrentSystemBackup(@NotNull Continuation<? super BackupData> var1);

    @Nullable
    public Object saveBackupFromRemoteHostIntoOneTenant(@NotNull String var1, @NotNull String var2, @NotNull String var3, @NotNull String var4, @NotNull String var5, @NotNull String var6, @NotNull InstanceMetadata var7, @NotNull Continuation<? super String> var8);

    @Nullable
    public Object validateBackupData(@NotNull BackupData var1, @NotNull Continuation<? super Boolean> var2);
}

