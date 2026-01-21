/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.solutions.executor.Executor$ExecutionResult
 *  com.facebook.business.cloudbridge.infra.solutions.executor.Executor$ExecutionResult$RESULT
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.coroutines.Continuation
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.infra.solutions.executor.local;

import com.facebook.business.cloudbridge.infra.solutions.executor.Executor;
import com.facebook.business.cloudbridge.infra.solutions.executor.LocalExecutor;
import java.time.Duration;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0007\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0096@\u00a2\u0006\u0002\u0010\u0007JN\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010\u000f\u001a\u00020\u0010H\u0096@\u00a2\u0006\u0002\u0010\u0011\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/executor/local/LongRunJobExecutor;", "Lcom/facebook/business/cloudbridge/infra/solutions/executor/LocalExecutor;", "()V", "result", "Lcom/facebook/business/cloudbridge/infra/solutions/executor/Executor$ExecutionResult;", "executionId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "run", "taskId", "scriptUrl", "scriptParams", "", "customAttributes", "", "timeoutDuration", "Ljava/time/Duration;", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/time/Duration;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.libs.infra-solutions.jar-java17"})
public final class LongRunJobExecutor
implements LocalExecutor {
    @Inject
    public LongRunJobExecutor() {
    }

    @Nullable
    public Object run(@NotNull String taskId, @NotNull String scriptUrl, @NotNull Map<String, String> scriptParams, @NotNull Map<String, ? extends Object> customAttributes, @NotNull Duration timeoutDuration, @NotNull Continuation<? super Executor.ExecutionResult> $completion) {
        return new Executor.ExecutionResult("local-" + taskId, Executor.ExecutionResult.RESULT.FAILED, "Local execution not yet implemented");
    }

    @Nullable
    public Object result(@NotNull String executionId, @NotNull Continuation<? super Executor.ExecutionResult> $completion) {
        return StringsKt.startsWith$default((String)executionId, (String)"local-", (boolean)false, (int)2, null) ? new Executor.ExecutionResult(executionId, Executor.ExecutionResult.RESULT.UNKNOWN, "Local result lookup not yet implemented") : new Executor.ExecutionResult(executionId, Executor.ExecutionResult.RESULT.UNKNOWN, "Invalid local execution ID format");
    }

    @Nullable
    public Object runNoWait(@NotNull String taskId, @NotNull String scriptUrl, @NotNull Map<String, String> scriptParams, @NotNull Map<String, ? extends Object> customAttributes, @NotNull Continuation<? super Executor.ExecutionResult> $completion) {
        return LocalExecutor.DefaultImpls.runNoWait(this, taskId, scriptUrl, scriptParams, customAttributes, $completion);
    }
}

