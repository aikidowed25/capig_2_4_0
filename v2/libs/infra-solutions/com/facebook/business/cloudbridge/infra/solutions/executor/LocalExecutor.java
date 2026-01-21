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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/executor/LocalExecutor;", "Lcom/facebook/business/cloudbridge/infra/solutions/executor/Executor;", "signals.cloudbridge.v2.libs.infra-solutions.jar-java17"})
public interface LocalExecutor
extends Executor {

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public static final class DefaultImpls {
        @Nullable
        public static Object runNoWait(@NotNull LocalExecutor $this, @NotNull String taskId, @NotNull String scriptUrl, @NotNull Map<String, String> scriptParams, @NotNull Map<String, ? extends Object> customAttributes, @NotNull Continuation<? super Executor.ExecutionResult> $completion) {
            return Executor.DefaultImpls.runNoWait((Executor)$this, (String)taskId, (String)scriptUrl, scriptParams, customAttributes, $completion);
        }
    }
}

