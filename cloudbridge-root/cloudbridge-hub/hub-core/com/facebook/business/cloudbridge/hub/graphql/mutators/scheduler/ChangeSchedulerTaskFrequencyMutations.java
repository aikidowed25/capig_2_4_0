/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskService
 *  com.facebook.business.cloudbridge.scheduler.task.TaskFrequencyLevel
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
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.hub.graphql.mutators.scheduler;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.hub.graphql.data.scheduler.ChangeScheduledTaskFrequencyResultsDTO;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskService;
import com.facebook.business.cloudbridge.scheduler.task.TaskFrequencyLevel;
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
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/mutators/scheduler/ChangeSchedulerTaskFrequencyMutations;", "", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "schedulerTaskService", "Lcom/facebook/business/cloudbridge/scheduler/task/SchedulerTaskService;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/scheduler/task/SchedulerTaskService;)V", "changeTriggerFrequency", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lcom/facebook/business/cloudbridge/hub/graphql/data/scheduler/ChangeScheduledTaskFrequencyResultsDTO;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class ChangeSchedulerTaskFrequencyMutations {
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final SchedulerTaskService schedulerTaskService;

    @Inject
    public ChangeSchedulerTaskFrequencyMutations(@NotNull CloudBridgeScopes scopes, @NotNull SchedulerTaskService schedulerTaskService) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)schedulerTaskService, (String)"schedulerTaskService");
        this.scopes = scopes;
        this.schedulerTaskService = schedulerTaskService;
    }

    @NotNull
    public final DataFetcher<CompletionStage<ChangeScheduledTaskFrequencyResultsDTO>> changeTriggerFrequency() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super ChangeScheduledTaskFrequencyResultsDTO>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ ChangeSchedulerTaskFrequencyMutations this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object invokeSuspend(Object var1_1) {
                var8_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        env = (DataFetchingEnvironment)this.L$0;
                        v0 = env.getArgument("input");
                        Intrinsics.checkNotNull((Object)v0);
                        inputMap = (Map)v0;
                        v1 = inputMap.get("taskName");
                        Intrinsics.checkNotNull(v1, (String)"null cannot be cast to non-null type kotlin.String");
                        taskName = (String)v1;
                        v2 /* !! */  = inputMap.get("frequencyLevel");
                        if (v2 /* !! */  == null) ** GOTO lbl22
                        it = v2 /* !! */ ;
                        $i$a$-let-ChangeSchedulerTaskFrequencyMutations$changeTriggerFrequency$1$frequencyLevel$1 = false;
                        v3 = TaskFrequencyLevel.valueOf((String)((String)it));
                        v2 /* !! */  = v3;
                        if (v3 != null) ** GOTO lbl23
lbl22:
                        // 2 sources

                        v2 /* !! */  = TaskFrequencyLevel.NORMAL;
lbl23:
                        // 2 sources

                        frequencyLevel /* !! */  = v2 /* !! */ ;
                        this.label = 1;
                        v4 = ChangeSchedulerTaskFrequencyMutations.access$getSchedulerTaskService$p(this.this$0).setTaskFrequency(taskName, frequencyLevel /* !! */ , (Continuation)this);
                        ** if (v4 != var8_2) goto lbl28
lbl27:
                        // 1 sources

                        return var8_2;
lbl28:
                        // 1 sources

                        ** GOTO lbl34
                    }
                    case 1: {
                        try {
                            ResultKt.throwOnFailure((Object)$result);
                            v4 = $result;
lbl34:
                            // 2 sources

                            var3_4 = new ChangeScheduledTaskFrequencyResultsDTO(true, null, 2, null);
                        }
                        catch (Exception err) {
                            v5 = err.getMessage();
                            if (v5 == null) {
                                v5 = "Unknown error";
                            }
                            var3_4 = new ChangeScheduledTaskFrequencyResultsDTO(false, v5);
                        }
                        return var3_4;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super ChangeScheduledTaskFrequencyResultsDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    public static final /* synthetic */ SchedulerTaskService access$getSchedulerTaskService$p(ChangeSchedulerTaskFrequencyMutations $this) {
        return $this.schedulerTaskService;
    }
}

