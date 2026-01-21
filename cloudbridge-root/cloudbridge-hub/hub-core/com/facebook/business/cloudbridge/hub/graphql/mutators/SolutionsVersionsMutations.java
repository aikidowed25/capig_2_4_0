/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionType
 *  com.facebook.business.cloudbridge.infra.solutions.updates.SolutionUpdates
 *  com.facebook.business.cloudbridge.infra.solutions.updates.SolutionUpdates$Result
 *  com.facebook.business.cloudbridge.infra.solutions.updates.SolutionVersions
 *  com.facebook.business.cloudbridge.infra.solutions.updates.SolutionVersionsResolver
 *  com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt
 *  graphql.schema.DataFetcher
 *  graphql.schema.DataFetchingEnvironment
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.hub.graphql.mutators;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.hub.graphql.data.SolutionVersionsDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.updates.StartSolutionUpdateFailedDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.updates.StartSolutionUpdatePayloadDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.updates.StartSolutionUpdateSuccessfulDTO;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionType;
import com.facebook.business.cloudbridge.infra.solutions.updates.SolutionUpdates;
import com.facebook.business.cloudbridge.infra.solutions.updates.SolutionVersions;
import com.facebook.business.cloudbridge.infra.solutions.updates.SolutionVersionsResolver;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import java.util.Map;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/mutators/SolutionsVersionsMutations;", "", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "solutionUpdates", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/SolutionUpdates;", "solutionVersionsResolver", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/SolutionVersionsResolver;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/infra/solutions/updates/SolutionUpdates;Lcom/facebook/business/cloudbridge/infra/solutions/updates/SolutionVersionsResolver;)V", "startSolutionUpdate", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lcom/facebook/business/cloudbridge/hub/graphql/data/updates/StartSolutionUpdatePayloadDTO;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class SolutionsVersionsMutations {
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final SolutionUpdates solutionUpdates;
    @NotNull
    private final SolutionVersionsResolver solutionVersionsResolver;

    @Inject
    public SolutionsVersionsMutations(@NotNull CloudBridgeScopes scopes, @NotNull SolutionUpdates solutionUpdates, @NotNull SolutionVersionsResolver solutionVersionsResolver) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)solutionUpdates, (String)"solutionUpdates");
        Intrinsics.checkNotNullParameter((Object)solutionVersionsResolver, (String)"solutionVersionsResolver");
        this.scopes = scopes;
        this.solutionUpdates = solutionUpdates;
        this.solutionVersionsResolver = solutionVersionsResolver;
    }

    @NotNull
    public final DataFetcher<CompletionStage<StartSolutionUpdatePayloadDTO>> startSolutionUpdate() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super StartSolutionUpdatePayloadDTO>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ SolutionsVersionsMutations this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var12_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        env = (DataFetchingEnvironment)this.L$0;
                        v0 = env.getArgument("input");
                        Intrinsics.checkNotNull((Object)v0);
                        inputAsMap = (Map)v0;
                        v1 = inputAsMap.get("solutionType");
                        Intrinsics.checkNotNull(v1, (String)"null cannot be cast to non-null type kotlin.String");
                        solutionTypeString = (String)v1;
                        var6_6 = inputAsMap.get("targetVersionId");
                        Intrinsics.checkNotNull(var6_6, (String)"null cannot be cast to non-null type kotlin.String");
                        targetVersionId = (String)var6_6;
                        targetVersionNumber = StringsKt.substringAfter$default((String)targetVersionId, (char)'/', null, (int)2, null);
                        v2 = BuiltinSolutionType.Companion.from(solutionTypeString);
                        if (v2 == null) {
                            return new StartSolutionUpdateFailedDTO("Unknown solution type " + solutionTypeString);
                        }
                        solutionType = v2;
                        solution = BuiltinSolution.Companion.fromSolutionType(solutionType);
                        this.L$0 = solution;
                        this.label = 1;
                        v3 = SolutionsVersionsMutations.access$getSolutionUpdates$p(this.this$0).update(solution, targetVersionNumber, (Continuation)this);
                        if (v3 == var12_2) {
                            return var12_2;
                        }
                        ** GOTO lbl31
                    }
                    case 1: {
                        solution = (BuiltinSolution)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v3 = $result;
lbl31:
                        // 2 sources

                        if (!(updateResult = (SolutionUpdates.Result)v3).getResult()) break;
                        var10_11 = SolutionVersionsDTO.Companion;
                        this.L$0 = var10_11;
                        this.label = 2;
                        v4 = SolutionsVersionsMutations.access$getSolutionVersionsResolver$p(this.this$0).getVersions(solution, (Continuation)this);
                        if (v4 == var12_2) {
                            return var12_2;
                        }
                        ** GOTO lbl43
                    }
                    case 2: {
                        var10_11 = (SolutionVersionsDTO.Companion)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v4 = $result;
lbl43:
                        // 2 sources

                        var11_12 = var10_11.fromSolutionVersions((SolutionVersions)v4);
                        return new StartSolutionUpdateSuccessfulDTO(var11_12);
                    }
                }
                v5 = updateResult.getReason();
                if (v5 == null) {
                    v5 = "Could not start update.";
                }
                return new StartSolutionUpdateFailedDTO(v5);
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super StartSolutionUpdatePayloadDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    public static final /* synthetic */ SolutionUpdates access$getSolutionUpdates$p(SolutionsVersionsMutations $this) {
        return $this.solutionUpdates;
    }

    public static final /* synthetic */ SolutionVersionsResolver access$getSolutionVersionsResolver$p(SolutionsVersionsMutations $this) {
        return $this.solutionVersionsResolver;
    }
}

