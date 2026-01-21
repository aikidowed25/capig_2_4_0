/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionVersion
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionsManager
 *  com.facebook.business.cloudbridge.infra.solutions.updates.SolutionVersionUpdate
 *  com.facebook.business.cloudbridge.infra.solutions.updates.SolutionVersionUpdate$Status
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
package com.facebook.business.cloudbridge.infra.solutions.updates.impl.gcp;

import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionVersion;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionsManager;
import com.facebook.business.cloudbridge.infra.solutions.updates.SolutionVersionUpdate;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.SolutionVersionsResolverBase;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.UpdateVersion;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.VersionResolver;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.gcp.GCPSolutionVersionsResolver;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.gcp.UpdateRunner;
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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u001c\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\rH\u0096@\u00a2\u0006\u0002\u0010\u000eJ\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rH\u0096@\u00a2\u0006\u0002\u0010\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/gcp/GCPSolutionVersionsResolver;", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/SolutionVersionsResolverBase;", "versionResolver", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/VersionResolver;", "gcpUpdateRunner", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/gcp/UpdateRunner;", "builtinSolutionsManager", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionsManager;", "(Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/VersionResolver;Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/gcp/UpdateRunner;Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionsManager;)V", "getAvailableVersions", "", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionVersion;", "solution", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolution;", "(Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolution;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPendingUpdateVersion", "signals.cloudbridge.v2.libs.infra-solutions.jar-java17"})
@SourceDebugExtension(value={"SMAP\nGCPSolutionVersionsResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GCPSolutionVersionsResolver.kt\ncom/facebook/business/cloudbridge/infra/solutions/updates/impl/gcp/GCPSolutionVersionsResolver\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,40:1\n1557#2:41\n1628#2,3:42\n295#2,2:45\n*S KotlinDebug\n*F\n+ 1 GCPSolutionVersionsResolver.kt\ncom/facebook/business/cloudbridge/infra/solutions/updates/impl/gcp/GCPSolutionVersionsResolver\n*L\n22#1:41\n22#1:42,3\n34#1:45,2\n*E\n"})
public final class GCPSolutionVersionsResolver
extends SolutionVersionsResolverBase {
    @NotNull
    private final VersionResolver versionResolver;
    @NotNull
    private final UpdateRunner gcpUpdateRunner;

    @Inject
    public GCPSolutionVersionsResolver(@NotNull VersionResolver versionResolver, @NotNull UpdateRunner gcpUpdateRunner, @NotNull BuiltinSolutionsManager builtinSolutionsManager) {
        Intrinsics.checkNotNullParameter((Object)versionResolver, (String)"versionResolver");
        Intrinsics.checkNotNullParameter((Object)gcpUpdateRunner, (String)"gcpUpdateRunner");
        Intrinsics.checkNotNullParameter((Object)builtinSolutionsManager, (String)"builtinSolutionsManager");
        super(builtinSolutionsManager);
        this.versionResolver = versionResolver;
        this.gcpUpdateRunner = gcpUpdateRunner;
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
                final /* synthetic */ GCPSolutionVersionsResolver this$0;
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
                this = (GCPSolutionVersionsResolver)$continuation.L$0;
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
                    $i$a$-map-GCPSolutionVersionsResolver$getAvailableVersions$2 = false;
                    var13_16.add(new BuiltinSolutionVersion(solution.getSolutionType(), updateVersion.getVersion(), null, null, null, 28, null));
                }
                return (List)destination$iv$iv;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object getPendingUpdateVersion(@NotNull BuiltinSolution var1_1, @NotNull Continuation<? super BuiltinSolutionVersion> $completion) {
        if (!($completion instanceof getPendingUpdateVersion.1)) ** GOTO lbl-1000
        var11_3 = $completion;
        if ((var11_3.label & -2147483648) != 0) {
            var11_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ GCPSolutionVersionsResolver this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getPendingUpdateVersion(null, (Continuation<? super BuiltinSolutionVersion>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var12_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.gcpUpdateRunner.getUpdates((BuiltinSolution)solution, (Continuation<? super List<SolutionVersionUpdate>>)$continuation);
                if (v0 == var12_5) {
                    return var12_5;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                $this$firstOrNull$iv = (Iterable)v0;
                $i$f$firstOrNull = false;
                for (T element$iv : $this$firstOrNull$iv) {
                    solutionVersionUpdate = (SolutionVersionUpdate)element$iv;
                    $i$a$-firstOrNull-GCPSolutionVersionsResolver$getPendingUpdateVersion$2 = false;
                    if (!(solutionVersionUpdate.getStatus() == SolutionVersionUpdate.Status.PENDING)) continue;
                    v1 = element$iv;
                    ** GOTO lbl29
                }
                v1 = null;
lbl29:
                // 2 sources

                var3_12 = v1;
                return var3_12 != null ? var3_12.getTargetVersion() : null;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

