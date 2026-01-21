/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.metrics.eventmetrics.Counters
 *  com.facebook.business.cloudbridge.queue.QueueMessage
 *  com.facebook.business.cloudbridge.queue.QueueService
 *  javax.inject.Inject
 *  javax.inject.Singleton
 *  kotlin.Lazy
 *  kotlin.LazyKt
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.TimeoutKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  software.amazon.awssdk.services.sqs.SqsAsyncClient
 *  software.amazon.awssdk.services.sqs.batchmanager.SqsAsyncBatchManager
 *  software.amazon.awssdk.services.sqs.model.BatchResultErrorEntry
 *  software.amazon.awssdk.services.sqs.model.DeleteMessageBatchRequest
 *  software.amazon.awssdk.services.sqs.model.DeleteMessageBatchRequestEntry
 *  software.amazon.awssdk.services.sqs.model.DeleteMessageBatchResponse
 *  software.amazon.awssdk.services.sqs.model.GetQueueUrlRequest
 *  software.amazon.awssdk.services.sqs.model.GetQueueUrlResponse
 *  software.amazon.awssdk.services.sqs.model.Message
 *  software.amazon.awssdk.services.sqs.model.MessageAttributeValue
 *  software.amazon.awssdk.services.sqs.model.MessageSystemAttributeName
 *  software.amazon.awssdk.services.sqs.model.ReceiveMessageRequest
 *  software.amazon.awssdk.services.sqs.model.ReceiveMessageResponse
 *  software.amazon.awssdk.services.sqs.model.SendMessageRequest
 *  software.amazon.awssdk.services.sqs.model.SendMessageResponse
 */
package com.facebook.business.cloudbridge.queue;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.metrics.eventmetrics.Counters;
import com.facebook.business.cloudbridge.queue.AwsSqsQueueService;
import com.facebook.business.cloudbridge.queue.QueueMessage;
import com.facebook.business.cloudbridge.queue.QueueService;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import software.amazon.awssdk.services.sqs.SqsAsyncClient;
import software.amazon.awssdk.services.sqs.batchmanager.SqsAsyncBatchManager;
import software.amazon.awssdk.services.sqs.model.BatchResultErrorEntry;
import software.amazon.awssdk.services.sqs.model.DeleteMessageBatchRequest;
import software.amazon.awssdk.services.sqs.model.DeleteMessageBatchRequestEntry;
import software.amazon.awssdk.services.sqs.model.DeleteMessageBatchResponse;
import software.amazon.awssdk.services.sqs.model.GetQueueUrlRequest;
import software.amazon.awssdk.services.sqs.model.GetQueueUrlResponse;
import software.amazon.awssdk.services.sqs.model.Message;
import software.amazon.awssdk.services.sqs.model.MessageAttributeValue;
import software.amazon.awssdk.services.sqs.model.MessageSystemAttributeName;
import software.amazon.awssdk.services.sqs.model.ReceiveMessageRequest;
import software.amazon.awssdk.services.sqs.model.ReceiveMessageResponse;
import software.amazon.awssdk.services.sqs.model.SendMessageRequest;
import software.amazon.awssdk.services.sqs.model.SendMessageResponse;

