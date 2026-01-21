/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.autoscale.AutoscaleManager
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskResult
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskStatus
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ScalingConfig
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
package com.facebook.business.cloudbridge.hub.web.scaling;

import com.facebook.business.cloudbridge.autoscale.AutoscaleManager;
import com.facebook.business.cloudbridge.hub.web.scaling.ReconcileScalingHandler;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskResult;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskStatus;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.ScalingConfig;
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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\bH\u0094@\u00a2\u0006\u0002\u0010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/scaling/ReconcileScalingHandler;", "Lcom/facebook/business/cloudbridge/scheduler/task/SchedulerTaskBaseHandler;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "autoscaleManager", "Lcom/facebook/business/cloudbridge/autoscale/AutoscaleManager;", "(Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;Lcom/facebook/business/cloudbridge/autoscale/AutoscaleManager;)V", "run", "Lcom/facebook/business/cloudbridge/scheduler/task/SchedulerTaskResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class ReconcileScalingHandler
extends SchedulerTaskBaseHandler {
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private final AutoscaleManager autoscaleManager;

    @Inject
    public ReconcileScalingHandler(@NotNull ConfigDao configDao, @NotNull AutoscaleManager autoscaleManager) {
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)autoscaleManager, (String)"autoscaleManager");
        super("Scheduler_Task_ScalingReconciling");
        this.configDao = configDao;
        this.autoscaleManager = autoscaleManager;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    protected Object run(@NotNull Continuation<? super SchedulerTaskResult> $completion) {
        block13: {
            if (!($completion instanceof run.1)) ** GOTO lbl-1000
            var6_2 = $completion;
            if ((var6_2.label & -2147483648) != 0) {
                var6_2.label -= -2147483648;
            } else lbl-1000:
            // 2 sources

            {
                $continuation = new ContinuationImpl(this, $completion){
                    Object L$0;
                    /* synthetic */ Object result;
                    final /* synthetic */ ReconcileScalingHandler this$0;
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
            var7_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    $continuation.L$0 = this;
                    $continuation.label = 1;
                    v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(ScalingConfig.class), (Continuation)$continuation);
                    if (v0 == var7_4) {
                        return var7_4;
                    }
                    ** GOTO lbl22
                }
                case 1: {
                    this = (ReconcileScalingHandler)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl22:
                    // 2 sources

                    if (disableScalingReconciliation = ((ScalingConfig)v0).getDisableScalingReconciliation()) break;
                    v1 = this.autoscaleManager.getRateBasedAutoscale();
                    if (v1 == null) break;
                    rateBasedAutoscale = v1;
                    $i$a$-let-ReconcileScalingHandler$run$2 = false;
                    $continuation.L$0 = this;
                    $continuation.label = 2;
                    v2 = rateBasedAutoscale.reconcile((Continuation)$continuation);
                    if (v2 == var7_4) {
                        return var7_4;
                    }
                    break;
                }
                case 2: {
                    $i$a$-let-ReconcileScalingHandler$run$2 = false;
                    this = (ReconcileScalingHandler)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v2 = $result;
                    break;
                }
            }
            v3 = this.autoscaleManager.getDataPipelineBasedAutoscale();
            if (v3 != null) {
                dataPipelineBasedAutoscale = v3;
                $i$a$-let-ReconcileScalingHandler$run$3 = false;
                $continuation.L$0 = null;
                $continuation.label = 3;
                v4 = dataPipelineBasedAutoscale.reconcile((Continuation)$continuation);
                if (v4 == var7_4) {
                    return var7_4;
                }
            }
            break block13;
            {
                case 3: {
                    $i$a$-let-ReconcileScalingHandler$run$3 = false;
                    ResultKt.throwOnFailure((Object)$result);
                    v4 = $result;
                }
            }
        }
        return new SchedulerTaskResult(SchedulerTaskStatus.SUCCESS, null, 2, null);
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

