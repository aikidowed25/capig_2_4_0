/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.EventMetaInfoData
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlagSet
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent
 *  com.facebook.business.cloudbridge.telemetry.pixel.PixelSdkProflingTelemetryPublisher
 *  com.facebook.business.pipeline.api.PreProcessingPipelineObserver
 *  com.facebook.business.pipeline.api.PreProcessingPipelineObserver$DefaultImpls
 *  com.facebook.business.pipeline.api.vos.PipelineDataRequestVO
 *  io.vertx.core.json.JsonObject
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.meta.business.cloudbridge.pipeline.observers;

import com.facebook.business.cloudbridge.dataplane.databag.accessors.EventMetaInfoData;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlagSet;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent;
import com.facebook.business.cloudbridge.telemetry.pixel.PixelSdkProflingTelemetryPublisher;
import com.facebook.business.pipeline.api.PreProcessingPipelineObserver;
import com.facebook.business.pipeline.api.vos.PipelineDataRequestVO;
import com.meta.business.cloudbridge.pipeline.observers.PixelSdkProfilingDataObserver;
import io.vertx.core.json.JsonObject;
import java.util.Iterator;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\u000bJ\u0016\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000eH\u0082@\u00a2\u0006\u0002\u0010\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0011"}, d2={"Lcom/meta/business/cloudbridge/pipeline/observers/PixelSdkProfilingDataObserver;", "Lcom/facebook/business/pipeline/api/PreProcessingPipelineObserver;", "telemetryPublisher", "Lcom/facebook/business/cloudbridge/telemetry/pixel/PixelSdkProflingTelemetryPublisher;", "flags", "Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;", "(Lcom/facebook/business/cloudbridge/telemetry/pixel/PixelSdkProflingTelemetryPublisher;Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;)V", "observe", "", "data", "Lcom/facebook/business/pipeline/api/vos/PipelineDataRequestVO;", "(Lcom/facebook/business/pipeline/api/vos/PipelineDataRequestVO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observeEvent", "event", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent;", "(Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.pipeline.observers.pipeline-observer.jar-java17"})
@SourceDebugExtension(value={"SMAP\nPixelSdkProfilingDataObserver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PixelSdkProfilingDataObserver.kt\ncom/meta/business/cloudbridge/pipeline/observers/PixelSdkProfilingDataObserver\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,48:1\n1863#2,2:49\n*S KotlinDebug\n*F\n+ 1 PixelSdkProfilingDataObserver.kt\ncom/meta/business/cloudbridge/pipeline/observers/PixelSdkProfilingDataObserver\n*L\n25#1:49,2\n*E\n"})
public final class PixelSdkProfilingDataObserver
implements PreProcessingPipelineObserver {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final PixelSdkProflingTelemetryPublisher telemetryPublisher;
    @NotNull
    private final CloudbridgeFlags flags;
    @NotNull
    public static final String SYSTEM = "BROWSER-SDK-PROFILE-EVENT";

    @Inject
    public PixelSdkProfilingDataObserver(@NotNull PixelSdkProflingTelemetryPublisher telemetryPublisher, @NotNull CloudbridgeFlags flags) {
        Intrinsics.checkNotNullParameter((Object)telemetryPublisher, (String)"telemetryPublisher");
        Intrinsics.checkNotNullParameter((Object)flags, (String)"flags");
        this.telemetryPublisher = telemetryPublisher;
        this.flags = flags;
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
                /* synthetic */ Object result;
                final /* synthetic */ PixelSdkProfilingDataObserver this$0;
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
                $continuation.L$0 = this;
                $continuation.L$1 = data;
                $continuation.label = 1;
                v0 = this.flags.get("SGWPixelProfiling", (Continuation)$continuation);
                if (v0 == var11_5) {
                    return var11_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                data = (PipelineDataRequestVO)$continuation.L$1;
                this = (PixelSdkProfilingDataObserver)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                if (Intrinsics.areEqual((Object)((CloudbridgeFlagSet)v0).getBool("isDisabled"), (Object)Boxing.boxBoolean((boolean)true))) {
                    return Unit.INSTANCE;
                }
                $this$forEach$iv = data.getEventList();
                $i$f$forEach = false;
                var5_8 = $this$forEach$iv.iterator();
lbl29:
                // 3 sources

                while (var5_8.hasNext()) {
                    element$iv = var5_8.next();
                    it = (ServerSideEvent)element$iv;
                    $i$a$-forEach-PixelSdkProfilingDataObserver$observe$2 = false;
                    $continuation.L$0 = this;
                    $continuation.L$1 = var5_8;
                    $continuation.label = 2;
                    v1 = this.observeEvent(it, (Continuation<? super Unit>)$continuation);
                    if (v1 != var11_5) continue;
                    return var11_5;
                }
                break;
            }
            case 2: {
                $i$f$forEach = false;
                $i$a$-forEach-PixelSdkProfilingDataObserver$observe$2 = false;
                var5_8 = (Iterator<T>)$continuation.L$1;
                this = (PixelSdkProfilingDataObserver)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
                ** GOTO lbl29
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final Object observeEvent(ServerSideEvent event, Continuation<? super Unit> $completion) {
        EventMetaInfoData eventMetaInfoData = event.getEventMetaInfoData();
        if (eventMetaInfoData != null && (eventMetaInfoData = eventMetaInfoData.getPixelSdkProfilingInfo()) != null) {
            JsonObject jsonObject;
            EventMetaInfoData pixelProfile = eventMetaInfoData;
            boolean bl = false;
            JsonObject $this$observeEvent_u24lambda_u242_u24lambda_u241 = jsonObject = new JsonObject();
            boolean bl2 = false;
            $this$observeEvent_u24lambda_u242_u24lambda_u241.put("js_execution_time", (Object)pixelProfile.getJsExecutionTime());
            $this$observeEvent_u24lambda_u242_u24lambda_u241.put("b_resource", (Object)pixelProfile.getBasicResource());
            $this$observeEvent_u24lambda_u242_u24lambda_u241.put("c_resource", (Object)pixelProfile.getConfigResource());
            $this$observeEvent_u24lambda_u242_u24lambda_u241.put("b_download_time", (Object)pixelProfile.getBasicDownloadTime());
            $this$observeEvent_u24lambda_u242_u24lambda_u241.put("b_transfer_size", (Object)pixelProfile.getBasicTransferSize());
            $this$observeEvent_u24lambda_u242_u24lambda_u241.put("b_decoded_size", (Object)pixelProfile.getBasicDecodedSize());
            $this$observeEvent_u24lambda_u242_u24lambda_u241.put("c_download_time", (Object)pixelProfile.getConfigDownloadTime());
            $this$observeEvent_u24lambda_u242_u24lambda_u241.put("c_transfer_size", (Object)pixelProfile.getConfigTransferSize());
            $this$observeEvent_u24lambda_u242_u24lambda_u241.put("c_decoded_size", (Object)pixelProfile.getConfigDecodedSize());
            JsonObject logJsonObject = jsonObject;
            Object object = this.telemetryPublisher.log(logJsonObject, SYSTEM, $completion);
            if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return object;
            }
        }
        return Unit.INSTANCE;
    }

    @Nullable
    public Object stop(@NotNull Continuation<? super Unit> $completion) {
        return PreProcessingPipelineObserver.DefaultImpls.stop((PreProcessingPipelineObserver)this, $completion);
    }

    public static final /* synthetic */ Object access$observeEvent(PixelSdkProfilingDataObserver $this, ServerSideEvent event, Continuation $completion) {
        return $this.observeEvent(event, (Continuation<? super Unit>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/meta/business/cloudbridge/pipeline/observers/PixelSdkProfilingDataObserver$Companion;", "", "()V", "SYSTEM", "", "signals.cloudbridge.v2.pipeline.observers.pipeline-observer.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

