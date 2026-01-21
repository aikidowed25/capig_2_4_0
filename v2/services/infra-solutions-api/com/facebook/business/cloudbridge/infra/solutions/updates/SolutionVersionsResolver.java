/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.infra.solutions.updates;

import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionVersion;
import com.facebook.business.cloudbridge.infra.solutions.updates.SolutionVersions;
import com.facebook.business.cloudbridge.infra.solutions.updates.SolutionVersionsResolver;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u00a6@\u00a2\u0006\u0002\u0010\u0007J\u0016\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u00a6@\u00a2\u0006\u0002\u0010\u0007J\u001c\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u00a6@\u00a2\u0006\u0002\u0010\u0007J\u0018\u0010\n\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u00a6@\u00a2\u0006\u0002\u0010\u0007J\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0006H\u00a6@\u00a2\u0006\u0002\u0010\u0007J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0006H\u0096@\u00a2\u0006\u0002\u0010\u0007\u00a8\u0006\u000f"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/updates/SolutionVersionsResolver;", "", "getAvailableVersions", "", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionVersion;", "solution", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolution;", "(Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolution;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCurrentVersion", "getInstalledVersions", "getPendingUpdateVersion", "getVersions", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/SolutionVersions;", "hasPendingUpdateVersion", "", "signals.cloudbridge.v2.services.infra-solutions-api.jar-java17"})
public interface SolutionVersionsResolver {
    @Nullable
    public Object getCurrentVersion(@NotNull BuiltinSolution var1, @NotNull Continuation<? super BuiltinSolutionVersion> var2);

    @Nullable
    public Object getAvailableVersions(@NotNull BuiltinSolution var1, @NotNull Continuation<? super List<BuiltinSolutionVersion>> var2);

    @Nullable
    public Object getPendingUpdateVersion(@NotNull BuiltinSolution var1, @NotNull Continuation<? super BuiltinSolutionVersion> var2);

    @Nullable
    public Object hasPendingUpdateVersion(@NotNull BuiltinSolution var1, @NotNull Continuation<? super Boolean> var2);

    @Nullable
    public Object getInstalledVersions(@NotNull BuiltinSolution var1, @NotNull Continuation<? super List<BuiltinSolutionVersion>> var2);

    @Nullable
    public Object getVersions(@NotNull BuiltinSolution var1, @NotNull Continuation<? super SolutionVersions> var2);

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public static final class DefaultImpls {
        /*
         * Unable to fully structure code
         */
        @Nullable
        public static Object hasPendingUpdateVersion(@NotNull SolutionVersionsResolver var0, @NotNull BuiltinSolution var1_1, @NotNull Continuation<? super Boolean> $completion) {
            if (!($completion instanceof hasPendingUpdateVersion.1)) ** GOTO lbl-1000
            var4_3 = $completion;
            if ((var4_3.label & -2147483648) != 0) {
                var4_3.label -= -2147483648;
            } else lbl-1000:
            // 2 sources

            {
                $continuation = new ContinuationImpl($completion){
                    /* synthetic */ Object result;
                    int label;

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return DefaultImpls.hasPendingUpdateVersion(null, null, (Continuation<? super Boolean>)((Continuation)this));
                    }
                };
            }
            $result = $continuation.result;
            var5_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    $continuation.label = 1;
                    v0 = $this.getPendingUpdateVersion((BuiltinSolution)solution, (Continuation<? super BuiltinSolutionVersion>)$continuation);
                    if (v0 == var5_5) {
                        return var5_5;
                    }
                    ** GOTO lbl20
                }
                case 1: {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl20:
                    // 2 sources

                    return Boxing.boxBoolean((boolean)(v0 != null));
                }
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}

