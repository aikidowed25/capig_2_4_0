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
package com.facebook.business.cloudbridge.infra.solutions;

import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionVersion;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0006J\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\u0006\u0010\u0004\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0006J\u001e\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0003H\u00a6@\u00a2\u0006\u0002\u0010\u000eJ$\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\bH\u00a6@\u00a2\u0006\u0002\u0010\u0011\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionsManager;", "", "getSolutionCurrentVersion", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionVersion;", "solution", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolution;", "(Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolution;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSolutionVersionHistory", "", "isSolutionInstalled", "", "registerSolution", "", "currentVersion", "(Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolution;Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionVersion;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setSolutionVersionHistory", "versionHistory", "(Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolution;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.services.infra-solutions-api.jar-java17"})
public interface BuiltinSolutionsManager {
    @Nullable
    public Object isSolutionInstalled(@NotNull BuiltinSolution var1, @NotNull Continuation<? super Boolean> var2);

    @Nullable
    public Object getSolutionCurrentVersion(@NotNull BuiltinSolution var1, @NotNull Continuation<? super BuiltinSolutionVersion> var2);

    @Nullable
    public Object registerSolution(@NotNull BuiltinSolution var1, @NotNull BuiltinSolutionVersion var2, @NotNull Continuation<? super Unit> var3);

    @Nullable
    public Object getSolutionVersionHistory(@NotNull BuiltinSolution var1, @NotNull Continuation<? super List<BuiltinSolutionVersion>> var2);

    @Nullable
    public Object setSolutionVersionHistory(@NotNull BuiltinSolution var1, @NotNull List<BuiltinSolutionVersion> var2, @NotNull Continuation<? super Unit> var3);
}

