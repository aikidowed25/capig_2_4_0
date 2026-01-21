/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskResult
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskStatus
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.coroutines.Continuation
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.web.datausage.handler;

import com.facebook.business.cloudbridge.hub.web.datausage.PipelineUsageService;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskResult;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskStatus;
import java.time.Clock;
import java.time.Instant;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u0006H\u0094@\u00a2\u0006\u0002\u0010\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/datausage/handler/DataUsageRoutesHandler;", "Lcom/facebook/business/cloudbridge/scheduler/task/SchedulerTaskBaseHandler;", "pipelineUsageService", "Lcom/facebook/business/cloudbridge/hub/web/datausage/PipelineUsageService;", "(Lcom/facebook/business/cloudbridge/hub/web/datausage/PipelineUsageService;)V", "run", "Lcom/facebook/business/cloudbridge/scheduler/task/SchedulerTaskResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class DataUsageRoutesHandler
extends SchedulerTaskBaseHandler {
    @NotNull
    private final PipelineUsageService pipelineUsageService;

    @Inject
    public DataUsageRoutesHandler(@NotNull PipelineUsageService pipelineUsageService) {
        Intrinsics.checkNotNullParameter((Object)((Object)pipelineUsageService), (String)"pipelineUsageService");
        super("Scheduler_Task_DataUsage");
        this.pipelineUsageService = pipelineUsageService;
    }

    @Nullable
    protected Object run(@NotNull Continuation<? super SchedulerTaskResult> $completion) {
        Instant instant = Clock.systemDefaultZone().instant();
        Intrinsics.checkNotNullExpressionValue((Object)instant, (String)"instant(...)");
        this.pipelineUsageService.runDataUsage(instant);
        return new SchedulerTaskResult(SchedulerTaskStatus.SUCCESS, null, 2, null);
    }
}

