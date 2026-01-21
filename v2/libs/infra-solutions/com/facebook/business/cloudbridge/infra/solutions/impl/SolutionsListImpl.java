/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionVersion
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionsManager
 *  com.facebook.business.cloudbridge.infra.solutions.SemanticVersion
 *  com.facebook.business.cloudbridge.infra.solutions.SolutionsList
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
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
package com.facebook.business.cloudbridge.infra.solutions.impl;

import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionVersion;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionsManager;
import com.facebook.business.cloudbridge.infra.solutions.SemanticVersion;
import com.facebook.business.cloudbridge.infra.solutions.SolutionsList;
import com.facebook.business.cloudbridge.infra.solutions.impl.SolutionsListImpl;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\nB\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0096@\u00a2\u0006\u0002\u0010\bJ\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0096@\u00a2\u0006\u0002\u0010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/impl/SolutionsListImpl;", "Lcom/facebook/business/cloudbridge/infra/solutions/SolutionsList;", "builtinSolutionsManager", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionsManager;", "(Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionsManager;)V", "getInstalledSolutions", "", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolution;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getInstalledSolutionsSortedByVersion", "SolutionWithVersion", "signals.cloudbridge.v2.libs.infra-solutions.jar-java17"})
@SourceDebugExtension(value={"SMAP\nSolutionsListImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SolutionsListImpl.kt\ncom/facebook/business/cloudbridge/infra/solutions/impl/SolutionsListImpl\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,43:1\n3829#2:44\n4344#2,2:45\n3829#2:47\n4344#2,2:48\n1557#3:50\n1628#3,3:51\n1053#3:54\n1557#3:55\n1628#3,3:56\n*S KotlinDebug\n*F\n+ 1 SolutionsListImpl.kt\ncom/facebook/business/cloudbridge/infra/solutions/impl/SolutionsListImpl\n*L\n20#1:44\n20#1:45,2\n28#1:47\n28#1:48,2\n31#1:50\n31#1:51,3\n39#1:54\n40#1:55\n40#1:56,3\n*E\n"})
public final class SolutionsListImpl
implements SolutionsList {
    @NotNull
    private final BuiltinSolutionsManager builtinSolutionsManager;

    @Inject
    public SolutionsListImpl(@NotNull BuiltinSolutionsManager builtinSolutionsManager) {
        Intrinsics.checkNotNullParameter((Object)builtinSolutionsManager, (String)"builtinSolutionsManager");
        this.builtinSolutionsManager = builtinSolutionsManager;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object getInstalledSolutions(@NotNull Continuation<? super List<? extends BuiltinSolution>> $completion) {
        if (!($completion instanceof getInstalledSolutions.1)) ** GOTO lbl-1000
        var13_2 = $completion;
        if ((var13_2.label & -2147483648) != 0) {
            var13_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                int I$0;
                int I$1;
                /* synthetic */ Object result;
                final /* synthetic */ SolutionsListImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getInstalledSolutions((Continuation<? super List<? extends BuiltinSolution>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var14_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $this$filter$iv = BuiltinSolution.values();
                $i$f$filter = false;
                var4_7 = $this$filter$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$filterTo = false;
                var7_10 = 0;
                var8_11 = $this$filterTo$iv$iv.length;
lbl19:
                // 2 sources

                while (var7_10 < var8_11) {
                    builtinSolution = element$iv$iv = $this$filterTo$iv$iv[var7_10];
                    $i$a$-filter-SolutionsListImpl$getInstalledSolutions$2 = false;
                    $continuation.L$0 = this;
                    $continuation.L$1 = $this$filterTo$iv$iv;
                    $continuation.L$2 = destination$iv$iv;
                    $continuation.L$3 = element$iv$iv;
                    $continuation.I$0 = var7_10;
                    $continuation.I$1 = var8_11;
                    $continuation.label = 1;
                    v0 = this.builtinSolutionsManager.isSolutionInstalled(builtinSolution, (Continuation)$continuation);
                    if (v0 == var14_4) {
                        return var14_4;
                    }
                    ** GOTO lbl46
                }
                break;
            }
            case 1: {
                $i$f$filter = false;
                $i$f$filterTo = false;
                $i$a$-filter-SolutionsListImpl$getInstalledSolutions$2 = false;
                var8_11 = $continuation.I$1;
                var7_10 = $continuation.I$0;
                element$iv$iv = (BuiltinSolution)$continuation.L$3;
                destination$iv$iv = (Collection)$continuation.L$2;
                $this$filterTo$iv$iv = (BuiltinSolution[])$continuation.L$1;
                this = (SolutionsListImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl46:
                // 2 sources

                if (((Boolean)v0).booleanValue()) {
                    destination$iv$iv.add(element$iv$iv);
                }
                ++var7_10;
                ** GOTO lbl19
            }
        }
        return (List)destination$iv$iv;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Nullable
    public Object getInstalledSolutionsSortedByVersion(@NotNull Continuation<? super List<? extends BuiltinSolution>> $completion) {
        if (!($completion instanceof getInstalledSolutionsSortedByVersion.1)) ** GOTO lbl-1000
        var15_2 = $completion;
        if ((var15_2.label & -2147483648) != 0) {
            var15_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                int I$0;
                int I$1;
                /* synthetic */ Object result;
                final /* synthetic */ SolutionsListImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getInstalledSolutionsSortedByVersion((Continuation<? super List<? extends BuiltinSolution>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var18_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $this$filter$iv = BuiltinSolution.values();
                $i$f$filter = false;
                var5_7 = $this$filter$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$filterTo = false;
                var8_10 = 0;
                var9_12 = $this$filterTo$iv$iv /* !! */ .length;
lbl19:
                // 2 sources

                while (var8_10 < var9_12) {
                    builtinSolution = element$iv$iv = $this$filterTo$iv$iv /* !! */ [var8_10];
                    $i$a$-filter-SolutionsListImpl$getInstalledSolutionsSortedByVersion$versionedSolutionsList$1 = false;
                    $continuation.L$0 = this;
                    $continuation.L$1 = $this$filterTo$iv$iv /* !! */ ;
                    $continuation.L$2 = destination$iv$iv;
                    $continuation.L$3 = element$iv$iv;
                    $continuation.I$0 = var8_10;
                    $continuation.I$1 = var9_12;
                    $continuation.label = 1;
                    v0 = this.builtinSolutionsManager.isSolutionInstalled(builtinSolution, (Continuation)$continuation);
                    if (v0 == var18_4) {
                        return var18_4;
                    }
                    ** GOTO lbl46
                }
                break;
            }
            case 1: {
                $i$f$filter = false;
                $i$f$filterTo = false;
                $i$a$-filter-SolutionsListImpl$getInstalledSolutionsSortedByVersion$versionedSolutionsList$1 = false;
                var9_12 = $continuation.I$1;
                var8_10 = $continuation.I$0;
                element$iv$iv = (BuiltinSolution)$continuation.L$3;
                destination$iv$iv = (Collection)$continuation.L$2;
                $this$filterTo$iv$iv /* !! */  = (BuiltinSolution[])$continuation.L$1;
                this = (SolutionsListImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl46:
                // 2 sources

                if (((Boolean)v0).booleanValue()) {
                    destination$iv$iv.add(element$iv$iv);
                }
                ++var8_10;
                ** GOTO lbl19
            }
        }
        $this$map$iv = (List)destination$iv$iv;
        $i$f$map = false;
        $this$filterTo$iv$iv /* !! */  = $this$map$iv;
        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        $i$f$mapTo = false;
        var8_11 = $this$mapTo$iv$iv.iterator();
lbl57:
        // 2 sources

        while (var8_11.hasNext()) {
            item$iv$iv = var8_11.next();
            element$iv$iv = (BuiltinSolution)item$iv$iv;
            var13_22 = destination$iv$iv;
            $i$a$-map-SolutionsListImpl$getInstalledSolutionsSortedByVersion$versionedSolutionsList$2 = false;
            var12_21 = builtinSolution;
            $continuation.L$0 = this;
            $continuation.L$1 = destination$iv$iv;
            $continuation.L$2 = var8_11;
            $continuation.L$3 = var12_21;
            $continuation.L$4 = var13_22;
            $continuation.label = 2;
            v1 = this.builtinSolutionsManager.getSolutionCurrentVersion((BuiltinSolution)builtinSolution, (Continuation)$continuation);
            if (v1 == var18_4) {
                return var18_4;
            }
            ** GOTO lbl85
        }
        {
            break;
            case 2: {
                $i$f$map = false;
                $i$f$mapTo = false;
                $i$a$-map-SolutionsListImpl$getInstalledSolutionsSortedByVersion$versionedSolutionsList$2 = false;
                var13_22 = (Collection)$continuation.L$4;
                var12_21 = (BuiltinSolution)$continuation.L$3;
                var8_11 = (Iterator<T>)$continuation.L$2;
                destination$iv$iv = (Collection)$continuation.L$1;
                this = (SolutionsListImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl85:
                // 2 sources

                var16_23 = ((BuiltinSolutionVersion)v1).getVersionNumber();
                var17_24 = var12_21;
                var13_22.add(new SolutionWithVersion(var17_24, var16_23));
                ** GOTO lbl57
            }
        }
        versionedSolutionsList = (List)destination$iv$iv;
        $this$sortedBy$iv = versionedSolutionsList;
        $i$f$sortedBy = false;
        $this$map$iv = CollectionsKt.sortedWith((Iterable)$this$sortedBy$iv, (Comparator)new Comparator(){

            public final int compare(T a, T b) {
                SolutionWithVersion it = (SolutionWithVersion)a;
                boolean bl = false;
                Comparable comparable = (Comparable)SemanticVersion.Companion.parse(it.getVersionNumber());
                it = (SolutionWithVersion)b;
                Comparable comparable2 = comparable;
                bl = false;
                return ComparisonsKt.compareValues((Comparable)comparable2, (Comparable)((Comparable)SemanticVersion.Companion.parse(it.getVersionNumber())));
            }
        });
        $i$f$map = false;
        $this$mapTo$iv$iv = $this$map$iv;
        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        $i$f$mapTo = false;
        for (T item$iv$iv : $this$mapTo$iv$iv) {
            builtinSolution = (SolutionWithVersion)item$iv$iv;
            var13_22 = destination$iv$iv;
            $i$a$-map-SolutionsListImpl$getInstalledSolutionsSortedByVersion$3 = false;
            var13_22.add(it.getBuiltinSolution());
        }
        return (List)destination$iv$iv;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/impl/SolutionsListImpl$SolutionWithVersion;", "", "builtinSolution", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolution;", "versionNumber", "", "(Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolution;Ljava/lang/String;)V", "getBuiltinSolution", "()Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolution;", "getVersionNumber", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.infra-solutions.jar-java17"})
    public static final class SolutionWithVersion {
        @NotNull
        private final BuiltinSolution builtinSolution;
        @NotNull
        private final String versionNumber;

        public SolutionWithVersion(@NotNull BuiltinSolution builtinSolution, @NotNull String versionNumber) {
            Intrinsics.checkNotNullParameter((Object)builtinSolution, (String)"builtinSolution");
            Intrinsics.checkNotNullParameter((Object)versionNumber, (String)"versionNumber");
            this.builtinSolution = builtinSolution;
            this.versionNumber = versionNumber;
        }

        @NotNull
        public final BuiltinSolution getBuiltinSolution() {
            return this.builtinSolution;
        }

        @NotNull
        public final String getVersionNumber() {
            return this.versionNumber;
        }

        @NotNull
        public final BuiltinSolution component1() {
            return this.builtinSolution;
        }

        @NotNull
        public final String component2() {
            return this.versionNumber;
        }

        @NotNull
        public final SolutionWithVersion copy(@NotNull BuiltinSolution builtinSolution, @NotNull String versionNumber) {
            Intrinsics.checkNotNullParameter((Object)builtinSolution, (String)"builtinSolution");
            Intrinsics.checkNotNullParameter((Object)versionNumber, (String)"versionNumber");
            return new SolutionWithVersion(builtinSolution, versionNumber);
        }

        public static /* synthetic */ SolutionWithVersion copy$default(SolutionWithVersion solutionWithVersion, BuiltinSolution builtinSolution, String string, int n, Object object) {
            if ((n & 1) != 0) {
                builtinSolution = solutionWithVersion.builtinSolution;
            }
            if ((n & 2) != 0) {
                string = solutionWithVersion.versionNumber;
            }
            return solutionWithVersion.copy(builtinSolution, string);
        }

        @NotNull
        public String toString() {
            return "SolutionWithVersion(builtinSolution=" + this.builtinSolution + ", versionNumber=" + this.versionNumber + ")";
        }

        public int hashCode() {
            int result = this.builtinSolution.hashCode();
            result = result * 31 + this.versionNumber.hashCode();
            return result;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SolutionWithVersion)) {
                return false;
            }
            SolutionWithVersion solutionWithVersion = (SolutionWithVersion)other;
            if (this.builtinSolution != solutionWithVersion.builtinSolution) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.versionNumber, (Object)solutionWithVersion.versionNumber);
        }
    }
}

