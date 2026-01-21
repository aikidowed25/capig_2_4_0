/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.UserData
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.web.backup.userData;

import com.facebook.business.cloudbridge.storage.config.dataobjects.UserData;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00a6@\u00a2\u0006\u0002\u0010\u0005J\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0007\u001a\u00020\bH\u00a6@\u00a2\u0006\u0002\u0010\tJ\u001c\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00a6@\u00a2\u0006\u0002\u0010\rJ,\u0010\u000e\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\bH\u00a6@\u00a2\u0006\u0002\u0010\u0010\u00a8\u0006\u0011"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/backup/userData/UserDataBackupService;", "", "getUserDataForPartner", "", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/UserData;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserDataForTenant", "tenantId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "putUserDataForPartner", "", "userData", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "putUserDataForTenant", "tenantIdFromBackup", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public interface UserDataBackupService {
    @Nullable
    public Object getUserDataForPartner(@NotNull Continuation<? super List<UserData>> var1);

    @Nullable
    public Object getUserDataForTenant(@NotNull String var1, @NotNull Continuation<? super List<UserData>> var2);

    @Nullable
    public Object putUserDataForPartner(@NotNull List<UserData> var1, @NotNull Continuation<? super Unit> var2);

    @Nullable
    public Object putUserDataForTenant(@NotNull List<UserData> var1, @NotNull String var2, @NotNull String var3, @NotNull Continuation<? super Unit> var4);
}

