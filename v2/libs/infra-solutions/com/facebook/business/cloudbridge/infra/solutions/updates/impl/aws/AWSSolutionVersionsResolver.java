/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionVersion
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionsManager
 *  com.facebook.business.cloudbridge.infra.solutions.updates.impl.SolutionVersionsResolverBase
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.infra.solutions.updates.impl.aws;

import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionVersion;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionsManager;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.SolutionVersionsResolverBase;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.UpdateVersion;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.VersionResolver;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.aws.AWSSolutionVersionsResolver;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000bH\u0096@\u00a2\u0006\u0002\u0010\fJ\u0018\u0010\r\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bH\u0096@\u00a2\u0006\u0002\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/aws/AWSSolutionVersionsResolver;", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/SolutionVersionsResolverBase;", "versionResolver", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/VersionResolver;", "builtinSolutionsManager", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionsManager;", "(Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/VersionResolver;Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionsManager;)V", "getAvailableVersions", "", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionVersion;", "solution", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolution;", "(Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolution;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPendingUpdateVersion", "signals.cloudbridge.v2.libs.infra-solutions.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAWSSolutionVersionsResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AWSSolutionVersionsResolver.kt\ncom/facebook/business/cloudbridge/infra/solutions/updates/impl/aws/AWSSolutionVersionsResolver\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,32:1\n1557#2:33\n1628#2,3:34\n*S KotlinDebug\n*F\n+ 1 AWSSolutionVersionsResolver.kt\ncom/facebook/business/cloudbridge/infra/solutions/updates/impl/aws/AWSSolutionVersionsResolver\n*L\n20#1:33\n20#1:34,3\n*E\n"})
public final class AWSSolutionVersionsResolver
extends SolutionVersionsResolverBase {
    @NotNull
    private final VersionResolver versionResolver;

    @Inject
    public AWSSolutionVersionsResolver(@NotNull VersionResolver versionResolver, @NotNull BuiltinSolutionsManager builtinSolutionsManager) {
        Intrinsics.checkNotNullParameter((Object)versionResolver, (String)"versionResolver");
        Intrinsics.checkNotNullParameter((Object)builtinSolutionsManager, (String)"builtinSolutionsManager");
        super(builtinSolutionsManager);
        this.versionResolver = versionResolver;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object getAvailableVersions(@NotNull BuiltinSolution var1_1, @NotNull Continuation<? super List<BuiltinSolutionVersion>> $completion) {
        if (!($completion instanceof getAvailableVersions.1)) ** GOTO lbl-1000
        var15_3 = $completion;
        if ((var15_3.label & -2147483648) != 0) {
            var15_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ AWSSolutionVersionsResolver this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getAvailableVersions(null, (Continuation<? super List<BuiltinSolutionVersion>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var16_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = solution;
                $continuation.label = 1;
                v0 = this.getBuiltinSolutionsManager().getSolutionCurrentVersion(solution, (Continuation)$continuation);
                if (v0 == var16_5) {
                    return var16_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                solution = (BuiltinSolution)$continuation.L$1;
                this = (AWSSolutionVersionsResolver)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                currentVersion = (BuiltinSolutionVersion)v0;
                $continuation.L$0 = solution;
                $continuation.L$1 = null;
                $continuation.label = 2;
                v1 = VersionResolver.getUpdateVersion$default(this.versionResolver, solution, currentVersion.getVersionNumber(), false, (Continuation)$continuation, 4, null);
                if (v1 == var16_5) {
                    return var16_5;
                }
                ** GOTO lbl36
            }
            case 2: {
                solution = (BuiltinSolution)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl36:
                // 2 sources

                $this$map$iv = (Iterable)v1;
                $i$f$map = false;
                var6_9 = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                for (T item$iv$iv : $this$mapTo$iv$iv) {
                    var11_14 = (UpdateVersion)item$iv$iv;
                    var13_16 = destination$iv$iv;
                    $i$a$-map-AWSSolutionVersionsResolver$getAvailableVersions$2 = false;
                    var13_16.add(new BuiltinSolutionVersion(solution.getSolutionType(), updateVersion.getVersion(), null, null, null, 28, null));
                }
                return (List)destination$iv$iv;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public Object getPendingUpdateVersion(@NotNull BuiltinSolution solution, @NotNull Continuation<? super BuiltinSolutionVersion> $completion) {
        return null;
    }
}

