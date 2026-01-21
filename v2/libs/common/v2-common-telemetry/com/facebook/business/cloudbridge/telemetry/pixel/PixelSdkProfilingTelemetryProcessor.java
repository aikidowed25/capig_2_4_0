/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.ChannelBatchProcessorKt
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  io.vertx.core.buffer.Buffer
 *  io.vertx.core.json.Json
 *  io.vertx.core.json.JsonObject
 *  io.vertx.ext.web.client.HttpResponse
 *  javax.inject.Inject
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Ref$ObjectRef
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.channels.SendChannel
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.telemetry.pixel;

import com.facebook.business.cloudbridge.commons.activeTelemetry.TelemetryMessage;
import com.facebook.business.cloudbridge.commons.coroutine.ChannelBatchProcessorKt;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.telemetry.pixel.PixelSdkProfilingTelemetryProcessor;
import com.facebook.business.cloudbridge.telemetry.web.TelemetryPublisher;
import io.vertx.core.buffer.Buffer;
import io.vertx.core.json.Json;
import io.vertx.core.json.JsonObject;
import io.vertx.ext.web.client.HttpResponse;
import java.time.Clock;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.SendChannel;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Singleton
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\b\u0017\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u001c\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000fH\u0082@\u00a2\u0006\u0002\u0010\u0010J\u0016\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u000bH\u0086@\u00a2\u0006\u0002\u0010\u0013R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/cloudbridge/telemetry/pixel/PixelSdkProfilingTelemetryProcessor;", "", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "telemetryPublisher", "Lcom/facebook/business/cloudbridge/telemetry/web/TelemetryPublisher;", "clock", "Ljava/time/Clock;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/telemetry/web/TelemetryPublisher;Ljava/time/Clock;)V", "channelBatchProcessor", "Lkotlinx/coroutines/channels/SendChannel;", "Lio/vertx/core/json/JsonObject;", "processBatchData", "", "batch", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processData", "event", "(Lio/vertx/core/json/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.libs.common.v2-common-telemetry.jar-java17"})
@SourceDebugExtension(value={"SMAP\nPixelSdkProfilingTelemetryProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PixelSdkProfilingTelemetryProcessor.kt\ncom/facebook/business/cloudbridge/telemetry/pixel/PixelSdkProfilingTelemetryProcessor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,94:1\n1863#2,2:95\n*S KotlinDebug\n*F\n+ 1 PixelSdkProfilingTelemetryProcessor.kt\ncom/facebook/business/cloudbridge/telemetry/pixel/PixelSdkProfilingTelemetryProcessor\n*L\n46#1:95,2\n*E\n"})
public class PixelSdkProfilingTelemetryProcessor {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final TelemetryPublisher telemetryPublisher;
    @NotNull
    private final Clock clock;
    @NotNull
    private final SendChannel<JsonObject> channelBatchProcessor;
    public static final int MAX_BATCH_SIZE = 1000;
    public static final long BATCH_PUBLISH_PERIOD = 60000L;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public PixelSdkProfilingTelemetryProcessor(@NotNull CloudBridgeScopes scopes, @NotNull TelemetryPublisher telemetryPublisher, @NotNull Clock clock) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)telemetryPublisher, (String)"telemetryPublisher");
        Intrinsics.checkNotNullParameter((Object)clock, (String)"clock");
        this.telemetryPublisher = telemetryPublisher;
        this.clock = clock;
        this.channelBatchProcessor = ChannelBatchProcessorKt.channelBatchProcessor((CoroutineScope)scopes.newScope("PixelSdkProfilingTelemetryProcessor"), (int)1000, (long)60000L, (Function2)((Function2)new Function2<List<? extends JsonObject>, Continuation<? super Unit>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ PixelSdkProfilingTelemetryProcessor this$0;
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
                        it = (List)this.L$0;
                        var3_4 = this.this$0;
                        $this$invokeSuspend_u24lambda_u240 = var3_4;
                        $i$a$-runCatching-PixelSdkProfilingTelemetryProcessor$channelBatchProcessor$1$1 = false;
                        this.label = 1;
                        v0 = PixelSdkProfilingTelemetryProcessor.access$processBatchData((PixelSdkProfilingTelemetryProcessor)$this$invokeSuspend_u24lambda_u240, it, (Continuation)this);
                        ** if (v0 != var7_2) goto lbl16
lbl15:
                        // 1 sources

                        return var7_2;
lbl16:
                        // 1 sources

                        ** GOTO lbl23
                    }
                    case 1: {
                        $i$a$-runCatching-PixelSdkProfilingTelemetryProcessor$channelBatchProcessor$1$1 = false;
                        try {
                            ResultKt.throwOnFailure((Object)$result);
                            v0 = $result;
lbl23:
                            // 2 sources

                            var4_5 = Result.constructor-impl((Object)Unit.INSTANCE);
                        }
                        catch (Throwable $i$a$-runCatching-PixelSdkProfilingTelemetryProcessor$channelBatchProcessor$1$1) {
                            var4_5 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-PixelSdkProfilingTelemetryProcessor$channelBatchProcessor$1$1));
                        }
                        var3_4 = var4_5;
                        if (Result.isSuccess-impl((Object)var3_4)) {
                            (Unit)var3_4;
                            $i$a$-onSuccess-PixelSdkProfilingTelemetryProcessor$channelBatchProcessor$1$2 = false;
                            PixelSdkProfilingTelemetryProcessor.access$getLogger$cp().info((Function0)channelBatchProcessor.2.1.INSTANCE);
                        }
                        v1 = Result.exceptionOrNull-impl((Object)var3_4);
                        if (v1 != null) {
                            it = var4_5 = v1;
                            $i$a$-onFailure-PixelSdkProfilingTelemetryProcessor$channelBatchProcessor$1$3 = false;
                            PixelSdkProfilingTelemetryProcessor.access$getLogger$cp().error((Throwable)it, (Function0)channelBatchProcessor.3.1.INSTANCE);
                        }
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(List<? extends JsonObject> p1, Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    /*
     * Unable to fully structure code
     */
    private final Object processBatchData(List<? extends JsonObject> var1_1, Continuation<? super Unit> $completion) {
        if (!($completion instanceof processBatchData.1)) ** GOTO lbl-1000
        var15_3 = $completion;
        if ((var15_3.label & -2147483648) != 0) {
            var15_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ PixelSdkProfilingTelemetryProcessor this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return PixelSdkProfilingTelemetryProcessor.access$processBatchData(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var16_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                PixelSdkProfilingTelemetryProcessor.logger.info((Function0)processBatchData.2.INSTANCE);
                profileEventBatchPayload = new ArrayList<E>();
                errorEventBatchPayload = new ArrayList<E>();
                system_version = new Ref.ObjectRef();
                system_version.element = "";
                $this$forEach$iv = (Iterable)batch;
                $i$f$forEach = false;
                for (T element$iv : $this$forEach$iv) {
                    ob = (JsonObject)element$iv;
                    $i$a$-forEach-PixelSdkProfilingTelemetryProcessor$processBatchData$3 = false;
                    payload = ob.getString("payload");
                    payloadJson = new JsonObject(payload);
                    Intrinsics.checkNotNullExpressionValue((Object)ob.getString("system_version"), (String)"getString(...)");
                    system_version.element = system_version.element;
                    if (ob.getString("system").equals("BROWSER-SDK-PROFILE-EVENT")) {
                        v0 = Json.encode((Object)payloadJson);
                        Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"encode(...)");
                        profileEventBatchPayload.add(v0);
                        continue;
                    }
                    if (!ob.getString("system").equals("BROWSER-SDK-ERROR-EVENT")) continue;
                    v1 = Json.encode((Object)payloadJson);
                    Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"encode(...)");
                    errorEventBatchPayload.add(v1);
                }
                if (profileEventBatchPayload.size() <= 0) ** GOTO lbl62
                profileEventMessage = new TelemetryMessage<List>("BROWSER-SDK-PROFILE-EVENT", (String)system_version.element, String.valueOf(this.clock.instant().getEpochSecond()), "browser-sdk-profiling-event-payload-v1", CollectionsKt.emptyList(), profileEventBatchPayload);
                PixelSdkProfilingTelemetryProcessor.logger.info((Function0)processBatchData.4.INSTANCE);
                var7_12 = JsonObject.mapFrom(profileEventMessage);
                Intrinsics.checkNotNullExpressionValue((Object)var7_12, (String)"mapFrom(...)");
                $continuation.L$0 = this;
                $continuation.L$1 = errorEventBatchPayload;
                $continuation.L$2 = system_version;
                $continuation.label = 1;
                v2 = this.telemetryPublisher.publish(var7_12, (Continuation<? super HttpResponse<Buffer>>)$continuation);
                ** if (v2 != var16_5) goto lbl53
lbl52:
                // 1 sources

                return var16_5;
lbl53:
                // 1 sources

                ** GOTO lbl62
            }
            case 1: {
                system_version = (Ref.ObjectRef)$continuation.L$2;
                errorEventBatchPayload = (List)$continuation.L$1;
                this = (PixelSdkProfilingTelemetryProcessor)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl62:
                // 3 sources

                if (errorEventBatchPayload.size() <= 0) ** GOTO lbl83
                errorEventMessage = new TelemetryMessage<List>("BROWSER-SDK-ERROR-EVENT", (String)system_version.element, String.valueOf(this.clock.instant().getEpochSecond()), "browser-sdk-profiling-event-payload-v1", CollectionsKt.emptyList(), errorEventBatchPayload);
                PixelSdkProfilingTelemetryProcessor.logger.info((Function0)processBatchData.5.INSTANCE);
                var7_13 = JsonObject.mapFrom(errorEventMessage);
                Intrinsics.checkNotNullExpressionValue((Object)var7_13, (String)"mapFrom(...)");
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 2;
                v3 = this.telemetryPublisher.publish(var7_13, (Continuation<? super HttpResponse<Buffer>>)$continuation);
                ** if (v3 != var16_5) goto lbl74
lbl73:
                // 1 sources

                return var16_5;
lbl74:
                // 1 sources

                ** GOTO lbl83
            }
            case 2: {
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v3 = $result;
                }
                catch (Exception e) {
                    PixelSdkProfilingTelemetryProcessor.logger.error((Throwable)e, (Function0)processBatchData.6.INSTANCE);
                }
lbl83:
                // 4 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public final Object processData(@NotNull JsonObject event, @NotNull Continuation<? super Unit> $completion) {
        logger.info((Function0)new Function0<Object>(event){
            final /* synthetic */ JsonObject $event;
            {
                this.$event = $event;
                super(0);
            }

            public final Object invoke() {
                return "Process telemetry data :  " + this.$event;
            }
        });
        Object object = this.channelBatchProcessor.send((Object)event, $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ Object access$processBatchData(PixelSdkProfilingTelemetryProcessor $this, List batch, Continuation $completion) {
        return $this.processBatchData(batch, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ KLogger access$getLogger$cp() {
        return logger;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/telemetry/pixel/PixelSdkProfilingTelemetryProcessor$Companion;", "", "()V", "BATCH_PUBLISH_PERIOD", "", "MAX_BATCH_SIZE", "", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.libs.common.v2-common-telemetry.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

