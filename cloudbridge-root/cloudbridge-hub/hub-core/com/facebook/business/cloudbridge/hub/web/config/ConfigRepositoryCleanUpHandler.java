/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.ConfigRepository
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
package com.facebook.business.cloudbridge.hub.web.config;

import com.facebook.business.cloudbridge.config.access.ConfigRepository;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskResult;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskStatus;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u0006H\u0094@\u00a2\u0006\u0002\u0010\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/config/ConfigRepositoryCleanUpHandler;", "Lcom/facebook/business/cloudbridge/scheduler/task/SchedulerTaskBaseHandler;", "configRepository", "Lcom/facebook/business/cloudbridge/config/access/ConfigRepository;", "(Lcom/facebook/business/cloudbridge/config/access/ConfigRepository;)V", "run", "Lcom/facebook/business/cloudbridge/scheduler/task/SchedulerTaskResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class ConfigRepositoryCleanUpHandler
extends SchedulerTaskBaseHandler {
    @NotNull
    private final ConfigRepository configRepository;

    @Inject
    public ConfigRepositoryCleanUpHandler(@NotNull ConfigRepository configRepository) {
        Intrinsics.checkNotNullParameter((Object)configRepository, (String)"configRepository");
        super("Scheduler_Task_ConfigRepositoryCleanup");
        this.configRepository = configRepository;
    }

    @Nullable
    protected Object run(@NotNull Continuation<? super SchedulerTaskResult> $completion) {
        this.configRepository.cleanup();
        return new SchedulerTaskResult(SchedulerTaskStatus.SUCCESS, null, 2, null);
    }
}

