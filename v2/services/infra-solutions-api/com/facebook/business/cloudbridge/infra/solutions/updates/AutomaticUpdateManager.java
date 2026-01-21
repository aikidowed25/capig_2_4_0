/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.infra.solutions.updates;

import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionType;
import com.facebook.business.cloudbridge.infra.solutions.updates.SolutionUpdatePlan;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0006J\"\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\bH\u00a6@\u00a2\u0006\u0002\u0010\nJ\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0003H\u00a6@\u00a2\u0006\u0002\u0010\u000fJ\"\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\bH\u00a6@\u00a2\u0006\u0002\u0010\nJ\u000e\u0010\u0012\u001a\u00020\u0013H\u00a6@\u00a2\u0006\u0002\u0010\u0014\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/updates/AutomaticUpdateManager;", "", "getSolutionUpdatePlan", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/SolutionUpdatePlan;", "solutionType", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionType;", "(Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSolutionUpdatePlans", "", "solutionTypes", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isAutomaticUpdateEnabled", "", "setSolutionUpdatePlan", "solutionUpdatePlan", "(Lcom/facebook/business/cloudbridge/infra/solutions/updates/SolutionUpdatePlan;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setSolutionUpdatePlans", "solutionUpdatePlans", "sync", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.services.infra-solutions-api.jar-java17"})
public interface AutomaticUpdateManager {
    @Nullable
    public Object setSolutionUpdatePlan(@NotNull SolutionUpdatePlan var1, @NotNull Continuation<? super SolutionUpdatePlan> var2);

    @Nullable
    public Object getSolutionUpdatePlan(@NotNull BuiltinSolutionType var1, @NotNull Continuation<? super SolutionUpdatePlan> var2);

    @Nullable
    public Object setSolutionUpdatePlans(@NotNull List<SolutionUpdatePlan> var1, @NotNull Continuation<? super List<SolutionUpdatePlan>> var2);

    @Nullable
    public Object getSolutionUpdatePlans(@NotNull List<? extends BuiltinSolutionType> var1, @NotNull Continuation<? super List<SolutionUpdatePlan>> var2);

    @Nullable
    public Object isAutomaticUpdateEnabled(@NotNull BuiltinSolutionType var1, @NotNull Continuation<? super Boolean> var2);

    @Nullable
    public Object sync(@NotNull Continuation<? super Unit> var1);
}

