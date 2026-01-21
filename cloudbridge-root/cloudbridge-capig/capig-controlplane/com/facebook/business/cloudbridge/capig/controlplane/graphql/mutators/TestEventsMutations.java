/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.commons.web.error.BadRequestSGException
 *  com.facebook.business.cloudbridge.testEvent.TestEventService
 *  com.facebook.business.cloudbridge.testEvent.TestEventService$DefaultImpls
 *  com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt
 *  graphql.schema.DataFetcher
 *  graphql.schema.DataFetchingEnvironment
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.TestEventsMutations;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.commons.web.error.BadRequestSGException;
import com.facebook.business.cloudbridge.testEvent.TestEventService;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\bJ\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/mutators/TestEventsMutations;", "", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "testEventService", "Lcom/facebook/business/cloudbridge/testEvent/TestEventService;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/testEvent/TestEventService;)V", "startTestSessionHandler", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "", "terminateTestSessionHandler", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class TestEventsMutations {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final TestEventService testEventService;
    @NotNull
    public static final String INPUT_DATASET_ID = "datasetId";
    @NotNull
    public static final String INPUT_SESSION_CODE = "sessionCode";
    @NotNull
    public static final String INPUT_ENABLE_FOR_SECONDS = "enableForSeconds";
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public TestEventsMutations(@NotNull CloudBridgeScopes scopes, @NotNull TestEventService testEventService) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)testEventService, (String)"testEventService");
        this.scopes = scopes;
        this.testEventService = testEventService;
    }

    @NotNull
    public final DataFetcher<CompletionStage<Boolean>> startTestSessionHandler() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super Boolean>, Object>(this, null){
            Object L$1;
            Object L$2;
            Object L$3;
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ TestEventsMutations this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var7_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        env = (DataFetchingEnvironment)this.L$0;
                        tenantId = (String)env.getGraphQlContext().get((Object)"tenantId");
                        v0 = env.getArgument("datasetId");
                        Intrinsics.checkNotNull((Object)v0);
                        datasetId = (String)v0;
                        v1 = env.getArgument("sessionCode");
                        Intrinsics.checkNotNull((Object)v1);
                        sessionCode = (String)v1;
                        enableForSeconds = (Integer)env.getArgument("enableForSeconds");
                        v2 = TestEventsMutations.access$getTestEventService$p(this.this$0);
                        Intrinsics.checkNotNull((Object)tenantId);
                        this.L$0 = tenantId;
                        this.L$1 = datasetId;
                        this.L$2 = sessionCode;
                        this.L$3 = enableForSeconds;
                        this.label = 1;
                        v3 = v2.isSessionActive(tenantId, datasetId, sessionCode, (Continuation)this);
                        ** if (v3 != var7_2) goto lbl26
lbl25:
                        // 1 sources

                        return var7_2;
lbl26:
                        // 1 sources

                        ** GOTO lbl36
                    }
                    case 1: {
                        enableForSeconds = (Integer)this.L$3;
                        sessionCode = (String)this.L$2;
                        datasetId = (String)this.L$1;
                        tenantId = (String)this.L$0;
                        try {
                            ResultKt.throwOnFailure((Object)$result);
                            v3 = $result;
lbl36:
                            // 2 sources

                            if (((Boolean)v3).booleanValue() && enableForSeconds == null) {
                                TestEventsMutations.access$getLogger$cp().warn((Function0)new Function0<Object>(sessionCode){
                                    final /* synthetic */ String $sessionCode;
                                    {
                                        this.$sessionCode = $sessionCode;
                                        super(0);
                                    }

                                    public final Object invoke() {
                                        return "Test session with session code " + this.$sessionCode + " already started.";
                                    }
                                });
                                throw new BadRequestSGException("Test session with session code " + sessionCode + " already started.", null, 2, null);
                            }
                            if (enableForSeconds != null) {
                                v4 = TestEventsMutations.access$getTestEventService$p(this.this$0);
                                Intrinsics.checkNotNull((Object)tenantId);
                                v4.startOrExtendSession(tenantId, datasetId, sessionCode, (long)enableForSeconds.intValue());
                            } else {
                                v5 = TestEventsMutations.access$getTestEventService$p(this.this$0);
                                Intrinsics.checkNotNull((Object)tenantId);
                                TestEventService.DefaultImpls.startOrExtendSession$default((TestEventService)v5, (String)tenantId, (String)datasetId, (String)sessionCode, (long)0L, (int)8, null);
                            }
                            return Boxing.boxBoolean((boolean)true);
                        }
                        catch (Exception e) {
                            TestEventsMutations.access$getLogger$cp().error((Throwable)e, (Function0)new Function0<Object>(e){
                                final /* synthetic */ Exception $e;
                                {
                                    this.$e = $e;
                                    super(0);
                                }

                                public final Object invoke() {
                                    return "Failed to start the test session\uff0c error message: " + this.$e.getMessage();
                                }
                            });
                            throw new BadRequestSGException("Failed to start test event session.", null, 2, null);
                        }
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super Boolean> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @NotNull
    public final DataFetcher<CompletionStage<Boolean>> terminateTestSessionHandler() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super Boolean>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ TestEventsMutations this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            public final Object invokeSuspend(Object object) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)object);
                        DataFetchingEnvironment env = (DataFetchingEnvironment)this.L$0;
                        String tenantId = (String)env.getGraphQlContext().get((Object)"tenantId");
                        Object object2 = env.getArgument("datasetId");
                        Intrinsics.checkNotNull((Object)object2);
                        String datasetId = (String)object2;
                        TestEventService testEventService = TestEventsMutations.access$getTestEventService$p(this.this$0);
                        Intrinsics.checkNotNull((Object)tenantId);
                        testEventService.terminateSession(tenantId, datasetId);
                        return Boxing.boxBoolean((boolean)true);
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super Boolean> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    public static final /* synthetic */ TestEventService access$getTestEventService$p(TestEventsMutations $this) {
        return $this.testEventService;
    }

    public static final /* synthetic */ KLogger access$getLogger$cp() {
        return logger;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/mutators/TestEventsMutations$Companion;", "", "()V", "INPUT_DATASET_ID", "", "INPUT_ENABLE_FOR_SECONDS", "INPUT_SESSION_CODE", "logger", "Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

