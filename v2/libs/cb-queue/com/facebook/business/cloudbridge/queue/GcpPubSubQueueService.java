/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.metrics.eventmetrics.Counters
 *  com.facebook.business.cloudbridge.queue.QueueConfig
 *  com.facebook.business.cloudbridge.queue.QueueMessage
 *  com.facebook.business.cloudbridge.queue.QueueService
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.google.api.core.ApiFuture
 *  com.google.api.core.ApiFutureCallback
 *  com.google.api.core.ApiFutures
 *  com.google.cloud.pubsub.v1.Publisher
 *  com.google.cloud.pubsub.v1.stub.GrpcSubscriberStub
 *  com.google.common.util.concurrent.MoreExecutors
 *  com.google.protobuf.ByteString
 *  com.google.pubsub.v1.AcknowledgeRequest
 *  com.google.pubsub.v1.PubsubMessage
 *  com.google.pubsub.v1.PullRequest
 *  com.google.pubsub.v1.PullResponse
 *  com.google.pubsub.v1.ReceivedMessage
 *  javax.inject.Inject
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.Dispatchers
 *  kotlinx.coroutines.TimeoutKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  org.threeten.bp.Duration
 */
package com.facebook.business.cloudbridge.queue;

import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.metrics.eventmetrics.Counters;
import com.facebook.business.cloudbridge.queue.GcpPubSubQueueService;
import com.facebook.business.cloudbridge.queue.QueueConfig;
import com.facebook.business.cloudbridge.queue.QueueMessage;
import com.facebook.business.cloudbridge.queue.QueueService;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.google.api.core.ApiFuture;
import com.google.api.core.ApiFutureCallback;
import com.google.api.core.ApiFutures;
import com.google.cloud.pubsub.v1.Publisher;
import com.google.cloud.pubsub.v1.stub.GrpcSubscriberStub;
import com.google.common.util.concurrent.MoreExecutors;
import com.google.protobuf.ByteString;
import com.google.pubsub.v1.AcknowledgeRequest;
import com.google.pubsub.v1.PubsubMessage;
import com.google.pubsub.v1.PullRequest;
import com.google.pubsub.v1.PullResponse;
import com.google.pubsub.v1.ReceivedMessage;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.TimeoutKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.threeten.bp.Duration;

