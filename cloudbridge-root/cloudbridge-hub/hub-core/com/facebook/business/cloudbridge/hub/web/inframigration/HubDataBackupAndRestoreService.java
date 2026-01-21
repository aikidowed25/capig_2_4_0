/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.HubTenantData
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerData
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.TenantMigrationConfig
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.web.inframigration;

import com.facebook.business.cloudbridge.storage.config.dataobjects.HubTenantData;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerData;
import com.facebook.business.cloudbridge.storage.config.dataobjects.TenantMigrationConfig;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u00a6@\u00a2\u0006\u0002\u0010\tJ \u0010\n\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\rH\u00a6@\u00a2\u0006\u0002\u0010\u000eJ\u001e\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0011J\u0016\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0013\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/inframigration/HubDataBackupAndRestoreService;", "", "backupHubData", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/HubTenantData;", "migrationId", "", "tenantId", "tenantMigrationConfig", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/TenantMigrationConfig;", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/TenantMigrationConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "backupPartner", "", "partnerData", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PartnerData;", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PartnerData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "restoreHubData", "oldTenantId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "restorePartnerHubData", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public interface HubDataBackupAndRestoreService {
    @Nullable
    public Object backupHubData(@NotNull String var1, @NotNull String var2, @Nullable TenantMigrationConfig var3, @NotNull Continuation<? super HubTenantData> var4);

    @Nullable
    public Object restoreHubData(@NotNull String var1, @NotNull String var2, @NotNull Continuation<? super Unit> var3);

    @Nullable
    public Object restorePartnerHubData(@NotNull String var1, @NotNull Continuation<? super Unit> var2);

    @Nullable
    public Object backupPartner(@NotNull String var1, @Nullable PartnerData var2, @NotNull Continuation<? super Unit> var3);
}

