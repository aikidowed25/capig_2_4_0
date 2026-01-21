/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.jobs.AsyncJob
 *  com.facebook.business.cloudbridge.jobs.AsyncJobTriggerService
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskResult
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskStatus
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.JobContainer
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.JobName
 *  com.facebook.business.pipeline.health.PipelineHealthMetricsService
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.web.pipelineHealth;

import com.facebook.business.cloudbridge.capig.controlplane.web.pipelineHealth.PipelineHealthMetricsHandler;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.jobs.AsyncJob;
import com.facebook.business.cloudbridge.jobs.AsyncJobTriggerService;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskResult;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskStatus;
import com.facebook.business.cloudbridge.storage.config.dataobjects.JobContainer;
import com.facebook.business.cloudbridge.storage.config.dataobjects.JobName;
import com.facebook.business.pipeline.health.PipelineHealthMetricsService;
import java.time.Duration;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\nH\u0094@\u00a2\u0006\u0002\u0010\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/web/pipelineHealth/PipelineHealthMetricsHandler;", "Lcom/facebook/business/cloudbridge/scheduler/task/SchedulerTaskBaseHandler;", "features", "Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;", "asyncJobTriggerService", "Lcom/facebook/business/cloudbridge/jobs/AsyncJobTriggerService;", "service", "Lcom/facebook/business/pipeline/health/PipelineHealthMetricsService;", "(Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;Lcom/facebook/business/cloudbridge/jobs/AsyncJobTriggerService;Lcom/facebook/business/pipeline/health/PipelineHealthMetricsService;)V", "run", "Lcom/facebook/business/cloudbridge/scheduler/task/SchedulerTaskResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class PipelineHealthMetricsHandler
extends SchedulerTaskBaseHandler {
    @NotNull
    private final AHPConfigFeatures features;
    @NotNull
    private final AsyncJobTriggerService asyncJobTriggerService;
    @NotNull
    private final PipelineHealthMetricsService service;

    @Inject
    public PipelineHealthMetricsHandler(@NotNull AHPConfigFeatures features, @NotNull AsyncJobTriggerService asyncJobTriggerService, @NotNull PipelineHealthMetricsService service) {
        Intrinsics.checkNotNullParameter((Object)features, (String)"features");
        Intrinsics.checkNotNullParameter((Object)asyncJobTriggerService, (String)"asyncJobTriggerService");
        Intrinsics.checkNotNullParameter((Object)service, (String)"service");
        super("Scheduler_Task_PipelineHealthMetrics");
        this.features = features;
        this.asyncJobTriggerService = asyncJobTriggerService;
        this.service = service;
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
                final /* synthetic */ PipelineHealthMetricsHandler this$0;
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
                v0 = this.features.isPipelineHealthMetricsEnabled((Continuation)$continuation);
                if (v0 == var5_4) {
                    return var5_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (PipelineHealthMetricsHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                if (!((Boolean)v0).booleanValue()) {
                    return new SchedulerTaskResult(SchedulerTaskStatus.SKIPPED, null, 2, null);
                }
                v1 = Duration.ofMinutes(60L);
                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"ofMinutes(...)");
                $continuation.L$0 = this;
                $continuation.label = 2;
                v2 = this.asyncJobTriggerService.triggerAsyncJob(new AsyncJob(JobName.PIPELINE_HEALTH_METRICS, JobContainer.CAPIG, null, null, v1, null, null, false, 236, null), (Continuation)$continuation);
                if (v2 == var5_4) {
                    return var5_4;
                }
                ** GOTO lbl36
            }
            case 2: {
                this = (PipelineHealthMetricsHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl36:
                // 2 sources

                return new SchedulerTaskResult((result = this.service.runPipelineHealthMetricsForAll()) != null ? SchedulerTaskStatus.SUCCESS : SchedulerTaskStatus.FAILED, null, 2, null);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

