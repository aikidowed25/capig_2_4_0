/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.datamodel.tenant.Tenant
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CapigTenantData
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.TenantMigrationConfig
 *  kotlin.Metadata
 *  kotlin.coroutines.Continuation
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.web.inframigration;

import com.facebook.business.cloudbridge.datamodel.tenant.Tenant;
import com.facebook.business.cloudbridge.hub.web.inframigration.data.MigrationOperationStatus;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CapigTenantData;
import com.facebook.business.cloudbridge.storage.config.dataobjects.TenantMigrationConfig;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u00a6@\u00a2\u0006\u0002\u0010\tJ\u001e\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rH\u00a6@\u00a2\u0006\u0002\u0010\u000e\u00a8\u0006\u000f"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/inframigration/CapigDataBackupAndRestoreService;", "", "backupCapigData", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CapigTenantData;", "migrationId", "", "oldTenantId", "tenantMigrationConfig", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/TenantMigrationConfig;", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/TenantMigrationConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "restoreCapigData", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/data/MigrationOperationStatus;", "oldTenant", "Lcom/facebook/business/cloudbridge/datamodel/tenant/Tenant;", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/datamodel/tenant/Tenant;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public interface CapigDataBackupAndRestoreService {
    @Nullable
    public Object backupCapigData(@NotNull String var1, @NotNull String var2, @Nullable TenantMigrationConfig var3, @NotNull Continuation<? super CapigTenantData> var4);

    @Nullable
    public Object restoreCapigData(@NotNull String var1, @NotNull Tenant var2, @NotNull Continuation<? super MigrationOperationStatus> var3);
}

