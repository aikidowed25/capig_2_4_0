/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.coordinator.pipeline.PipelineImplTopic
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.pipeline.api.vos.PipelineDataRequestVO
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.Dispatchers
 *  org.jetbrains.annotations.NotNull
 *  software.amazon.awssdk.services.cloudwatch.CloudWatchAsyncClient
 *  software.amazon.awssdk.services.dynamodb.DynamoDbAsyncClient
 *  software.amazon.awssdk.services.kinesis.KinesisAsyncClient
 *  software.amazon.kinesis.common.ConfigsBuilder
 *  software.amazon.kinesis.coordinator.Scheduler
 *  software.amazon.kinesis.processor.ShardRecordProcessorFactory
 *  software.amazon.kinesis.retrieval.RetrievalSpecificConfig
 *  software.amazon.kinesis.retrieval.polling.PollingConfig
 */
package com.facebook.business.cloudbridge.dataplane.channels;

import com.facebook.business.capig.coordinator.pipeline.PipelineImplTopic;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.dataplane.channels.DataBagProcessorFactory;
import com.facebook.business.cloudbridge.dataplane.channels.KinesisPipelineImplTopic;
import com.facebook.business.cloudbridge.dataplane.channels.KinesisPipelineImplTopicKt;
import com.facebook.business.pipeline.api.vos.PipelineDataRequestVO;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import software.amazon.awssdk.services.cloudwatch.CloudWatchAsyncClient;
import software.amazon.awssdk.services.dynamodb.DynamoDbAsyncClient;
import software.amazon.awssdk.services.kinesis.KinesisAsyncClient;
import software.amazon.kinesis.common.ConfigsBuilder;
import software.amazon.kinesis.coordinator.Scheduler;
import software.amazon.kinesis.processor.ShardRecordProcessorFactory;
import software.amazon.kinesis.retrieval.RetrievalSpecificConfig;
import software.amazon.kinesis.retrieval.polling.PollingConfig;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ9\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u00052\"\u0010\u000f\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0010H\u0002\u00a2\u0006\u0002\u0010\u0015J\b\u0010\u0016\u001a\u00020\u0005H\u0002J1\u0010\u0017\u001a\u00020\u00182\"\u0010\u000f\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0010H\u0016\u00a2\u0006\u0002\u0010\u0019R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001a"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/channels/KinesisPipelineImplTopic;", "Lcom/facebook/business/capig/coordinator/pipeline/PipelineImplTopic;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "streamName", "", "kinesisClient", "Lsoftware/amazon/awssdk/services/kinesis/KinesisAsyncClient;", "dynamoDbAsyncClient", "Lsoftware/amazon/awssdk/services/dynamodb/DynamoDbAsyncClient;", "cloudWatchAsyncClient", "Lsoftware/amazon/awssdk/services/cloudwatch/CloudWatchAsyncClient;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Ljava/lang/String;Lsoftware/amazon/awssdk/services/kinesis/KinesisAsyncClient;Lsoftware/amazon/awssdk/services/dynamodb/DynamoDbAsyncClient;Lsoftware/amazon/awssdk/services/cloudwatch/CloudWatchAsyncClient;)V", "createKinesisConsumerApplication", "Lsoftware/amazon/kinesis/coordinator/Scheduler;", "consumer", "Lkotlin/Function2;", "Lcom/facebook/business/pipeline/api/vos/PipelineDataRequestVO;", "Lkotlin/coroutines/Continuation;", "", "", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;)Lsoftware/amazon/kinesis/coordinator/Scheduler;", "generateWorkerId", "subscribe", "Ljava/lang/AutoCloseable;", "(Lkotlin/jvm/functions/Function2;)Ljava/lang/AutoCloseable;", "signals.cloudbridge.v2.apps.pipeline-app.jar-java17"})
public final class KinesisPipelineImplTopic
implements PipelineImplTopic {
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final String streamName;
    @NotNull
    private final KinesisAsyncClient kinesisClient;
    @NotNull
    private final DynamoDbAsyncClient dynamoDbAsyncClient;
    @NotNull
    private final CloudWatchAsyncClient cloudWatchAsyncClient;

    public KinesisPipelineImplTopic(@NotNull CloudBridgeScopes scopes, @NotNull String streamName, @NotNull KinesisAsyncClient kinesisClient, @NotNull DynamoDbAsyncClient dynamoDbAsyncClient, @NotNull CloudWatchAsyncClient cloudWatchAsyncClient) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)streamName, (String)"streamName");
        Intrinsics.checkNotNullParameter((Object)kinesisClient, (String)"kinesisClient");
        Intrinsics.checkNotNullParameter((Object)dynamoDbAsyncClient, (String)"dynamoDbAsyncClient");
        Intrinsics.checkNotNullParameter((Object)cloudWatchAsyncClient, (String)"cloudWatchAsyncClient");
        this.scopes = scopes;
        this.streamName = streamName;
        this.kinesisClient = kinesisClient;
        this.dynamoDbAsyncClient = dynamoDbAsyncClient;
        this.cloudWatchAsyncClient = cloudWatchAsyncClient;
    }

    @NotNull
    public AutoCloseable subscribe(@NotNull Function2<? super PipelineDataRequestVO, ? super Continuation<? super Unit>, ? extends Object> consumer) {
        Intrinsics.checkNotNullParameter(consumer, (String)"consumer");
        Scheduler scheduler = this.createKinesisConsumerApplication(this.streamName, consumer);
        String string = this.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"getSimpleName(...)");
        BuildersKt.launch$default((CoroutineScope)this.scopes.newScope(string), (CoroutineContext)((CoroutineContext)Dispatchers.getDefault()), null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(scheduler, null){
            int label;
            final /* synthetic */ Scheduler $scheduler;
            {
                this.$scheduler = $scheduler;
                super(2, $completion);
            }

            public final Object invokeSuspend(Object object) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)object);
                        this.$scheduler.run();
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
        }), (int)2, null);
        return () -> KinesisPipelineImplTopic.subscribe$lambda$0(scheduler);
    }

    private final Scheduler createKinesisConsumerApplication(String streamName, Function2<? super PipelineDataRequestVO, ? super Continuation<? super Unit>, ? extends Object> consumer) {
        ConfigsBuilder configsBuilder = new ConfigsBuilder(streamName, streamName, this.kinesisClient, this.dynamoDbAsyncClient, this.cloudWatchAsyncClient, this.generateWorkerId(), (ShardRecordProcessorFactory)new DataBagProcessorFactory(this.scopes, consumer));
        return new Scheduler(configsBuilder.checkpointConfig(), configsBuilder.coordinatorConfig(), configsBuilder.leaseManagementConfig(), configsBuilder.lifecycleConfig(), configsBuilder.metricsConfig(), configsBuilder.processorConfig(), configsBuilder.retrievalConfig().retrievalSpecificConfig((RetrievalSpecificConfig)new PollingConfig(streamName, this.kinesisClient)));
    }

    private final String generateWorkerId() {
        Object object;
        try {
            object = InetAddress.getLocalHost().getCanonicalHostName() + ":" + UUID.randomUUID();
        }
        catch (UnknownHostException e) {
            KinesisPipelineImplTopicKt.access$getLogger$p().error((Throwable)e, (Function0)generateWorkerId.1.INSTANCE);
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNull((Object)string);
            object = string;
        }
        return object;
    }

    private static final void subscribe$lambda$0(Scheduler $scheduler) {
        $scheduler.shutdown();
    }
}

