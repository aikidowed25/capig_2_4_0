/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.infra.solutions.updates.AutomaticUpdateManager
 *  com.facebook.business.cloudbridge.infra.solutions.updates.SolutionUpdatePlan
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
package com.facebook.business.cloudbridge.hub.graphql.mutators;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.hub.graphql.data.subscription.AutomaticSubscriptionPlanDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.subscription.AutomaticSubscriptionPlanUpdateRequestDTO;
import com.facebook.business.cloudbridge.infra.solutions.updates.AutomaticUpdateManager;
import com.facebook.business.cloudbridge.infra.solutions.updates.SolutionUpdatePlan;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\bJ\u0018\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\f0\t0\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/mutators/AutomaticSubscriptionMutations;", "", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "automaticUpdateManager", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/AutomaticUpdateManager;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/infra/solutions/updates/AutomaticUpdateManager;)V", "enable", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lcom/facebook/business/cloudbridge/hub/graphql/data/subscription/AutomaticSubscriptionPlanDTO;", "enableBySolutionTypes", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class AutomaticSubscriptionMutations {
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final AutomaticUpdateManager automaticUpdateManager;

    @Inject
    public AutomaticSubscriptionMutations(@NotNull CloudBridgeScopes scopes, @NotNull AutomaticUpdateManager automaticUpdateManager) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)automaticUpdateManager, (String)"automaticUpdateManager");
        this.scopes = scopes;
        this.automaticUpdateManager = automaticUpdateManager;
    }

    @NotNull
    public final DataFetcher<CompletionStage<AutomaticSubscriptionPlanDTO>> enable() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super AutomaticSubscriptionPlanDTO>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ AutomaticSubscriptionMutations this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var6_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        env = (DataFetchingEnvironment)this.L$0;
                        v0 = env.getArgument("input");
                        Intrinsics.checkNotNull((Object)v0);
                        installPlanForSubscriptionUpdateRequestDTO = AutomaticSubscriptionPlanUpdateRequestDTO.Companion.from((Map)v0);
                        $i$a$-let-AutomaticSubscriptionMutations$enable$1$solutionUpdatePlan$1 = false;
                        solutionUpdatePlan = new SolutionUpdatePlan(installPlanForSubscriptionUpdateRequestDTO.getSolutionType(), installPlanForSubscriptionUpdateRequestDTO.isAutomatic());
                        this.label = 1;
                        v1 = AutomaticSubscriptionMutations.access$getAutomaticUpdateManager$p(this.this$0).setSolutionUpdatePlan(solutionUpdatePlan, (Continuation)this);
                        if (v1 == var6_2) {
                            return var6_2;
                        }
                        ** GOTO lbl21
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
                        v1 = $result;
lbl21:
                        // 2 sources

                        it = (SolutionUpdatePlan)v1;
                        $i$a$-let-AutomaticSubscriptionMutations$enable$1$1 = false;
                        return new AutomaticSubscriptionPlanDTO(it.getSolution(), it.isAutomatic());
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super AutomaticSubscriptionPlanDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @NotNull
    public final DataFetcher<CompletionStage<List<AutomaticSubscriptionPlanDTO>>> enableBySolutionTypes() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super List<? extends AutomaticSubscriptionPlanDTO>>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ AutomaticSubscriptionMutations this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var15_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        env = (DataFetchingEnvironment)this.L$0;
                        v0 = env.getArgument("input");
                        Intrinsics.checkNotNull((Object)v0);
                        typeInput = (List)v0;
                        $this$map$iv = typeInput;
                        $i$f$map = false;
                        var7_7 = $this$map$iv;
                        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                        $i$f$mapTo = false;
                        for (T item$iv$iv : $this$mapTo$iv$iv) {
                            var12_12 = (Map)item$iv$iv;
                            var14_14 = destination$iv$iv;
                            $i$a$-map-AutomaticSubscriptionMutations$enableBySolutionTypes$1$solutionUpdatePlans$1 = false;
                            var14_14.add(AutomaticSubscriptionPlanUpdateRequestDTO.Companion.from((Map<String, ? extends Object>)it));
                        }
                        $this$map$iv = (List)destination$iv$iv;
                        $i$f$map = false;
                        $this$mapTo$iv$iv = $this$map$iv;
                        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                        $i$f$mapTo = false;
                        for (T item$iv$iv : $this$mapTo$iv$iv) {
                            it = (AutomaticSubscriptionPlanUpdateRequestDTO)item$iv$iv;
                            var14_14 = destination$iv$iv;
                            $i$a$-map-AutomaticSubscriptionMutations$enableBySolutionTypes$1$solutionUpdatePlans$2 = false;
                            var14_14.add(new SolutionUpdatePlan(installPlanForSubscriptionUpdateRequestDTO.getSolutionType(), installPlanForSubscriptionUpdateRequestDTO.isAutomatic()));
                        }
                        solutionUpdatePlans = (List)destination$iv$iv;
                        this.label = 1;
                        v1 = AutomaticSubscriptionMutations.access$getAutomaticUpdateManager$p(this.this$0).setSolutionUpdatePlans(solutionUpdatePlans, (Continuation)this);
                        if (v1 == var15_2) {
                            return var15_2;
                        }
                        ** GOTO lbl43
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
                        v1 = $result;
lbl43:
                        // 2 sources

                        $this$map$iv = (Iterable)v1;
                        $i$f$map = false;
                        $this$mapTo$iv$iv = $this$map$iv;
                        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                        $i$f$mapTo = false;
                        for (T item$iv$iv : $this$mapTo$iv$iv) {
                            installPlanForSubscriptionUpdateRequestDTO = (SolutionUpdatePlan)item$iv$iv;
                            var14_14 = destination$iv$iv;
                            $i$a$-map-AutomaticSubscriptionMutations$enableBySolutionTypes$1$1 = false;
                            var14_14.add(new AutomaticSubscriptionPlanDTO(solutionUpdatePlan.getSolution(), solutionUpdatePlan.isAutomatic()));
                        }
                        return (List)destination$iv$iv;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super List<AutomaticSubscriptionPlanDTO>> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    public static final /* synthetic */ AutomaticUpdateManager access$getAutomaticUpdateManager$p(AutomaticSubscriptionMutations $this) {
        return $this.automaticUpdateManager;
    }
}

