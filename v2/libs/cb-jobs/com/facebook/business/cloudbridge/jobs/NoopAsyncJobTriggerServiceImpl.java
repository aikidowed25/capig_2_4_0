/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.jobs.AsyncJob
 *  com.facebook.business.cloudbridge.jobs.AsyncJobTriggerService
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.NotImplementedError
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.jvm.functions.Function0
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.jobs;

import com.facebook.business.cloudbridge.jobs.AsyncJob;
import com.facebook.business.cloudbridge.jobs.AsyncJobTriggerService;
import com.facebook.business.cloudbridge.jobs.NoopAsyncJobTriggerServiceImpl;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0007\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2={"Lcom/facebook/business/cloudbridge/jobs/NoopAsyncJobTriggerServiceImpl;", "Lcom/facebook/business/cloudbridge/jobs/AsyncJobTriggerService;", "()V", "logger", "Lmu/KLogger;", "triggerAsyncJob", "", "job", "Lcom/facebook/business/cloudbridge/jobs/AsyncJob;", "(Lcom/facebook/business/cloudbridge/jobs/AsyncJob;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.libs.cb-jobs.jar-java17"})
public final class NoopAsyncJobTriggerServiceImpl
implements AsyncJobTriggerService {
    @NotNull
    private final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);

    @Inject
    public NoopAsyncJobTriggerServiceImpl() {
    }

    @Nullable
    public Object triggerAsyncJob(@NotNull AsyncJob job, @NotNull Continuation<? super Unit> $completion) {
        String string = "Not yet implemented";
        throw new NotImplementedError("An operation is not implemented: " + string);
    }
}

