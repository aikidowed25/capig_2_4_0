/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution
 *  com.facebook.business.cloudbridge.infra.solutions.updates.SolutionUpdates
 *  com.facebook.business.cloudbridge.infra.solutions.updates.SolutionUpdates$Result
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.coroutines.Continuation
 *  kotlin.jvm.functions.Function3
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.infra.solutions.updates.impl.noop;

import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution;
import com.facebook.business.cloudbridge.infra.solutions.updates.SolutionUpdates;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0007\u00a2\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\tJV\u0010\n\u001a\u00020\u00042F\u0010\u000b\u001aB\b\u0001\u0012\u0013\u0012\u00110\u0006\u00a2\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0005\u0012\u0013\u0012\u00110\b\u00a2\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00110\fH\u0096@\u00a2\u0006\u0002\u0010\u0012\u00a8\u0006\u0013"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/noop/NoOpSolutionUpdates;", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/SolutionUpdates;", "()V", "update", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/SolutionUpdates$Result;", "solution", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolution;", "versionNumber", "", "(Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolution;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateAutomatic", "isAllowed", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "Lkotlin/coroutines/Continuation;", "", "", "(Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.libs.infra-solutions.jar-java17"})
public final class NoOpSolutionUpdates
implements SolutionUpdates {
    @Inject
    public NoOpSolutionUpdates() {
    }

    @Nullable
    public Object update(@NotNull BuiltinSolution solution, @NotNull String versionNumber, @NotNull Continuation<? super SolutionUpdates.Result> $completion) {
        return new SolutionUpdates.Result(false, "Update is not supported");
    }

    @Nullable
    public Object updateAutomatic(@NotNull Function3<? super BuiltinSolution, ? super String, ? super Continuation<? super Boolean>, ? extends Object> isAllowed, @NotNull Continuation<? super SolutionUpdates.Result> $completion) {
        return new SolutionUpdates.Result(false, "Update is not supported");
    }
}

