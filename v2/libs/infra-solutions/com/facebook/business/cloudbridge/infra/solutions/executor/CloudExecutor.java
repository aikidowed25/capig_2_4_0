/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.solutions.executor.Executor
 *  com.facebook.business.cloudbridge.infra.solutions.executor.Executor$DefaultImpls
 *  com.facebook.business.cloudbridge.infra.solutions.executor.Executor$ExecutionResult
 *  kotlin.Metadata
 *  kotlin.coroutines.Continuation
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.infra.solutions.executor;

import com.facebook.business.cloudbridge.infra.solutions.executor.Executor;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&\u00a8\u0006\u0004"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/executor/CloudExecutor;", "Lcom/facebook/business/cloudbridge/infra/solutions/executor/Executor;", "isAvailable", "", "signals.cloudbridge.v2.libs.infra-solutions.jar-java17"})
public interface CloudExecutor
extends Executor {
    public boolean isAvailable();

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public static final class DefaultImpls {
        @Nullable
        public static Object runNoWait(@NotNull CloudExecutor $this, @NotNull String taskId, @NotNull String scriptUrl, @NotNull Map<String, String> scriptParams, @NotNull Map<String, ? extends Object> customAttributes, @NotNull Continuation<? super Executor.ExecutionResult> $completion) {
            return Executor.DefaultImpls.runNoWait((Executor)$this, (String)taskId, (String)scriptUrl, scriptParams, customAttributes, $completion);
        }
    }
}