@Singleton
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 ,2\u00020\u0001:\u0001,B/\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ*\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00102\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u001aH\u0096@\u00a2\u0006\u0002\u0010\u001bJ\u001c\u0010\u001c\u001a\u00020\u00172\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00100\u001eH\u0096@\u00a2\u0006\u0002\u0010\u001fJ\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u001eH\u0096@\u00a2\u0006\u0002\u0010\"JB\u0010#\u001a\u0002H$\"\u0004\b\u0000\u0010$2\u0006\u0010%\u001a\u00020\u00102\u001c\u0010&\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H$0(\u0012\u0006\u0012\u0004\u0018\u00010)0'2\u0006\u0010*\u001a\u0002H$H\u0082@\u00a2\u0006\u0002\u0010+R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u0011\u001a\u00020\u00108BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006-"}, d2={"Lcom/facebook/business/cloudbridge/queue/AwsSqsQueueService;", "Lcom/facebook/business/cloudbridge/queue/QueueService;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "sqsAsyncClient", "Lsoftware/amazon/awssdk/services/sqs/SqsAsyncClient;", "sqsAsyncBatchManager", "Lsoftware/amazon/awssdk/services/sqs/batchmanager/SqsAsyncBatchManager;", "counters", "Lcom/facebook/business/cloudbridge/metrics/eventmetrics/Counters;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "(Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lsoftware/amazon/awssdk/services/sqs/SqsAsyncClient;Lsoftware/amazon/awssdk/services/sqs/batchmanager/SqsAsyncBatchManager;Lcom/facebook/business/cloudbridge/metrics/eventmetrics/Counters;Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;)V", "batchSize", "", "queueName", "", "queueUrl", "getQueueUrl", "()Ljava/lang/String;", "queueUrl$delegate", "Lkotlin/Lazy;", "autoBatchEnqueue", "", "message", "attributeMap", "", "(Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "batchAcknowledge", "messageIds", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "batchDequeue", "Lcom/facebook/business/cloudbridge/queue/QueueMessage;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runWithErrorHandling", "T", "operation", "block", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "defaultValue", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.libs.cb-queue.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAwsSqsQueueService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AwsSqsQueueService.kt\ncom/facebook/business/cloudbridge/queue/AwsSqsQueueService\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,178:1\n1#2:179\n*E\n"})
public final class AwsSqsQueueService
implements QueueService {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final SqsAsyncClient sqsAsyncClient;
    @NotNull
    private final SqsAsyncBatchManager sqsAsyncBatchManager;
    @NotNull
    private final Counters counters;
    @NotNull
    private final CloudBridgeScopes scopes;
    private final int batchSize;
    @NotNull
    private final String queueName;
    @NotNull
    private final Lazy queueUrl$delegate;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    /*
     * WARNING - void declaration
     */
    @Inject
    public AwsSqsQueueService(@NotNull ClusterMetadata clusterMetadata, @NotNull SqsAsyncClient sqsAsyncClient, @NotNull SqsAsyncBatchManager sqsAsyncBatchManager, @NotNull Counters counters, @NotNull CloudBridgeScopes scopes) {
        void size;
        int n;
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)sqsAsyncClient, (String)"sqsAsyncClient");
        Intrinsics.checkNotNullParameter((Object)sqsAsyncBatchManager, (String)"sqsAsyncBatchManager");
        Intrinsics.checkNotNullParameter((Object)counters, (String)"counters");
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        this.sqsAsyncClient = sqsAsyncClient;
        this.sqsAsyncBatchManager = sqsAsyncBatchManager;
        this.counters = counters;
        this.scopes = scopes;
        int n2 = n = 10;
        AwsSqsQueueService awsSqsQueueService = this;
        boolean bl = false;
        logger.info((Function0)new Function0<Object>((int)size){
            final /* synthetic */ int $size;
            {
                this.$size = $size;
                super(0);
            }

            public final Object invoke() {
                return "Queue polling batch size configured as: " + this.$size;
            }
        });
        awsSqsQueueService.batchSize = n;
        this.queueName = clusterMetadata.getInstanceId() + "-event-queue";
        this.queueUrl$delegate = LazyKt.lazy((Function0)((Function0)new Function0<String>(this){
            final /* synthetic */ AwsSqsQueueService this$0;
            {
                this.this$0 = $receiver;
                super(0);
            }

            public final String invoke() {
                GetQueueUrlRequest getQueueUrlRequest = (GetQueueUrlRequest)GetQueueUrlRequest.builder().queueName(AwsSqsQueueService.access$getQueueName$p(this.this$0)).build();
                return ((GetQueueUrlResponse)AwsSqsQueueService.access$getSqsAsyncClient$p(this.this$0).getQueueUrl(getQueueUrlRequest).get()).queueUrl();
            }
        }));
    }

    private final String getQueueUrl() {
        Lazy lazy = this.queueUrl$delegate;
        Object object = lazy.getValue();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"getValue(...)");
        return (String)object;
    }

    private final <T> Object runWithErrorHandling(String operation, Function1<? super Continuation<? super T>, ? extends Object> block, T defaultValue, Continuation<? super T> $completion) {
        String string = this.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"getSimpleName(...)");
        return BuildersKt.async$default((CoroutineScope)this.scopes.newScope(string), null, null, (Function2)new Function2<CoroutineScope, Continuation<? super T>, Object>(defaultValue, block, operation, null){
            int label;
            final /* synthetic */ T $defaultValue;
            final /* synthetic */ Function1<Continuation<? super T>, Object> $block;
            final /* synthetic */ String $operation;
            {
                this.$defaultValue = $defaultValue;
                this.$block = $block;
                this.$operation = $operation;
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
                        Object object3 = TimeoutKt.withTimeout((long)Duration.ofSeconds(30L).toMillis(), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super T>, Object>(this.$block, null){
                            int label;
                            final /* synthetic */ Function1<Continuation<? super T>, Object> $block;
                            {
                                this.$block = $block;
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
                                        Object object3 = this.$block.invoke((Object)((Object)this));
                                        if (object3 != object2) return object3;
                                        return object2;
                                    }
                                    case 1: {
                                        void $result;
                                        ResultKt.throwOnFailure((Object)$result);
                                        Object object3 = $result;
                                        return object3;
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                return (Continuation)new /* invalid duplicate definition of identical inner class */;
                            }

                            public final Object invoke(CoroutineScope p1, Continuation<? super T> p2) {
                                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (Continuation)((Continuation)this));
                        Object object4 = object3;
                        if (object3 != object2) return object4;
                        return object2;
                    }
                    case 1: {
                        Object object4;
                        try {
                            void $result;
                            ResultKt.throwOnFailure((Object)$result);
                            object4 = $result;
                            return object4;
                        }
                        catch (Exception e) {
                            AwsSqsQueueService.access$getLogger$cp().error((Throwable)e, (Function0)new Function0<Object>(this.$operation){
                                final /* synthetic */ String $operation;
                                {
                                    this.$operation = $operation;
                                    super(0);
                                }

                                public final Object invoke() {
                                    return "Error occurred during " + this.$operation + " operation";
                                }
                            });
                            return this.$defaultValue;
                        }
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super T> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }, (int)3, null).await($completion);
    }

    @Nullable
    public Object autoBatchEnqueue(@NotNull String message, @NotNull Map<String, String> attributeMap, @NotNull Continuation<? super Boolean> $completion) {
        return this.runWithErrorHandling("enqueue", (Function1)new Function1<Continuation<? super Boolean>, Object>(message, this, attributeMap, null){
            int label;
            final /* synthetic */ String $message;
            final /* synthetic */ AwsSqsQueueService this$0;
            final /* synthetic */ Map<String, String> $attributeMap;
            {
                this.$message = $message;
                this.this$0 = $receiver;
                this.$attributeMap = $attributeMap;
                super(1, $completion);
            }

            /*
             * WARNING - void declaration
             */
            public final Object invokeSuspend(Object object) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        boolean bl;
                        void $this$mapValuesTo$iv$iv;
                        ResultKt.throwOnFailure((Object)object);
                        if (StringsKt.isBlank((CharSequence)this.$message)) {
                            AwsSqsQueueService.access$getLogger$cp().warn((Function0)autoBatchEnqueue.1.INSTANCE);
                            return Boxing.boxBoolean((boolean)false);
                        }
                        AwsSqsQueueService.access$getCounters$p(this.this$0).incEventReceivedByProducer();
                        Map<String, String> $this$mapValues$iv = this.$attributeMap;
                        boolean $i$f$mapValues = false;
                        Map<String, String> map = $this$mapValues$iv;
                        Map destination$iv$iv = new LinkedHashMap<K, V>(MapsKt.mapCapacity((int)$this$mapValues$iv.size()));
                        boolean $i$f$mapValuesTo = false;
                        Iterable $this$associateByTo$iv$iv$iv = $this$mapValuesTo$iv$iv.entrySet();
                        boolean $i$f$associateByTo = false;
                        for (T element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
                            void it$iv$iv;
                            Map.Entry entry = (Map.Entry)element$iv$iv$iv;
                            Map map2 = destination$iv$iv;
                            boolean bl2 = false;
                            Map.Entry entry2 = (Map.Entry)element$iv$iv$iv;
                            K k = it$iv$iv.getKey();
                            Map map3 = map2;
                            boolean bl3 = false;
                            String value = (String)entry2.getValue();
                            MessageAttributeValue messageAttributeValue = (MessageAttributeValue)MessageAttributeValue.builder().dataType("String").stringValue(value).build();
                            map3.put(k, messageAttributeValue);
                        }
                        Map messageAttributes = destination$iv$iv;
                        SendMessageRequest sendMessageRequest = (SendMessageRequest)SendMessageRequest.builder().queueUrl(AwsSqsQueueService.access$getQueueUrl(this.this$0)).messageBody(this.$message).messageAttributes(messageAttributes).build();
                        try {
                            SendMessageResponse response = (SendMessageResponse)AwsSqsQueueService.access$getSqsAsyncBatchManager$p(this.this$0).sendMessage(sendMessageRequest).get();
                            AwsSqsQueueService.access$getLogger$cp().debug((Function0)new Function0<Object>(response){
                                final /* synthetic */ SendMessageResponse $response;
                                {
                                    this.$response = $response;
                                    super(0);
                                }

                                public final Object invoke() {
                                    return "Message sent successfully to SQS with ID: " + this.$response.messageId();
                                }
                            });
                            bl = true;
                        }
                        catch (Exception e) {
                            AwsSqsQueueService.access$getCounters$p(this.this$0).incEventPublishToQueueFailed();
                            AwsSqsQueueService.access$getLogger$cp().error((Throwable)e, (Function0)autoBatchEnqueue.3.INSTANCE);
                            bl = false;
                        }
                        return Boxing.boxBoolean((bl ? 1 : 0) != 0);
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(Continuation<? super Boolean> p1) {
                return (this.create(p1)).invokeSuspend(Unit.INSTANCE);
            }
        }, Boxing.boxBoolean((boolean)false), $completion);
    }

    @Nullable
    public Object batchDequeue(@NotNull Continuation<? super List<QueueMessage>> $completion) {
        return this.runWithErrorHandling("dequeue", (Function1)new Function1<Continuation<? super List<? extends QueueMessage>>, Object>(this, null){
            int label;
            final /* synthetic */ AwsSqsQueueService this$0;
            {
                this.this$0 = $receiver;
                super(1, $completion);
            }

            /*
             * WARNING - void declaration
             */
            public final Object invokeSuspend(Object object) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        void $this$mapTo$iv$iv;
                        ResultKt.throwOnFailure((Object)object);
                        ReceiveMessageRequest receiveMessageRequest = (ReceiveMessageRequest)ReceiveMessageRequest.builder().queueUrl(AwsSqsQueueService.access$getQueueUrl(this.this$0)).maxNumberOfMessages(Boxing.boxInt((int)AwsSqsQueueService.access$getBatchSize$p(this.this$0))).waitTimeSeconds(Boxing.boxInt((int)20)).build();
                        ReceiveMessageResponse response = (ReceiveMessageResponse)AwsSqsQueueService.access$getSqsAsyncClient$p(this.this$0).receiveMessage(receiveMessageRequest).get();
                        List messages = response.messages();
                        Intrinsics.checkNotNull((Object)messages);
                        Iterable $this$map$iv = messages;
                        boolean $i$f$map = false;
                        Iterable iterable = $this$map$iv;
                        Collection destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                        boolean $i$f$mapTo = false;
                        for (T item$iv$iv : $this$mapTo$iv$iv) {
                            void $this$mapValuesTo$iv$iv;
                            void message;
                            Message message2 = (Message)item$iv$iv;
                            Collection collection = destination$iv$iv;
                            boolean bl = false;
                            Map messageAttrs = message.messageAttributes();
                            Intrinsics.checkNotNull((Object)messageAttrs);
                            Map $this$mapValues$iv = messageAttrs;
                            boolean $i$f$mapValues = false;
                            Map map = $this$mapValues$iv;
                            Map destination$iv$iv2 = new LinkedHashMap<K, V>(MapsKt.mapCapacity((int)$this$mapValues$iv.size()));
                            boolean $i$f$mapValuesTo = false;
                            Iterable $this$associateByTo$iv$iv$iv = $this$mapValuesTo$iv$iv.entrySet();
                            boolean $i$f$associateByTo = false;
                            for (T element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
                                void it$iv$iv;
                                Map.Entry entry = (Map.Entry)element$iv$iv$iv;
                                Map map2 = destination$iv$iv2;
                                boolean bl2 = false;
                                Map.Entry entry2 = (Map.Entry)element$iv$iv$iv;
                                K k = it$iv$iv.getKey();
                                Map map3 = map2;
                                boolean bl3 = false;
                                MessageAttributeValue value = (MessageAttributeValue)entry2.getValue();
                                String string = value.stringValue();
                                map3.put(k, string);
                            }
                            Map attributeMap = destination$iv$iv2;
                            Map systemAttributes = message.attributes();
                            String deliveryAttemptStr = (String)systemAttributes.get(MessageSystemAttributeName.APPROXIMATE_RECEIVE_COUNT);
                            Object object2 = deliveryAttemptStr;
                            int deliveryAttempt = object2 != null && (object2 = StringsKt.toIntOrNull((String)object2)) != null ? (Integer)object2 : 1;
                            String string = message.body();
                            Intrinsics.checkNotNullExpressionValue((Object)string, (String)"body(...)");
                            String string2 = message.receiptHandle();
                            Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"receiptHandle(...)");
                            collection.add(new QueueMessage(string, string2, deliveryAttempt, attributeMap));
                        }
                        return (List)destination$iv$iv;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(Continuation<? super List<QueueMessage>> p1) {
                return (this.create(p1)).invokeSuspend(Unit.INSTANCE);
            }
        }, CollectionsKt.emptyList(), $completion);
    }

    @Nullable
    public Object batchAcknowledge(@NotNull List<String> messageIds, @NotNull Continuation<? super Boolean> $completion) {
        if (messageIds.isEmpty()) {
            return Boxing.boxBoolean((boolean)true);
        }
        for (String messageId : messageIds) {
            if (((CharSequence)((Object)StringsKt.trim((CharSequence)messageId)).toString()).length() > 0) continue;
            boolean bl = false;
            String string = "Message IDs cannot be blank";
            throw new IllegalArgumentException(string.toString());
        }
        return this.runWithErrorHandling("remove", (Function1)new Function1<Continuation<? super Boolean>, Object>(messageIds, this, null){
            int label;
            final /* synthetic */ List<String> $messageIds;
            final /* synthetic */ AwsSqsQueueService this$0;
            {
                this.$messageIds = $messageIds;
                this.this$0 = $receiver;
                super(1, $completion);
            }

            /*
             * WARNING - void declaration
             */
            public final Object invokeSuspend(Object object) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        boolean bl;
                        void $this$mapIndexedTo$iv$iv;
                        ResultKt.throwOnFailure((Object)object);
                        Iterable $this$mapIndexed$iv = this.$messageIds;
                        boolean $i$f$mapIndexed = false;
                        Iterable iterable = $this$mapIndexed$iv;
                        Collection destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$mapIndexed$iv, (int)10));
                        boolean $i$f$mapIndexedTo = false;
                        int index$iv$iv = 0;
                        for (T item$iv$iv : $this$mapIndexedTo$iv$iv) {
                            void receiptHandle;
                            void i;
                            int n;
                            if ((n = index$iv$iv++) < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            String string = (String)item$iv$iv;
                            int n2 = n;
                            Collection collection = destination$iv$iv;
                            boolean bl2 = false;
                            collection.add((DeleteMessageBatchRequestEntry)DeleteMessageBatchRequestEntry.builder().id(String.valueOf((int)i)).receiptHandle((String)receiptHandle).build());
                        }
                        List deleteEntries = (List)destination$iv$iv;
                        DeleteMessageBatchRequest deleteRequest = (DeleteMessageBatchRequest)DeleteMessageBatchRequest.builder().queueUrl(AwsSqsQueueService.access$getQueueUrl(this.this$0)).entries((Collection)deleteEntries).build();
                        try {
                            DeleteMessageBatchResponse response = (DeleteMessageBatchResponse)AwsSqsQueueService.access$getSqsAsyncClient$p(this.this$0).deleteMessageBatch(deleteRequest).get();
                            List failedMessages = response.failed();
                            Intrinsics.checkNotNull((Object)failedMessages);
                            if (!((Collection)failedMessages).isEmpty()) {
                                AwsSqsQueueService.access$getLogger$cp().warn((Function0)new Function0<Object>((List<BatchResultErrorEntry>)failedMessages){
                                    final /* synthetic */ List<BatchResultErrorEntry> $failedMessages;
                                    {
                                        this.$failedMessages = $failedMessages;
                                        super(0);
                                    }

                                    public final Object invoke() {
                                        return "Some messages failed to be deleted: " + this.$failedMessages;
                                    }
                                });
                                return Boxing.boxBoolean((boolean)false);
                            }
                            bl = true;
                        }
                        catch (Exception e) {
                            AwsSqsQueueService.access$getLogger$cp().error((Throwable)e, (Function0)batchAcknowledge.2.INSTANCE);
                            bl = false;
                        }
                        return Boxing.boxBoolean((bl ? 1 : 0) != 0);
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(Continuation<? super Boolean> p1) {
                return (this.create(p1)).invokeSuspend(Unit.INSTANCE);
            }
        }, Boxing.boxBoolean((boolean)false), $completion);
    }

    public static final /* synthetic */ Object access$runWithErrorHandling(AwsSqsQueueService $this, String operation, Function1 block, Object defaultValue, Continuation $completion) {
        return $this.runWithErrorHandling(operation, block, defaultValue, $completion);
    }

    public static final /* synthetic */ KLogger access$getLogger$cp() {
        return logger;
    }

    public static final /* synthetic */ Counters access$getCounters$p(AwsSqsQueueService $this) {
        return $this.counters;
    }

    public static final /* synthetic */ String access$getQueueUrl(AwsSqsQueueService $this) {
        return $this.getQueueUrl();
    }

    public static final /* synthetic */ SqsAsyncBatchManager access$getSqsAsyncBatchManager$p(AwsSqsQueueService $this) {
        return $this.sqsAsyncBatchManager;
    }

    public static final /* synthetic */ int access$getBatchSize$p(AwsSqsQueueService $this) {
        return $this.batchSize;
    }

    public static final /* synthetic */ SqsAsyncClient access$getSqsAsyncClient$p(AwsSqsQueueService $this) {
        return $this.sqsAsyncClient;
    }

    public static final /* synthetic */ String access$getQueueName$p(AwsSqsQueueService $this) {
        return $this.queueName;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/queue/AwsSqsQueueService$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.libs.cb-queue.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