@Singleton
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 )2\u00020\u0001:\u0001)B/\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ*\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00102\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u0017H\u0096@\u00a2\u0006\u0002\u0010\u0018J\u001c\u0010\u0019\u001a\u00020\u00142\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00100\u001bH\u0096@\u00a2\u0006\u0002\u0010\u001cJ\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001bH\u0096@\u00a2\u0006\u0002\u0010\u001fJB\u0010 \u001a\u0002H!\"\u0004\b\u0000\u0010!2\u0006\u0010\"\u001a\u00020\u00102\u001c\u0010#\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H!0%\u0012\u0006\u0012\u0004\u0018\u00010&0$2\u0006\u0010'\u001a\u0002H!H\u0082@\u00a2\u0006\u0002\u0010(R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006*"}, d2={"Lcom/facebook/business/cloudbridge/queue/GcpPubSubQueueService;", "Lcom/facebook/business/cloudbridge/queue/QueueService;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "publisher", "Lcom/google/cloud/pubsub/v1/Publisher;", "counters", "Lcom/facebook/business/cloudbridge/metrics/eventmetrics/Counters;", "subscriber", "Lcom/google/cloud/pubsub/v1/stub/GrpcSubscriberStub;", "(Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/google/cloud/pubsub/v1/Publisher;Lcom/facebook/business/cloudbridge/metrics/eventmetrics/Counters;Lcom/google/cloud/pubsub/v1/stub/GrpcSubscriberStub;)V", "batchSize", "", "projectId", "", "subscriptionId", "subscriptionName", "autoBatchEnqueue", "", "message", "attributeMap", "", "(Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "batchAcknowledge", "messageIds", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "batchDequeue", "Lcom/facebook/business/cloudbridge/queue/QueueMessage;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runWithErrorHandling", "T", "operation", "block", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "defaultValue", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.libs.cb-queue.jar-java17"})
public final class GcpPubSubQueueService
implements QueueService {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private final Publisher publisher;
    @NotNull
    private final Counters counters;
    @NotNull
    private final GrpcSubscriberStub subscriber;
    private final int batchSize;
    @NotNull
    private final String projectId;
    @NotNull
    private final String subscriptionId;
    @NotNull
    private final String subscriptionName;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public GcpPubSubQueueService(@NotNull ConfigDao configDao, @NotNull ClusterMetadata clusterMetadata, @NotNull Publisher publisher, @NotNull Counters counters, @NotNull GrpcSubscriberStub subscriber) {
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)publisher, (String)"publisher");
        Intrinsics.checkNotNullParameter((Object)counters, (String)"counters");
        Intrinsics.checkNotNullParameter((Object)subscriber, (String)"subscriber");
        this.configDao = configDao;
        this.publisher = publisher;
        this.counters = counters;
        this.subscriber = subscriber;
        this.batchSize = ((Number)BuildersKt.runBlocking$default(null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Integer>, Object>(this, null){
            int label;
            final /* synthetic */ GcpPubSubQueueService this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var5_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        this.label = 1;
                        v0 = GcpPubSubQueueService.access$getConfigDao$p(this.this$0).readConfig(Reflection.getOrCreateKotlinClass(QueueConfig.class), (Continuation)this);
                        if (v0 == var5_2) {
                            return var5_2;
                        }
                        ** GOTO lbl13
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl13:
                        // 2 sources

                        var2_3 = Boxing.boxInt((int)((QueueConfig)v0).getQueuePollingBatchSize());
                        size = ((Number)var2_3).intValue();
                        $i$a$-also-GcpPubSubQueueService$batchSize$1$1 = false;
                        GcpPubSubQueueService.access$getLogger$cp().info((Function0)new Function0<Object>(size){
                            final /* synthetic */ int $size;
                            {
                                this.$size = $size;
                                super(0);
                            }

                            public final Object invoke() {
                                return "Queue polling batch size configured as: " + this.$size;
                            }
                        });
                        return var2_3;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Integer> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)1, null)).intValue();
        this.projectId = clusterMetadata.getProjectID();
        this.subscriptionId = StringsKt.replace$default((String)clusterMetadata.getClusterName(), (String)"-cluster", (String)"", (boolean)false, (int)4, null) + "-event-subscription";
        this.subscriptionName = "projects/" + this.projectId + "/subscriptions/" + this.subscriptionId;
    }

    private final <T> Object runWithErrorHandling(String operation, Function1<? super Continuation<? super T>, ? extends Object> block, T defaultValue, Continuation<? super T> $completion) {
        return BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)new Function2<CoroutineScope, Continuation<? super T>, Object>(defaultValue, block, operation, null){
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
                        Object object3 = TimeoutKt.withTimeout((long)Duration.ofSeconds((long)30L).toMillis(), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super T>, Object>(this.$block, null){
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
                            GcpPubSubQueueService.access$getLogger$cp().error((Throwable)e, (Function0)new Function0<Object>(this.$operation){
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
        }, $completion);
    }

    @Nullable
    public Object autoBatchEnqueue(@NotNull String message, @NotNull Map<String, String> attributeMap, @NotNull Continuation<? super Boolean> $completion) {
        return this.runWithErrorHandling("enqueue", (Function1)new Function1<Continuation<? super Boolean>, Object>(message, this, attributeMap, null){
            int label;
            final /* synthetic */ String $message;
            final /* synthetic */ GcpPubSubQueueService this$0;
            final /* synthetic */ Map<String, String> $attributeMap;
            {
                this.$message = $message;
                this.this$0 = $receiver;
                this.$attributeMap = $attributeMap;
                super(1, $completion);
            }

            public final Object invokeSuspend(Object object) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)object);
                        if (!(!StringsKt.isBlank((CharSequence)this.$message))) {
                            boolean bl = false;
                            String string = "Message cannot be blank";
                            throw new IllegalArgumentException(string.toString());
                        }
                        GcpPubSubQueueService.access$getCounters$p(this.this$0).incEventReceivedByProducer();
                        PubsubMessage pubsubMessage = PubsubMessage.newBuilder().setData(ByteString.copyFromUtf8((String)this.$message)).putAllAttributes(this.$attributeMap).build();
                        GcpPubSubQueueService gcpPubSubQueueService = this.this$0;
                        PubsubMessage it = pubsubMessage;
                        boolean bl = false;
                        ApiFuture future = GcpPubSubQueueService.access$getPublisher$p(gcpPubSubQueueService).publish(it);
                        ApiFutureCallback<String> futureCallback2 = new ApiFutureCallback<String>(gcpPubSubQueueService){
                            final /* synthetic */ GcpPubSubQueueService this$0;
                            {
                                this.this$0 = $receiver;
                            }

                            public void onSuccess(String result) {
                                GcpPubSubQueueService.access$getLogger$cp().debug((Function0)new Function0<Object>(result){
                                    final /* synthetic */ String $result;
                                    {
                                        this.$result = $result;
                                        super(0);
                                    }

                                    public final Object invoke() {
                                        return "Message published successfully to Pub/Sub with ID: " + this.$result;
                                    }
                                });
                            }

                            public void onFailure(Throwable t) {
                                Intrinsics.checkNotNullParameter((Object)t, (String)"t");
                                GcpPubSubQueueService.access$getCounters$p(this.this$0).incEventPublishToQueueFailed();
                                GcpPubSubQueueService.access$getLogger$cp().error(t, (Function0)autoBatchEnqueue.2.futureCallback.onFailure.1.INSTANCE);
                            }
                        };
                        ApiFutures.addCallback((ApiFuture)future, (ApiFutureCallback)((ApiFutureCallback)futureCallback2), (Executor)MoreExecutors.directExecutor());
                        return Boxing.boxBoolean((boolean)true);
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
            final /* synthetic */ GcpPubSubQueueService this$0;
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
                        PullRequest pullRequest = PullRequest.newBuilder().setMaxMessages(GcpPubSubQueueService.access$getBatchSize$p(this.this$0)).setSubscription(GcpPubSubQueueService.access$getSubscriptionName$p(this.this$0)).build();
                        GcpPubSubQueueService gcpPubSubQueueService = this.this$0;
                        PullRequest it = pullRequest;
                        boolean bl = false;
                        ApiFuture pullResponse = GcpPubSubQueueService.access$getSubscriber$p(gcpPubSubQueueService).pullCallable().futureCall((Object)it);
                        boolean bl2 = false;
                        List list = ((PullResponse)pullResponse.get()).getReceivedMessagesList();
                        Intrinsics.checkNotNullExpressionValue((Object)list, (String)"getReceivedMessagesList(...)");
                        Iterable $this$map$iv = list;
                        boolean $i$f$map = false;
                        Iterable iterable = $this$map$iv;
                        Collection destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                        boolean $i$f$mapTo = false;
                        for (T item$iv$iv : $this$mapTo$iv$iv) {
                            void it2;
                            ReceivedMessage receivedMessage = (ReceivedMessage)item$iv$iv;
                            Collection collection = destination$iv$iv;
                            boolean bl3 = false;
                            String string = it2.getMessage().getData().toStringUtf8();
                            Intrinsics.checkNotNullExpressionValue((Object)string, (String)"toStringUtf8(...)");
                            String string2 = it2.getAckId();
                            Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"getAckId(...)");
                            int n = it2.getDeliveryAttempt();
                            Map map = it2.getMessage().getAttributesMap();
                            Intrinsics.checkNotNullExpressionValue((Object)map, (String)"getAttributesMap(...)");
                            collection.add(new QueueMessage(string, string2, n, map));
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
        return this.runWithErrorHandling("remove", (Function1)new Function1<Continuation<? super Boolean>, Object>(messageIds, this, null){
            int label;
            final /* synthetic */ List<String> $messageIds;
            final /* synthetic */ GcpPubSubQueueService this$0;
            {
                this.$messageIds = $messageIds;
                this.this$0 = $receiver;
                super(1, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        if (this.$messageIds.isEmpty()) {
                            return Boxing.boxBoolean((boolean)true);
                        }
                        $this$all$iv = this.$messageIds;
                        $i$f$all = false;
                        if (!($this$all$iv instanceof Collection) || !((Collection)$this$all$iv).isEmpty()) ** GOTO lbl13
                        v0 = true;
                        ** GOTO lbl20
lbl13:
                        // 2 sources

                        for (T element$iv : $this$all$iv) {
                            it = (String)element$iv;
                            $i$a$-all-GcpPubSubQueueService$batchAcknowledge$2$1 = false;
                            if (!StringsKt.isBlank((CharSequence)it)) continue;
                            v0 = false;
                            ** GOTO lbl20
                        }
                        v0 = true;
lbl20:
                        // 3 sources

                        if (!v0) {
                            $i$a$-require-GcpPubSubQueueService$batchAcknowledge$2$2 = false;
                            var3_4 = "Message IDs cannot be blank";
                            throw new IllegalArgumentException(var3_4.toString());
                        }
                        var2_2 = AcknowledgeRequest.newBuilder().setSubscription(GcpPubSubQueueService.access$getSubscriptionName$p(this.this$0)).addAllAckIds((Iterable)this.$messageIds).build();
                        var3_5 = this.this$0;
                        it = var2_2;
                        $i$a$-let-GcpPubSubQueueService$batchAcknowledge$2$3 = false;
                        GcpPubSubQueueService.access$getSubscriber$p(var3_5).acknowledgeCallable().futureCall((Object)it);
                        return Boxing.boxBoolean((boolean)true);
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

    public static final /* synthetic */ Object access$runWithErrorHandling(GcpPubSubQueueService $this, String operation, Function1 block, Object defaultValue, Continuation $completion) {
        return $this.runWithErrorHandling(operation, block, defaultValue, $completion);
    }

    public static final /* synthetic */ KLogger access$getLogger$cp() {
        return logger;
    }

    public static final /* synthetic */ Counters access$getCounters$p(GcpPubSubQueueService $this) {
        return $this.counters;
    }

    public static final /* synthetic */ Publisher access$getPublisher$p(GcpPubSubQueueService $this) {
        return $this.publisher;
    }

    public static final /* synthetic */ int access$getBatchSize$p(GcpPubSubQueueService $this) {
        return $this.batchSize;
    }

    public static final /* synthetic */ String access$getSubscriptionName$p(GcpPubSubQueueService $this) {
        return $this.subscriptionName;
    }

    public static final /* synthetic */ GrpcSubscriberStub access$getSubscriber$p(GcpPubSubQueueService $this) {
        return $this.subscriber;
    }

    public static final /* synthetic */ ConfigDao access$getConfigDao$p(GcpPubSubQueueService $this) {
        return $this.configDao;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/queue/GcpPubSubQueueService$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.libs.cb-queue.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

