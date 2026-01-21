/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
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
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent$Companion
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent$UserData
 *  com.facebook.business.cloudbridge.service.eventbridge.data.extensions.ServerSideEventFromDataBagExtensionKt
 *  com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors.TextHasher
 *  com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors.UserDataFieldProcessor
 *  com.facebook.business.pipeline.api.vos.PipelineDataRequestVO
 *  io.vertx.core.json.JsonObject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  software.amazon.kinesis.exceptions.InvalidStateException
 *  software.amazon.kinesis.exceptions.ShutdownException
 *  software.amazon.kinesis.lifecycle.events.InitializationInput
 *  software.amazon.kinesis.lifecycle.events.LeaseLostInput
 *  software.amazon.kinesis.lifecycle.events.ProcessRecordsInput
 *  software.amazon.kinesis.lifecycle.events.ShardEndedInput
 *  software.amazon.kinesis.lifecycle.events.ShutdownRequestedInput
 *  software.amazon.kinesis.processor.ShardRecordProcessor
 *  software.amazon.kinesis.retrieval.KinesisClientRecord
 */
package com.facebook.business.cloudbridge.dataplane.channels;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.dataplane.channels.DataBagRecordProcessor;
import com.facebook.business.cloudbridge.dataplane.channels.KinesisPipelineImplTopicKt;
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
import com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent;
import com.facebook.business.cloudbridge.service.eventbridge.data.extensions.ServerSideEventFromDataBagExtensionKt;
import com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors.TextHasher;
import com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors.UserDataFieldProcessor;
import com.facebook.business.pipeline.api.vos.PipelineDataRequestVO;
import io.vertx.core.json.JsonObject;
import java.nio.charset.StandardCharsets;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import software.amazon.kinesis.exceptions.InvalidStateException;
import software.amazon.kinesis.exceptions.ShutdownException;
import software.amazon.kinesis.lifecycle.events.InitializationInput;
import software.amazon.kinesis.lifecycle.events.LeaseLostInput;
import software.amazon.kinesis.lifecycle.events.ProcessRecordsInput;
import software.amazon.kinesis.lifecycle.events.ShardEndedInput;
import software.amazon.kinesis.lifecycle.events.ShutdownRequestedInput;
import software.amazon.kinesis.processor.ShardRecordProcessor;
import software.amazon.kinesis.retrieval.KinesisClientRecord;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\"\u0010\u0004\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\u0018\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0012\u0010\u0013\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u0012\u0010\u0016\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\u0010\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0010\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u0010\u0010\u001f\u001a\u00020\b2\u0006\u0010 \u001a\u00020!H\u0016R,\u0010\u0004\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0005X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\""}, d2={"Lcom/facebook/business/cloudbridge/dataplane/channels/DataBagRecordProcessor;", "Lsoftware/amazon/kinesis/processor/ShardRecordProcessor;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "consumer", "Lkotlin/Function2;", "Lcom/facebook/business/pipeline/api/vos/PipelineDataRequestVO;", "Lkotlin/coroutines/Continuation;", "", "", "userDataFieldProcessor", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/textprocessors/UserDataFieldProcessor;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lkotlin/jvm/functions/Function2;Lcom/facebook/business/cloudbridge/service/eventbridge/data/textprocessors/UserDataFieldProcessor;)V", "Lkotlin/jvm/functions/Function2;", "buildPipelineDataRequest", "bag", "Lcom/facebook/business/cloudbridge/dataplane/databag/DataBag;", "requestId", "", "initialize", "initializationInput", "Lsoftware/amazon/kinesis/lifecycle/events/InitializationInput;", "leaseLost", "leaseLostInput", "Lsoftware/amazon/kinesis/lifecycle/events/LeaseLostInput;", "processRecords", "processRecordsInput", "Lsoftware/amazon/kinesis/lifecycle/events/ProcessRecordsInput;", "shardEnded", "shardEndedInput", "Lsoftware/amazon/kinesis/lifecycle/events/ShardEndedInput;", "shutdownRequested", "shutdownRequestedInput", "Lsoftware/amazon/kinesis/lifecycle/events/ShutdownRequestedInput;", "signals.cloudbridge.v2.apps.pipeline-app.jar-java17"})
@SourceDebugExtension(value={"SMAP\nKinesisPipelineImplTopic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KinesisPipelineImplTopic.kt\ncom/facebook/business/cloudbridge/dataplane/channels/DataBagRecordProcessor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,243:1\n1863#2,2:244\n1#3:246\n*S KotlinDebug\n*F\n+ 1 KinesisPipelineImplTopic.kt\ncom/facebook/business/cloudbridge/dataplane/channels/DataBagRecordProcessor\n*L\n143#1:244,2\n*E\n"})
public final class DataBagRecordProcessor
implements ShardRecordProcessor {
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final Function2<PipelineDataRequestVO, Continuation<? super Unit>, Object> consumer;
    @NotNull
    private final UserDataFieldProcessor userDataFieldProcessor;

    public DataBagRecordProcessor(@NotNull CloudBridgeScopes scopes, @NotNull Function2<? super PipelineDataRequestVO, ? super Continuation<? super Unit>, ? extends Object> consumer, @NotNull UserDataFieldProcessor userDataFieldProcessor) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter(consumer, (String)"consumer");
        Intrinsics.checkNotNullParameter((Object)userDataFieldProcessor, (String)"userDataFieldProcessor");
        this.scopes = scopes;
        this.consumer = consumer;
        this.userDataFieldProcessor = userDataFieldProcessor;
    }

    public /* synthetic */ DataBagRecordProcessor(CloudBridgeScopes cloudBridgeScopes, Function2 function2, UserDataFieldProcessor userDataFieldProcessor, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 4) != 0) {
            userDataFieldProcessor = new UserDataFieldProcessor(new TextHasher());
        }
        this(cloudBridgeScopes, (Function2<? super PipelineDataRequestVO, ? super Continuation<? super Unit>, ? extends Object>)function2, userDataFieldProcessor);
    }

    public void initialize(@Nullable InitializationInput initializationInput) {
        if (initializationInput != null) {
            KinesisPipelineImplTopicKt.access$getLogger$p().info((Function0)new Function0<Object>(initializationInput){
                final /* synthetic */ InitializationInput $initializationInput;
                {
                    this.$initializationInput = $initializationInput;
                    super(0);
                }

                public final Object invoke() {
                    return "Lease for the shard " + this.$initializationInput.shardId() + " taken for config kinesis stream";
                }
            });
        }
    }

    public void processRecords(@NotNull ProcessRecordsInput processRecordsInput) {
        Intrinsics.checkNotNullParameter((Object)processRecordsInput, (String)"processRecordsInput");
        try {
            KinesisPipelineImplTopicKt.access$getLogger$p().info((Function0)new Function0<Object>(processRecordsInput){
                final /* synthetic */ ProcessRecordsInput $processRecordsInput;
                {
                    this.$processRecordsInput = $processRecordsInput;
                    super(0);
                }

                public final Object invoke() {
                    return "Processing " + this.$processRecordsInput.records().size() + " record(s)";
                }
            });
            List list = processRecordsInput.records();
            Intrinsics.checkNotNullExpressionValue((Object)list, (String)"records(...)");
            Iterable $this$forEach$iv = list;
            boolean $i$f$forEach = false;
            for (Object element$iv : $this$forEach$iv) {
                KinesisClientRecord it = (KinesisClientRecord)element$iv;
                boolean bl = false;
                String string = this.getClass().getSimpleName();
                Intrinsics.checkNotNullExpressionValue((Object)string, (String)"getSimpleName(...)");
                CoroutineScope scope = this.scopes.newScope(string);
                DataBag bag = (DataBag)new JsonObject(StandardCharsets.UTF_8.decode(it.data()).toString()).mapTo(DataBag.class);
                Object object = bag.get((DataBagReader)RequestIDDataBagItem.INSTANCE);
                Intrinsics.checkNotNull((Object)object);
                String requestId = (String)object;
                Intrinsics.checkNotNull((Object)bag);
                PipelineDataRequestVO requestVO = this.buildPipelineDataRequest(bag, requestId);
                KinesisPipelineImplTopicKt.access$getLogger$p().trace((Function0)new Function0<Object>(it, requestId){
                    final /* synthetic */ KinesisClientRecord $it;
                    final /* synthetic */ String $requestId;
                    {
                        this.$it = $it;
                        this.$requestId = $requestId;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Processing record pk: " + this.$it.partitionKey() + ", Seq: " + this.$it.sequenceNumber() + ", requestId: " + this.$requestId;
                    }
                });
                BuildersKt.launch$default((CoroutineScope)scope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, requestVO, null){
                    int label;
                    final /* synthetic */ DataBagRecordProcessor this$0;
                    final /* synthetic */ PipelineDataRequestVO $requestVO;
                    {
                        this.this$0 = $receiver;
                        this.$requestVO = $requestVO;
                        super(2, $completion);
                    }

                    /*
                     * WARNING - void declaration
                     * Enabled force condition propagation
                     * Lifted jumps to return sites
                     */
                    public final Object invokeSuspend(Object object) {
                        Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)object);
                                this.label = 1;
                                Object object3 = DataBagRecordProcessor.access$getConsumer$p(this.this$0).invoke((Object)this.$requestVO, (Object)((Object)this));
                                if (object3 != object2) return Unit.INSTANCE;
                                return object2;
                            }
                            case 1: {
                                void $result;
                                ResultKt.throwOnFailure((Object)$result);
                                Object object3 = $result;
                                return Unit.INSTANCE;
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                    }

                    public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                        return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (int)3, null).invokeOnCompletion((Function1)new Function1<Throwable, Unit>(requestId){
                    final /* synthetic */ String $requestId;
                    {
                        this.$requestId = $requestId;
                        super(1);
                    }

                    public final void invoke(Throwable error) {
                        if (error != null) {
                            KinesisPipelineImplTopicKt.access$getLogger$p().error(error, (Function0)new Function0<Object>(this.$requestId){
                                final /* synthetic */ String $requestId;
                                {
                                    this.$requestId = $requestId;
                                    super(0);
                                }

                                public final Object invoke() {
                                    return "Failed to process event (requestId: " + this.$requestId + ")";
                                }
                            });
                        }
                    }
                });
            }
        }
        catch (Throwable t) {
            KinesisPipelineImplTopicKt.access$getLogger$p().error(t, (Function0)processRecords.3.INSTANCE);
        }
    }

    /*
     * WARNING - void declaration
     */
    private final PipelineDataRequestVO buildPipelineDataRequest(DataBag bag, String requestId) {
        ServerSideEvent.UserData userData;
        Object object;
        ServerSideEvent event;
        ServerSideEvent serverSideEvent = event = ServerSideEventFromDataBagExtensionKt.from((ServerSideEvent.Companion)ServerSideEvent.Companion, (DataBag)bag);
        String string = null;
        ServerSideEvent.UserData userData2 = event.getUserData();
        if (userData2 != null) {
            void it;
            object = userData2;
            String string2 = string;
            ServerSideEvent serverSideEvent2 = serverSideEvent;
            boolean bl = false;
            ServerSideEvent.UserData userData3 = this.userDataFieldProcessor.normalizeAndValidation((ServerSideEvent.UserData)it);
            serverSideEvent = serverSideEvent2;
            string = string2;
            userData = userData3;
        } else {
            userData = null;
        }
        ServerSideEvent updatedEvent = ServerSideEvent.copy$default((ServerSideEvent)serverSideEvent, string, (ServerSideEvent.UserData)userData, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, (boolean)false, null, (int)0xFFFFFD, null);
        DataBagHttpRequestInfo requestInfo = (DataBagHttpRequestInfo)bag.get((DataBagReader)HttpRequestInfoDataBagItem.INSTANCE);
        Object object2 = bag.get((DataBagReader)EventProcessingTimeInfoDataBagItem.INSTANCE);
        Intrinsics.checkNotNull((Object)object2);
        EventProcessingTimeInfoData eventProcessingTimeInfo = (EventProcessingTimeInfoData)object2;
        DataBagHttpRequestInfo dataBagHttpRequestInfo = requestInfo;
        object = dataBagHttpRequestInfo != null ? dataBagHttpRequestInfo.getIpAddress() : null;
        DataBagHttpRequestInfo dataBagHttpRequestInfo2 = requestInfo;
        String string3 = dataBagHttpRequestInfo2 != null ? dataBagHttpRequestInfo2.getUserAgent() : null;
        Object object3 = bag.get((DataBagReader)PixelIDDataBagItem.INSTANCE);
        Intrinsics.checkNotNull((Object)object3);
        String string4 = (String)object3;
        Object object4 = bag.get((DataBagReader)TenantIDDataBagItem.INSTANCE);
        Intrinsics.checkNotNull((Object)object4);
        String string5 = (String)object4;
        List list = CollectionsKt.listOf((Object)updatedEvent);
        String string6 = eventProcessingTimeInfo.getSource();
        long l = eventProcessingTimeInfo.getCloudbridgeMetricsTime().getValue();
        String string7 = (String)bag.get((DataBagReader)InstanceIDDataBagItem.INSTANCE);
        if (string7 == null) {
            string7 = "";
        }
        String string8 = string7;
        return new PipelineDataRequestVO(requestId, string4, string5, (String)object, string3, list, string6, l, string8, null, null, null, 3584, null);
    }

    public void leaseLost(@Nullable LeaseLostInput leaseLostInput) {
        KinesisPipelineImplTopicKt.access$getLogger$p().info("Lost lease, so terminating.");
    }

    public void shardEnded(@NotNull ShardEndedInput shardEndedInput) {
        Intrinsics.checkNotNullParameter((Object)shardEndedInput, (String)"shardEndedInput");
        try {
            KinesisPipelineImplTopicKt.access$getLogger$p().info((Function0)shardEnded.1.INSTANCE);
            shardEndedInput.checkpointer().checkpoint();
        }
        catch (ShutdownException e) {
            KinesisPipelineImplTopicKt.access$getLogger$p().error((Throwable)e, (Function0)shardEnded.2.INSTANCE);
        }
        catch (InvalidStateException e) {
            KinesisPipelineImplTopicKt.access$getLogger$p().error((Throwable)e, (Function0)shardEnded.3.INSTANCE);
        }
    }

    public void shutdownRequested(@NotNull ShutdownRequestedInput shutdownRequestedInput) {
        Intrinsics.checkNotNullParameter((Object)shutdownRequestedInput, (String)"shutdownRequestedInput");
        try {
            KinesisPipelineImplTopicKt.access$getLogger$p().info((Function0)shutdownRequested.1.INSTANCE);
            shutdownRequestedInput.checkpointer().checkpoint();
        }
        catch (ShutdownException e) {
            KinesisPipelineImplTopicKt.access$getLogger$p().error((Throwable)e, (Function0)shutdownRequested.2.INSTANCE);
        }
        catch (InvalidStateException e) {
            KinesisPipelineImplTopicKt.access$getLogger$p().error((Throwable)e, (Function0)shutdownRequested.3.INSTANCE);
        }
    }

    public static final /* synthetic */ Function2 access$getConsumer$p(DataBagRecordProcessor $this) {
        return $this.consumer;
    }
}

