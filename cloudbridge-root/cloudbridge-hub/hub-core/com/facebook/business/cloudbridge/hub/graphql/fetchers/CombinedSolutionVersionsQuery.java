/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionsManager
 *  com.facebook.business.cloudbridge.infra.solutions.updates.SolutionVersions
 *  com.facebook.business.cloudbridge.infra.solutions.updates.SolutionVersionsResolver
 *  com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt
 *  graphql.schema.DataFetcher
 *  graphql.schema.DataFetchingEnvironment
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.hub.graphql.data.SolutionVersionsDTO;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionsManager;
import com.facebook.business.cloudbridge.infra.solutions.updates.SolutionVersions;
import com.facebook.business.cloudbridge.infra.solutions.updates.SolutionVersionsResolver;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0018\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000b0\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/CombinedSolutionVersionsQuery;", "", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "builtinSolutionsManager", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionsManager;", "solutionVersionsResolver", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/SolutionVersionsResolver;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionsManager;Lcom/facebook/business/cloudbridge/infra/solutions/updates/SolutionVersionsResolver;)V", "get", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "", "Lcom/facebook/business/cloudbridge/hub/graphql/data/SolutionVersionsDTO;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class CombinedSolutionVersionsQuery {
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final BuiltinSolutionsManager builtinSolutionsManager;
    @NotNull
    private final SolutionVersionsResolver solutionVersionsResolver;

    @Inject
    public CombinedSolutionVersionsQuery(@NotNull CloudBridgeScopes scopes, @NotNull BuiltinSolutionsManager builtinSolutionsManager, @NotNull SolutionVersionsResolver solutionVersionsResolver) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)builtinSolutionsManager, (String)"builtinSolutionsManager");
        Intrinsics.checkNotNullParameter((Object)solutionVersionsResolver, (String)"solutionVersionsResolver");
        this.scopes = scopes;
        this.builtinSolutionsManager = builtinSolutionsManager;
        this.solutionVersionsResolver = solutionVersionsResolver;
    }

    @NotNull
    public final DataFetcher<CompletionStage<List<SolutionVersionsDTO>>> get() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super List<? extends SolutionVersionsDTO>>, Object>(this, null){
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            int I$0;
            int I$1;
            int label;
            final /* synthetic */ CombinedSolutionVersionsQuery this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object invokeSuspend(Object var1_1) {
                var15_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        $this$filter$iv = BuiltinSolution.values();
                        var4_4 = this.this$0;
                        $i$f$filter = false;
                        var6_6 = $this$filter$iv;
                        destination$iv$iv = new ArrayList<E>();
                        $i$f$filterTo = false;
                        var9_9 = 0;
                        var10_11 = $this$filterTo$iv$iv /* !! */ .length;
lbl13:
                        // 2 sources

                        while (var9_9 < var10_11) {
                            solution = element$iv$iv = $this$filterTo$iv$iv /* !! */ [var9_9];
                            $i$a$-filter-CombinedSolutionVersionsQuery$get$1$result$1 = false;
                            this.L$0 = var4_4;
                            this.L$1 = $this$filterTo$iv$iv /* !! */ ;
                            this.L$2 = destination$iv$iv;
                            this.L$3 = element$iv$iv;
                            this.I$0 = var9_9;
                            this.I$1 = var10_11;
                            this.label = 1;
                            v0 = CombinedSolutionVersionsQuery.access$getBuiltinSolutionsManager$p(var4_4).isSolutionInstalled(solution, (Continuation)this);
                            if (v0 == var15_2) {
                                return var15_2;
                            }
                            ** GOTO lbl40
                        }
                        break;
                    }
                    case 1: {
                        $i$f$filter = false;
                        $i$f$filterTo = false;
                        $i$a$-filter-CombinedSolutionVersionsQuery$get$1$result$1 = false;
                        var10_11 = this.I$1;
                        var9_9 = this.I$0;
                        element$iv$iv = (BuiltinSolution)this.L$3;
                        destination$iv$iv = (Collection)this.L$2;
                        $this$filterTo$iv$iv /* !! */  = (BuiltinSolution[])this.L$1;
                        var4_4 = (CombinedSolutionVersionsQuery)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl40:
                        // 2 sources

                        if (((Boolean)v0).booleanValue()) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                        ++var9_9;
                        ** GOTO lbl13
                    }
                }
                $this$map$iv = (List)destination$iv$iv;
                var4_4 = this.this$0;
                $i$f$map = false;
                $this$filterTo$iv$iv /* !! */  = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                var9_10 = $this$mapTo$iv$iv.iterator();
lbl52:
                // 2 sources

                while (var9_10.hasNext()) {
                    item$iv$iv = var9_10.next();
                    element$iv$iv = (BuiltinSolution)item$iv$iv;
                    var14_19 = destination$iv$iv;
                    $i$a$-map-CombinedSolutionVersionsQuery$get$1$result$2 = false;
                    var13_18 = SolutionVersionsDTO.Companion;
                    this.L$0 = var4_4;
                    this.L$1 = destination$iv$iv;
                    this.L$2 = var9_10;
                    this.L$3 = var13_18;
                    this.L$4 = var14_19;
                    this.label = 2;
                    v1 = CombinedSolutionVersionsQuery.access$getSolutionVersionsResolver$p(var4_4).getVersions((BuiltinSolution)solution, (Continuation)this);
                    if (v1 == var15_2) {
                        return var15_2;
                    }
                    ** GOTO lbl81
                }
                {
                    break;
                    case 2: {
                        $i$f$map = false;
                        $i$f$mapTo = false;
                        $i$a$-map-CombinedSolutionVersionsQuery$get$1$result$2 = false;
                        var14_19 = (Collection)this.L$4;
                        var13_18 = (SolutionVersionsDTO.Companion)this.L$3;
                        var9_10 = (Iterator<T>)this.L$2;
                        destination$iv$iv = (Collection)this.L$1;
                        var4_4 = (CombinedSolutionVersionsQuery)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v1 = $result;
lbl81:
                        // 2 sources

                        var14_19.add(var13_18.fromSolutionVersions((SolutionVersions)v1));
                        ** GOTO lbl52
                    }
                }
                result = (List)destination$iv$iv;
                return result;
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super List<SolutionVersionsDTO>> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    public static final /* synthetic */ BuiltinSolutionsManager access$getBuiltinSolutionsManager$p(CombinedSolutionVersionsQuery $this) {
        return $this.builtinSolutionsManager;
    }

    public static final /* synthetic */ SolutionVersionsResolver access$getSolutionVersionsResolver$p(CombinedSolutionVersionsQuery $this) {
        return $this.solutionVersionsResolver;
    }
}

