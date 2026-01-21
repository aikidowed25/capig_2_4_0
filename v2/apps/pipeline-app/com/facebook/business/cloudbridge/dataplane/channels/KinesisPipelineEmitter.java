/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.ChannelBatchProcessorKt
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.dataplane.databag.DataBag
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.DataBagHttpRequestInfo
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.EventProcessingTimeInfoData
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.EventProcessingTimeInfoDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.HttpRequestInfoDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.InstanceIDDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.PixelIDDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.RequestIDDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.TenantIDDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.types.DataBagReader
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.types.DataBagWriter
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTime
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent$Companion
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent$UserData
 *  com.facebook.business.cloudbridge.service.eventbridge.data.extensions.ServerSideEventToDataBagExtensionsKt
 *  com.facebook.business.pipeline.api.PipelineEmitter
 *  com.facebook.business.pipeline.api.vos.PipelineDataRequestVO
 *  io.vertx.core.json.JsonObject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.Charsets
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.channels.SendChannel
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  software.amazon.awssdk.core.SdkBytes
 *  software.amazon.awssdk.services.kinesis.KinesisAsyncClient
 *  software.amazon.awssdk.services.kinesis.model.PutRecordsRequest
 *  software.amazon.awssdk.services.kinesis.model.PutRecordsRequest$Builder
 *  software.amazon.awssdk.services.kinesis.model.PutRecordsRequestEntry
 *  software.amazon.awssdk.services.kinesis.model.PutRecordsRequestEntry$Builder
 *  software.amazon.awssdk.services.kinesis.model.PutRecordsResponse
 *  software.amazon.awssdk.services.kinesis.model.PutRecordsResultEntry
 */
package com.facebook.business.cloudbridge.dataplane.channels;

