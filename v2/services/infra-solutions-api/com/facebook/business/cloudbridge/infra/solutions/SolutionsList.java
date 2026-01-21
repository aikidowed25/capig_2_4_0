/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.coroutines.Continuation
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.infra.solutions;

import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00a6@\u00a2\u0006\u0002\u0010\u0005J\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00a6@\u00a2\u0006\u0002\u0010\u0005\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/SolutionsList;", "", "getInstalledSolutions", "", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolution;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getInstalledSolutionsSortedByVersion", "signals.cloudbridge.v2.services.infra-solutions-api.jar-java17"})
public interface SolutionsList {
    @Nullable
    public Object getInstalledSolutions(@NotNull Continuation<? super List<? extends BuiltinSolution>> var1);

    @Nullable
    public Object getInstalledSolutionsSortedByVersion(@NotNull Continuation<? super List<? extends BuiltinSolution>> var1);
}

