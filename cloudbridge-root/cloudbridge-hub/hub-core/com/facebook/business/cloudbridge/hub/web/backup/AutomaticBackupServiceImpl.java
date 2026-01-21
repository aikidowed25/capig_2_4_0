/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.BackupData
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.SolutionsHubConfig
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.web.backup;

import com.facebook.business.cloudbridge.hub.web.backup.AutomaticBackupService;
import com.facebook.business.cloudbridge.hub.web.backup.AutomaticBackupServiceImpl;
import com.facebook.business.cloudbridge.hub.web.backup.CloudbridgeBackupService;
import com.facebook.business.cloudbridge.hub.web.backup.RestoreResult;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.BackupData;
import com.facebook.business.cloudbridge.storage.config.dataobjects.SolutionsHubConfig;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\tJ\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0096@\u00a2\u0006\u0002\u0010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/backup/AutomaticBackupServiceImpl;", "Lcom/facebook/business/cloudbridge/hub/web/backup/AutomaticBackupService;", "cloudbridgeBackupService", "Lcom/facebook/business/cloudbridge/hub/web/backup/CloudbridgeBackupService;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "(Lcom/facebook/business/cloudbridge/hub/web/backup/CloudbridgeBackupService;Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;)V", "performBackup", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "restoreBackup", "Lcom/facebook/business/cloudbridge/hub/web/backup/RestoreResult;", "backupData", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/BackupData;", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/BackupData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class AutomaticBackupServiceImpl
implements AutomaticBackupService {
    @NotNull
    private final CloudbridgeBackupService cloudbridgeBackupService;
    @NotNull
    private final ConfigDao configDao;

    @Inject
    public AutomaticBackupServiceImpl(@NotNull CloudbridgeBackupService cloudbridgeBackupService, @NotNull ConfigDao configDao) {
        Intrinsics.checkNotNullParameter((Object)cloudbridgeBackupService, (String)"cloudbridgeBackupService");
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        this.cloudbridgeBackupService = cloudbridgeBackupService;
        this.configDao = configDao;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object performBackup(@NotNull Continuation<? super String> $completion) {
        if (!($completion instanceof performBackup.1)) ** GOTO lbl-1000
        var4_2 = $completion;
        if ((var4_2.label & -2147483648) != 0) {
            var4_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ AutomaticBackupServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.performBackup((Continuation<? super String>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var5_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(SolutionsHubConfig.class), (Continuation)$continuation);
                if (v0 == var5_4) {
                    return var5_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (AutomaticBackupServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                if (!(isAutomaticBackupEnabled = ((SolutionsHubConfig)v0).getShouldUseAutomaticBackup())) break;
                $continuation.L$0 = null;
                $continuation.label = 2;
                v1 = this.cloudbridgeBackupService.performBackup((Continuation<? super String>)$continuation);
                if (v1 == var5_4) {
                    return var5_4;
                }
                ** GOTO lbl32
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl32:
                // 2 sources

                return v1;
            }
        }
        return "";
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override
    @Nullable
    public Object restoreBackup(@NotNull BackupData backupData, @NotNull Continuation<? super RestoreResult> $completion) {
        return this.cloudbridgeBackupService.restoreBackup(backupData, $completion);
    }
}