import com.facebook.business.cloudbridge.commons.coroutine.ChannelBatchProcessorKt;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.dataplane.channels.KinesisPipelineEmitter;
import com.facebook.business.cloudbridge.dataplane.databag.DataBag;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.DataBagHttpRequestInfo;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.EventProcessingTimeInfoData;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.EventProcessingTimeInfoDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.HttpRequestInfoDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.InstanceIDDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.PixelIDDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.RequestIDDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.TenantIDDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.types.DataBagReader;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.types.DataBagWriter;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTime;
import com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent;
import com.facebook.business.cloudbridge.service.eventbridge.data.extensions.ServerSideEventToDataBagExtensionsKt;
import com.facebook.business.pipeline.api.PipelineEmitter;
import com.facebook.business.pipeline.api.vos.PipelineDataRequestVO;
import io.vertx.core.json.JsonObject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.SendChannel;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import software.amazon.awssdk.core.SdkBytes;
import software.amazon.awssdk.services.kinesis.KinesisAsyncClient;
import software.amazon.awssdk.services.kinesis.model.PutRecordsRequest;
import software.amazon.awssdk.services.kinesis.model.PutRecordsRequestEntry;
import software.amazon.awssdk.services.kinesis.model.PutRecordsResponse;
import software.amazon.awssdk.services.kinesis.model.PutRecordsResultEntry;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000bH\u0096@\u00a2\u0006\u0002\u0010\u000fJ\u001e\u0010\u0010\u001a\u00020\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0014\u001a\u00020\u0005H\u0002J\u0018\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000bH\u0002J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0017\u001a\u00020\u000bH\u0002R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001a"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/channels/KinesisPipelineEmitter;", "Lcom/facebook/business/pipeline/api/PipelineEmitter;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "streamName", "", "kinesisAsyncClient", "Lsoftware/amazon/awssdk/services/kinesis/KinesisAsyncClient;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Ljava/lang/String;Lsoftware/amazon/awssdk/services/kinesis/KinesisAsyncClient;)V", "batcher", "Lkotlinx/coroutines/channels/SendChannel;", "Lcom/facebook/business/pipeline/api/vos/PipelineDataRequestVO;", "emit", "", "event", "(Lcom/facebook/business/pipeline/api/vos/PipelineDataRequestVO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "publishToKinesis", "events", "", "Lcom/facebook/business/cloudbridge/dataplane/databag/DataBag;", "deliveryStreamName", "toDataBagForEachEvent", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent;", "request", "toDataBags", "Companion", "signals.cloudbridge.v2.apps.pipeline-app.jar-java17"})
@SourceDebugExtension(value={"SMAP\nKinesisPipelineEmitter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KinesisPipelineEmitter.kt\ncom/facebook/business/cloudbridge/dataplane/channels/KinesisPipelineEmitter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,111:1\n1557#2:112\n1628#2,3:113\n1557#2:116\n1628#2,3:117\n1863#2,2:120\n*S KotlinDebug\n*F\n+ 1 KinesisPipelineEmitter.kt\ncom/facebook/business/cloudbridge/dataplane/channels/KinesisPipelineEmitter\n*L\n54#1:112\n54#1:113,3\n85#1:116\n85#1:117,3\n96#1:120,2\n*E\n"})
public final class KinesisPipelineEmitter
implements PipelineEmitter {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final String streamName;
    @NotNull
    private final KinesisAsyncClient kinesisAsyncClient;
    @NotNull
    private final SendChannel<PipelineDataRequestVO> batcher;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);
    public static final int MAX_BATCH_SIZE = 500;
    private static final long BATCH_PUBLISH_PERIOD = 1000L;

    public KinesisPipelineEmitter(@NotNull CloudBridgeScopes scopes, @NotNull String streamName, @NotNull KinesisAsyncClient kinesisAsyncClient) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)streamName, (String)"streamName");
        Intrinsics.checkNotNullParameter((Object)kinesisAsyncClient, (String)"kinesisAsyncClient");
        this.streamName = streamName;
        this.kinesisAsyncClient = kinesisAsyncClient;
        String string = this.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"getSimpleName(...)");
        this.batcher = ChannelBatchProcessorKt.channelBatchProcessor((CoroutineScope)scopes.newScope(string), (int)500, (long)1000L, (Function2)((Function2)new Function2<List<? extends PipelineDataRequestVO>, Continuation<? super Unit>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ KinesisPipelineEmitter this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * WARNING - void declaration
             */
            public final Object invokeSuspend(Object object) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        void $this$flatMapTo$iv$iv;
                        void $this$flatMap$iv;
                        ResultKt.throwOnFailure((Object)object);
                        List it = (List)this.L$0;
                        Iterable iterable = it;
                        KinesisPipelineEmitter kinesisPipelineEmitter = this.this$0;
                        boolean $i$f$flatMap = false;
                        void var7_6 = $this$flatMap$iv;
                        Collection destination$iv$iv = new ArrayList<E>();
                        boolean $i$f$flatMapTo = false;
                        for (T element$iv$iv : $this$flatMapTo$iv$iv) {
                            PipelineDataRequestVO vo = (PipelineDataRequestVO)element$iv$iv;
                            boolean bl = false;
                            Iterable list$iv$iv = KinesisPipelineEmitter.access$toDataBags(kinesisPipelineEmitter, vo);
                            CollectionsKt.addAll((Collection)destination$iv$iv, (Iterable)list$iv$iv);
                        }
                        List dataBags = (List)destination$iv$iv;
                        KinesisPipelineEmitter.access$publishToKinesis(this.this$0, dataBags, KinesisPipelineEmitter.access$getStreamName$p(this.this$0));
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

            public final Object invoke(List<PipelineDataRequestVO> p1, Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @Nullable
    public Object emit(@NotNull PipelineDataRequestVO event, @NotNull Continuation<? super Unit> $completion) {
        Object object = this.batcher.send((Object)event, $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private final List<DataBag> toDataBags(PipelineDataRequestVO request) {
        void $this$mapTo$iv$iv;
        Iterable $this$map$iv = request.getEventList();
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void it;
            ServerSideEvent serverSideEvent = (ServerSideEvent)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add(this.toDataBagForEachEvent((ServerSideEvent)it, request));
        }
        return (List)destination$iv$iv;
    }

    private final DataBag toDataBagForEachEvent(ServerSideEvent event, PipelineDataRequestVO request) {
        DataBag dataBag;
        DataBag $this$toDataBagForEachEvent_u24lambda_u241 = dataBag = ServerSideEventToDataBagExtensionsKt.toDataBag((ServerSideEvent.Companion)ServerSideEvent.Companion, (ServerSideEvent)event);
        boolean bl = false;
        $this$toDataBagForEachEvent_u24lambda_u241.set((DataBagWriter)RequestIDDataBagItem.INSTANCE, (Object)request.getRequestId());
        $this$toDataBagForEachEvent_u24lambda_u241.set((DataBagWriter)PixelIDDataBagItem.INSTANCE, (Object)request.getSourceId());
        $this$toDataBagForEachEvent_u24lambda_u241.set((DataBagWriter)TenantIDDataBagItem.INSTANCE, (Object)request.getTenantId());
        $this$toDataBagForEachEvent_u24lambda_u241.set((DataBagWriter)InstanceIDDataBagItem.INSTANCE, (Object)request.getInstanceId());
        $this$toDataBagForEachEvent_u24lambda_u241.set((DataBagWriter)EventProcessingTimeInfoDataBagItem.INSTANCE, (Object)new EventProcessingTimeInfoData(new CloudbridgeMetricsTime(request.getEventProcessingTimeValue()), request.getEventProcessingTimeSource()));
        ServerSideEvent.UserData userData = event.getUserData();
        ServerSideEvent.UserData userData2 = event.getUserData();
        $this$toDataBagForEachEvent_u24lambda_u241.set((DataBagWriter)HttpRequestInfoDataBagItem.INSTANCE, (Object)new DataBagHttpRequestInfo(userData != null ? userData.getClientIpAddress() : null, userData2 != null ? userData2.getClientUserAgent() : null));
        return dataBag;
    }

    /*
     * WARNING - void declaration
     */
    private final void publishToKinesis(List<DataBag> events, String deliveryStreamName) {
        void $this$mapTo$iv$iv;
        void $this$map$iv;
        Iterable iterable = events;
        PutRecordsRequest.Builder builder = PutRecordsRequest.builder().streamName(deliveryStreamName);
        boolean $i$f$map = false;
        void var6_7 = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void event;
            DataBag dataBag = (DataBag)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            PutRecordsRequestEntry.Builder builder2 = PutRecordsRequestEntry.builder();
            String string = JsonObject.mapFrom((Object)event).encode();
            Intrinsics.checkNotNullExpressionValue((Object)string, (String)"encode(...)");
            byte[] byArray = string.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue((Object)byArray, (String)"getBytes(...)");
            collection.add((PutRecordsRequestEntry)builder2.data(SdkBytes.fromByteArray((byte[])byArray)).partitionKey((String)event.get((DataBagReader)RequestIDDataBagItem.INSTANCE)).build());
        }
        PutRecordsRequest putRecordBatchRequest = (PutRecordsRequest)builder.records((Collection)((List)destination$iv$iv)).build();
        try {
            PutRecordsResponse response = (PutRecordsResponse)this.kinesisAsyncClient.putRecords(putRecordBatchRequest).get();
            Object object = response;
            if (object != null && (object = object.records()) != null) {
                Iterable $this$forEach$iv = (Iterable)object;
                boolean $i$f$forEach = false;
                for (Object element$iv : $this$forEach$iv) {
                    PutRecordsResultEntry result = (PutRecordsResultEntry)element$iv;
                    boolean bl = false;
                    if (result.errorCode() != null) {
                        logger.error((Function0)new Function0<Object>(result){
                            final /* synthetic */ PutRecordsResultEntry $result;
                            {
                                this.$result = $result;
                                super(0);
                            }

                            public final Object invoke() {
                                return "Error put record. ErrorCode: " + this.$result.errorCode() + ", ErrorMessage: " + this.$result.errorMessage();
                            }
                        });
                        continue;
                    }
                    logger.trace((Function0)new Function0<Object>(result){
                        final /* synthetic */ PutRecordsResultEntry $result;
                        {
                            this.$result = $result;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Put record into shard " + this.$result.shardId();
                        }
                    });
                }
            }
        }
        catch (Exception e) {
            logger.error((Throwable)e, (Function0)new Function0<Object>(deliveryStreamName){
                final /* synthetic */ String $deliveryStreamName;
                {
                    this.$deliveryStreamName = $deliveryStreamName;
                    super(0);
                }

                public final Object invoke() {
                    return "Exception while sending data to Kinesis stream: " + this.$deliveryStreamName;
                }
            });
        }
    }

    public static final /* synthetic */ void access$publishToKinesis(KinesisPipelineEmitter $this, List events, String deliveryStreamName) {
        $this.publishToKinesis(events, deliveryStreamName);
    }

    public static final /* synthetic */ String access$getStreamName$p(KinesisPipelineEmitter $this) {
        return $this.streamName;
    }

    public static final /* synthetic */ List access$toDataBags(KinesisPipelineEmitter $this, PipelineDataRequestVO request) {
        return $this.toDataBags(request);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/channels/KinesisPipelineEmitter$Companion;", "", "()V", "BATCH_PUBLISH_PERIOD", "", "MAX_BATCH_SIZE", "", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.apps.pipeline-app.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

