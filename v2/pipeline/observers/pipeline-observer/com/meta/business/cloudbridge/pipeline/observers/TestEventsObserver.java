/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent
 *  com.facebook.business.cloudbridge.testEvent.TestEvent
 *  com.facebook.business.cloudbridge.testEvent.TestEventService
 *  com.facebook.business.pipeline.api.PreProcessingPipelineObserver
 *  com.facebook.business.pipeline.api.PreProcessingPipelineObserver$DefaultImpls
 *  com.facebook.business.pipeline.api.vos.PipelineDataRequestVO
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.meta.business.cloudbridge.pipeline.observers;

import com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent;
import com.facebook.business.cloudbridge.testEvent.TestEvent;
import com.facebook.business.cloudbridge.testEvent.TestEventService;
import com.facebook.business.pipeline.api.PreProcessingPipelineObserver;
import com.facebook.business.pipeline.api.vos.PipelineDataRequestVO;
import com.meta.business.cloudbridge.pipeline.observers.TestEventsObserver;
import java.time.Instant;
import java.util.Iterator;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\tJ&\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0082@\u00a2\u0006\u0002\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0011"}, d2={"Lcom/meta/business/cloudbridge/pipeline/observers/TestEventsObserver;", "Lcom/facebook/business/pipeline/api/PreProcessingPipelineObserver;", "testEventService", "Lcom/facebook/business/cloudbridge/testEvent/TestEventService;", "(Lcom/facebook/business/cloudbridge/testEvent/TestEventService;)V", "observe", "", "data", "Lcom/facebook/business/pipeline/api/vos/PipelineDataRequestVO;", "(Lcom/facebook/business/pipeline/api/vos/PipelineDataRequestVO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observeEvent", "tenantId", "", "dataSourceId", "event", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent;", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.pipeline.observers.pipeline-observer.jar-java17"})
@SourceDebugExtension(value={"SMAP\nTestEventsObserver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TestEventsObserver.kt\ncom/meta/business/cloudbridge/pipeline/observers/TestEventsObserver\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,38:1\n1863#2,2:39\n*S KotlinDebug\n*F\n+ 1 TestEventsObserver.kt\ncom/meta/business/cloudbridge/pipeline/observers/TestEventsObserver\n*L\n18#1:39,2\n*E\n"})
public final class TestEventsObserver
implements PreProcessingPipelineObserver {
    @NotNull
    private final TestEventService testEventService;

    @Inject
    public TestEventsObserver(@NotNull TestEventService testEventService) {
        Intrinsics.checkNotNullParameter((Object)testEventService, (String)"testEventService");
        this.testEventService = testEventService;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object observe(@NotNull PipelineDataRequestVO var1_1, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof observe.1)) ** GOTO lbl-1000
        var10_3 = $completion;
        if ((var10_3.label & -2147483648) != 0) {
            var10_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ TestEventsObserver this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.observe(null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var11_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $this$forEach$iv = data.getEventList();
                $i$f$forEach = false;
                var5_8 = $this$forEach$iv.iterator();
lbl15:
                // 3 sources

                while (var5_8.hasNext()) {
                    element$iv = var5_8.next();
                    it = (ServerSideEvent)element$iv;
                    $i$a$-forEach-TestEventsObserver$observe$2 = false;
                    $continuation.L$0 = this;
                    $continuation.L$1 = data;
                    $continuation.L$2 = var5_8;
                    $continuation.label = 1;
                    v0 = this.observeEvent(data.getTenantId(), data.getSourceId(), it, (Continuation<? super Unit>)$continuation);
                    if (v0 != var11_5) continue;
                    return var11_5;
                }
                break;
            }
            case 1: {
                $i$f$forEach = false;
                $i$a$-forEach-TestEventsObserver$observe$2 = false;
                var5_8 = (Iterator<T>)$continuation.L$2;
                data = (PipelineDataRequestVO)$continuation.L$1;
                this = (TestEventsObserver)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
                ** GOTO lbl15
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object observeEvent(String var1_1, String var2_2, ServerSideEvent var3_3, Continuation<? super Unit> $completion) {
        if (!($completion instanceof observeEvent.1)) ** GOTO lbl-1000
        var8_5 = $completion;
        if ((var8_5.label & -2147483648) != 0) {
            var8_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                /* synthetic */ Object result;
                final /* synthetic */ TestEventsObserver this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return TestEventsObserver.access$observeEvent(this.this$0, null, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var9_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = event.getTestEventCode();
                if (v0 == null) {
                    return Unit.INSTANCE;
                }
                testCode = v0;
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = dataSourceId;
                $continuation.L$3 = event;
                $continuation.L$4 = testCode;
                $continuation.label = 1;
                v1 = this.testEventService.isSessionActive(tenantId, dataSourceId, testCode, (Continuation)$continuation);
                if (v1 == var9_7) {
                    return var9_7;
                }
                ** GOTO lbl34
            }
            case 1: {
                testCode = (String)$continuation.L$4;
                event = (ServerSideEvent)$continuation.L$3;
                dataSourceId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (TestEventsObserver)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl34:
                // 2 sources

                if (!((Boolean)v1).booleanValue()) {
                    return Unit.INSTANCE;
                }
                v2 = event.getEventId();
                if (v2 == null) {
                    v2 = "";
                }
                if ((v3 = event.getEventName()) == null) {
                    v3 = "";
                }
                testEvent = new TestEvent(v2, v3, Instant.now().getEpochSecond());
                this.testEventService.putTestEvent(tenantId, dataSourceId, testCode, testEvent);
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public Object stop(@NotNull Continuation<? super Unit> $completion) {
        return PreProcessingPipelineObserver.DefaultImpls.stop((PreProcessingPipelineObserver)this, $completion);
    }

    public static final /* synthetic */ Object access$observeEvent(TestEventsObserver $this, String tenantId, String dataSourceId, ServerSideEvent event, Continuation $completion) {
        return $this.observeEvent(tenantId, dataSourceId, event, (Continuation<? super Unit>)$completion);
    }
}

