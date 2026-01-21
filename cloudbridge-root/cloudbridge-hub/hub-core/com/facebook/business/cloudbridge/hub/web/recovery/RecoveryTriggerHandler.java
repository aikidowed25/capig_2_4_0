/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.jobs.AsyncJob
 *  com.facebook.business.cloudbridge.jobs.AsyncJobTriggerService
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskResult
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskStatus
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.EventBridgeSchedulerConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.JobContainer
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.JobName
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
package com.facebook.business.cloudbridge.hub.web.recovery;

import com.facebook.business.cloudbridge.hub.web.recovery.RecoveryTriggerHandler;
import com.facebook.business.cloudbridge.jobs.AsyncJob;
import com.facebook.business.cloudbridge.jobs.AsyncJobTriggerService;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskResult;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskStatus;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.EventBridgeSchedulerConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.JobContainer;
import com.facebook.business.cloudbridge.storage.config.dataobjects.JobName;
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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\bH\u0094@\u00a2\u0006\u0002\u0010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/recovery/RecoveryTriggerHandler;", "Lcom/facebook/business/cloudbridge/scheduler/task/SchedulerTaskBaseHandler;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "asyncJobTriggerService", "Lcom/facebook/business/cloudbridge/jobs/AsyncJobTriggerService;", "(Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;Lcom/facebook/business/cloudbridge/jobs/AsyncJobTriggerService;)V", "run", "Lcom/facebook/business/cloudbridge/scheduler/task/SchedulerTaskResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class RecoveryTriggerHandler
extends SchedulerTaskBaseHandler {
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private final AsyncJobTriggerService asyncJobTriggerService;

    @Inject
    public RecoveryTriggerHandler(@NotNull ConfigDao configDao, @NotNull AsyncJobTriggerService asyncJobTriggerService) {
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)asyncJobTriggerService, (String)"asyncJobTriggerService");
        super("Scheduler_Task_Recovery");
        this.configDao = configDao;
        this.asyncJobTriggerService = asyncJobTriggerService;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    protected Object run(@NotNull Continuation<? super SchedulerTaskResult> $completion) {
        if (!($completion instanceof run.1)) ** GOTO lbl-1000
        var4_2 = $completion;
        if ((var4_2.label & -2147483648) != 0) {
            var4_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ RecoveryTriggerHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.run((Continuation<? super SchedulerTaskResult>)((Continuation)this));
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
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(EventBridgeSchedulerConfig.class), (Continuation)$continuation);
                if (v0 == var5_4) {
                    return var5_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (RecoveryTriggerHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                if (schedulerEnabled = ((EventBridgeSchedulerConfig)v0).getSchedulerEnabled()) {
                    $continuation.L$0 = null;
                    $continuation.label = 2;
                    v1 = this.asyncJobTriggerService.triggerAsyncJob(new AsyncJob(JobName.RECOVERY, JobContainer.RECOVERY, null, null, null, null, null, false, 252, null), (Continuation)$continuation);
                    if (v1 == var5_4) {
                        return var5_4;
                    }
                }
                ** GOTO lbl32
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl32:
                // 2 sources

                return new SchedulerTaskResult(SchedulerTaskStatus.SUCCESS, null, 2, null);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

