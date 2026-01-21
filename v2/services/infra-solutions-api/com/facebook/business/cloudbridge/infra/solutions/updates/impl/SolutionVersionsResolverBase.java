/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.collections.ArraysKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.comparisons.ComparisonsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.infra.solutions.updates.impl;

import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionType;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionVersion;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionsManager;
import com.facebook.business.cloudbridge.infra.solutions.SemanticVersion;
import com.facebook.business.cloudbridge.infra.solutions.updates.SolutionVersionUpdate;
import com.facebook.business.cloudbridge.infra.solutions.updates.SolutionVersions;
import com.facebook.business.cloudbridge.infra.solutions.updates.SolutionVersionsResolver;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.SolutionVersionsResolverBase;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\u000bJ\u001c\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\r2\u0006\u0010\t\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\u000bJ\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0010"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/SolutionVersionsResolverBase;", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/SolutionVersionsResolver;", "builtinSolutionsManager", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionsManager;", "(Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionsManager;)V", "getBuiltinSolutionsManager", "()Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionsManager;", "getCurrentVersion", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionVersion;", "solution", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolution;", "(Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolution;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getInstalledVersions", "", "getVersions", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/SolutionVersions;", "signals.cloudbridge.v2.services.infra-solutions-api.jar-java17"})
@SourceDebugExtension(value={"SMAP\nSolutionVersionsResolverBase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SolutionVersionsResolverBase.kt\ncom/facebook/business/cloudbridge/infra/solutions/updates/impl/SolutionVersionsResolverBase\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,81:1\n1062#2:82\n1567#2:88\n1598#2,4:89\n37#3,2:83\n37#3,2:85\n37#3,2:93\n6560#4:87\n*S KotlinDebug\n*F\n+ 1 SolutionVersionsResolverBase.kt\ncom/facebook/business/cloudbridge/infra/solutions/updates/impl/SolutionVersionsResolverBase\n*L\n27#1:82\n68#1:88\n68#1:89,4\n41#1:83,2\n48#1:85,2\n77#1:93,2\n65#1:87\n*E\n"})
public abstract class SolutionVersionsResolverBase
implements SolutionVersionsResolver {
    @NotNull
    private final BuiltinSolutionsManager builtinSolutionsManager;

    public SolutionVersionsResolverBase(@NotNull BuiltinSolutionsManager builtinSolutionsManager) {
        Intrinsics.checkNotNullParameter((Object)builtinSolutionsManager, (String)"builtinSolutionsManager");
        this.builtinSolutionsManager = builtinSolutionsManager;
    }

    @NotNull
    public final BuiltinSolutionsManager getBuiltinSolutionsManager() {
        return this.builtinSolutionsManager;
    }

    @Override
    @Nullable
    public Object getCurrentVersion(@NotNull BuiltinSolution solution, @NotNull Continuation<? super BuiltinSolutionVersion> $completion) {
        return this.builtinSolutionsManager.getSolutionCurrentVersion(solution, $completion);
    }

    @Override
    @Nullable
    public Object getInstalledVersions(@NotNull BuiltinSolution solution, @NotNull Continuation<? super List<BuiltinSolutionVersion>> $completion) {
        return SolutionVersionsResolverBase.getInstalledVersions$suspendImpl(this, solution, $completion);
    }

    /*
     * Unable to fully structure code
     */
    static /* synthetic */ Object getInstalledVersions$suspendImpl(SolutionVersionsResolverBase var0, BuiltinSolution var1_1, Continuation<? super List<BuiltinSolutionVersion>> $completion) {
        if (!($completion instanceof getInstalledVersions.1)) ** GOTO lbl-1000
        var6_3 = $completion;
        if ((var6_3.label & -2147483648) != 0) {
            var6_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(var0, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ SolutionVersionsResolverBase this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return SolutionVersionsResolverBase.getInstalledVersions$suspendImpl(this.this$0, null, (Continuation<? super List<BuiltinSolutionVersion>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var7_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = $this.builtinSolutionsManager.getSolutionVersionHistory((BuiltinSolution)solution, (Continuation<? super List<BuiltinSolutionVersion>>)$continuation);
                if (v0 == var7_5) {
                    return var7_5;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                $this$sortedByDescending$iv = (Iterable)v0;
                $i$f$sortedByDescending = false;
                return CollectionsKt.sortedWith((Iterable)$this$sortedByDescending$iv, (Comparator)new Comparator(){

                    public final int compare(T a, T b) {
                        BuiltinSolutionVersion solutionVersion = (BuiltinSolutionVersion)b;
                        boolean bl = false;
                        Instant instant = solutionVersion.getInstalledTime();
                        if (instant == null) {
                            instant = Instant.now();
                        }
                        solutionVersion = (BuiltinSolutionVersion)a;
                        Comparable comparable = instant;
                        bl = false;
                        Instant instant2 = solutionVersion.getInstalledTime();
                        if (instant2 == null) {
                            instant2 = Instant.now();
                        }
                        return ComparisonsKt.compareValues((Comparable)comparable, (Comparable)instant2);
                    }
                });
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override
    @Nullable
    public Object getVersions(@NotNull BuiltinSolution solution, @NotNull Continuation<? super SolutionVersions> $completion) {
        return SolutionVersionsResolverBase.getVersions$suspendImpl(this, solution, $completion);
    }

    /*
     * Unable to fully structure code
     */
    static /* synthetic */ Object getVersions$suspendImpl(SolutionVersionsResolverBase var0, BuiltinSolution var1_1, Continuation<? super SolutionVersions> $completion) {
        if (!($completion instanceof getVersions.1)) ** GOTO lbl-1000
        var25_3 = $completion;
        if ((var25_3.label & -2147483648) != 0) {
            var25_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(var0, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                Object L$6;
                Object L$7;
                /* synthetic */ Object result;
                final /* synthetic */ SolutionVersionsResolverBase this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return SolutionVersionsResolverBase.getVersions$suspendImpl(this.this$0, null, (Continuation<? super SolutionVersions>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var33_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = $this;
                $continuation.L$1 = solution;
                $continuation.label = 1;
                v0 = $this.getCurrentVersion(solution, (Continuation<? super BuiltinSolutionVersion>)$continuation);
                if (v0 == var33_5) {
                    return var33_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                solution = (BuiltinSolution)$continuation.L$1;
                $this = (SolutionVersionsResolverBase)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                currentRunningVersion = (BuiltinSolutionVersion)v0;
                $continuation.L$0 = $this;
                $continuation.L$1 = solution;
                $continuation.L$2 = currentRunningVersion;
                $continuation.label = 2;
                v1 = $this.getInstalledVersions(solution, (Continuation<? super List<BuiltinSolutionVersion>>)$continuation);
                if (v1 == var33_5) {
                    return var33_5;
                }
                ** GOTO lbl39
            }
            case 2: {
                currentRunningVersion = (BuiltinSolutionVersion)$continuation.L$2;
                solution = (BuiltinSolution)$continuation.L$1;
                $this = (SolutionVersionsResolverBase)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl39:
                // 2 sources

                $this$toTypedArray$iv = (Collection)v1;
                $i$f$toTypedArray = false;
                thisCollection$iv = $this$toTypedArray$iv;
                installedVersions = thisCollection$iv.toArray(new BuiltinSolutionVersion[0]);
                var20_11 = currentRunningVersion;
                var19_12 = solution.getHumanReadableName();
                var18_13 = solution.getSolutionType();
                var17_14 = "SolutionVersions/" + solution.getSolutionType();
                $continuation.L$0 = $this;
                $continuation.L$1 = solution;
                $continuation.L$2 = currentRunningVersion;
                $continuation.L$3 = installedVersions;
                $continuation.L$4 = var17_14;
                $continuation.L$5 = var18_13;
                $continuation.L$6 = var19_12;
                $continuation.L$7 = var20_11;
                $continuation.label = 3;
                v2 = $this.getAvailableVersions(solution, (Continuation<? super List<BuiltinSolutionVersion>>)$continuation);
                if (v2 == var33_5) {
                    return var33_5;
                }
                ** GOTO lbl71
            }
            case 3: {
                var20_11 = (BuiltinSolutionVersion)$continuation.L$7;
                var19_12 = (String)$continuation.L$6;
                var18_13 = (BuiltinSolutionType)$continuation.L$5;
                var17_14 = (String)$continuation.L$4;
                installedVersions = (BuiltinSolutionVersion[])$continuation.L$3;
                currentRunningVersion = (BuiltinSolutionVersion)$continuation.L$2;
                solution = (BuiltinSolution)$continuation.L$1;
                $this = (SolutionVersionsResolverBase)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl71:
                // 2 sources

                var21_15 = v2;
                $this$toTypedArray$iv = (Collection)var21_15;
                $i$f$toTypedArray = false;
                thisCollection$iv = $this$toTypedArray$iv;
                var21_15 = thisCollection$iv.toArray(new BuiltinSolutionVersion[0]);
                $continuation.L$0 = currentRunningVersion;
                $continuation.L$1 = installedVersions;
                $continuation.L$2 = var17_14;
                $continuation.L$3 = var18_13;
                $continuation.L$4 = var19_12;
                $continuation.L$5 = var20_11;
                $continuation.L$6 = var21_15;
                $continuation.L$7 = null;
                $continuation.label = 4;
                v3 = $this.getPendingUpdateVersion(solution, (Continuation<? super BuiltinSolutionVersion>)$continuation);
                if (v3 == var33_5) {
                    return var33_5;
                }
                ** GOTO lbl99
            }
            case 4: {
                var21_15 = (BuiltinSolutionVersion[])$continuation.L$6;
                var20_11 = (BuiltinSolutionVersion)$continuation.L$5;
                var19_12 = (String)$continuation.L$4;
                var18_13 = (BuiltinSolutionType)$continuation.L$3;
                var17_14 = (String)$continuation.L$2;
                installedVersions = (BuiltinSolutionVersion[])$continuation.L$1;
                currentRunningVersion = (BuiltinSolutionVersion)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl99:
                // 2 sources

                var22_16 = v3;
                v4 = var17_14;
                v5 = var18_13;
                v6 = var19_12;
                v7 = var20_11;
                v8 = var21_15;
                v9 = (BuiltinSolutionVersion)var22_16;
                if (v9 != null) {
                    thisCollection$iv = v9;
                    var21_15 = v8;
                    var20_11 = v7;
                    var19_12 = v6;
                    var18_13 = v5;
                    var17_14 = v4;
                    $i$a$-let-SolutionVersionsResolverBase$getVersions$2 = false;
                    var22_16 = new SolutionVersionUpdate(SolutionVersionUpdate.Status.PENDING, solutionVersion.getId(), (BuiltinSolutionVersion)var3_6, (BuiltinSolutionVersion)solutionVersion, solutionVersion.getInstalledTime(), null, null, 96, null);
                    v4 = var17_14;
                    v5 = var18_13;
                    v6 = var19_12;
                    v7 = var20_11;
                    v8 = var21_15;
                    v10 = var22_16;
                } else {
                    v10 = null;
                }
                $this$sortedByDescending$iv = installedVersions;
                $i$f$sortedByDescending = false;
                $this$mapIndexed$iv = ArraysKt.sortedWith((Object[])$this$sortedByDescending$iv, (Comparator)new Comparator(){

                    public final int compare(T a, T b) {
                        BuiltinSolutionVersion solutionVersion = (BuiltinSolutionVersion)b;
                        boolean bl = false;
                        Comparable comparable = SemanticVersion.Companion.parse(solutionVersion.getVersionNumber());
                        solutionVersion = (BuiltinSolutionVersion)a;
                        Comparable comparable2 = comparable;
                        bl = false;
                        return ComparisonsKt.compareValues((Comparable)comparable2, (Comparable)SemanticVersion.Companion.parse(solutionVersion.getVersionNumber()));
                    }
                });
                var22_16 = v10;
                var21_15 = v8;
                var20_11 = v7;
                var19_12 = v6;
                var18_13 = v5;
                var17_14 = v4;
                $i$f$mapIndexed = false;
                solutionVersion = $this$mapIndexed$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$mapIndexed$iv, (int)10));
                $i$f$mapIndexedTo = false;
                index$iv$iv = 0;
                for (T item$iv$iv : $this$mapIndexedTo$iv$iv) {
                    if ((var13_23 = index$iv$iv++) < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    var14_24 = (BuiltinSolutionVersion)item$iv$iv;
                    var15_25 = var13_23;
                    var23_27 = destination$iv$iv;
                    $i$a$-mapIndexed-SolutionVersionsResolverBase$getVersions$4 = false;
                    v11 = solutionVersion.getId();
                    v12 = (BuiltinSolutionVersion)ArraysKt.getOrNull((Object[])installedVersions, (int)(index + true));
                    if (v12 == null) {
                        v12 = solutionVersion;
                    }
                    var23_27.add(new SolutionVersionUpdate(SolutionVersionUpdate.Status.SUCCEEDED, v11, v12, (BuiltinSolutionVersion)solutionVersion, solutionVersion.getInstalledTime(), null, null, 96, null));
                }
                var23_27 = (List)destination$iv$iv;
                $this$toTypedArray$iv = var23_27;
                $i$f$toTypedArray = false;
                thisCollection$iv = $this$toTypedArray$iv;
                var26_28 = thisCollection$iv.toArray(new SolutionVersionUpdate[0]);
                var27_29 = var22_16;
                var28_30 = var21_15;
                var29_31 = var20_11;
                var30_32 = var19_12;
                var31_33 = var18_13;
                var32_34 = var17_14;
                return new SolutionVersions((String)var32_34, var31_33, var30_32, var29_31, var28_30, (SolutionVersionUpdate)var27_29, var26_28);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override
    @Nullable
    public Object hasPendingUpdateVersion(@NotNull BuiltinSolution solution, @NotNull Continuation<? super Boolean> $completion) {
        return SolutionVersionsResolver.DefaultImpls.hasPendingUpdateVersion(this, solution, $completion);
    }
}

