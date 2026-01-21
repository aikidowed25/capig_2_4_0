/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ClusterType
 *  com.facebook.business.cloudbridge.queue.QueueService
 *  com.google.api.gax.batching.BatchingSettings
 *  com.google.cloud.pubsub.v1.Publisher
 *  com.google.cloud.pubsub.v1.stub.GrpcSubscriberStub
 *  com.google.cloud.pubsub.v1.stub.SubscriberStubSettings
 *  com.google.pubsub.v1.TopicName
 *  dagger.Module
 *  dagger.Provides
 *  javax.inject.Inject
 *  javax.inject.Provider
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.threeten.bp.Duration
 *  software.amazon.awssdk.regions.Region
 *  software.amazon.awssdk.services.sqs.SqsAsyncClient
 *  software.amazon.awssdk.services.sqs.SqsAsyncClientBuilder
 *  software.amazon.awssdk.services.sqs.batchmanager.SqsAsyncBatchManager
 */
package com.facebook.business.cloudbridge.queue;

import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.ClusterType;
import com.facebook.business.cloudbridge.queue.AwsSqsQueueService;
import com.facebook.business.cloudbridge.queue.GcpPubSubQueueService;
import com.facebook.business.cloudbridge.queue.NoOpQueueService;
import com.facebook.business.cloudbridge.queue.QueueService;
import com.google.api.gax.batching.BatchingSettings;
import com.google.cloud.pubsub.v1.Publisher;
import com.google.cloud.pubsub.v1.stub.GrpcSubscriberStub;
import com.google.cloud.pubsub.v1.stub.SubscriberStubSettings;
import com.google.pubsub.v1.TopicName;
import dagger.Module;
import dagger.Provides;
import javax.inject.Inject;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.threeten.bp.Duration;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.sqs.SqsAsyncClient;
import software.amazon.awssdk.services.sqs.SqsAsyncClientBuilder;
import software.amazon.awssdk.services.sqs.batchmanager.SqsAsyncBatchManager;

@Module
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007\b\u0007\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tH\u0007J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\tH\u0007J\b\u0010\f\u001a\u00020\rH\u0007J:\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\t2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0011H\u0007\u00a8\u0006\u0017"}, d2={"Lcom/facebook/business/cloudbridge/queue/QueueServiceModule;", "", "()V", "provideAWSSqsAsyncBatchManager", "Lsoftware/amazon/awssdk/services/sqs/batchmanager/SqsAsyncBatchManager;", "sqsAsyncClient", "Lsoftware/amazon/awssdk/services/sqs/SqsAsyncClient;", "provideAWSSqsAsyncClient", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "provideGcpPubSubPublisher", "Lcom/google/cloud/pubsub/v1/Publisher;", "provideGcpPubSubSubscriber", "Lcom/google/cloud/pubsub/v1/stub/GrpcSubscriberStub;", "provideQueueService", "Lcom/facebook/business/cloudbridge/queue/QueueService;", "gcpPubSubQueueService", "Ljavax/inject/Provider;", "Lcom/facebook/business/cloudbridge/queue/GcpPubSubQueueService;", "awsSqsQueueService", "Lcom/facebook/business/cloudbridge/queue/AwsSqsQueueService;", "noOpQueueService", "Lcom/facebook/business/cloudbridge/queue/NoOpQueueService;", "signals.cloudbridge.v2.libs.cb-queue.jar-java17"})
public final class QueueServiceModule {
    @Inject
    public QueueServiceModule() {
    }

    @Provides
    @NotNull
    public final QueueService provideQueueService(@NotNull ClusterMetadata clusterMetadata, @NotNull Provider<GcpPubSubQueueService> gcpPubSubQueueService, @NotNull Provider<AwsSqsQueueService> awsSqsQueueService, @NotNull Provider<NoOpQueueService> noOpQueueService) {
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter(gcpPubSubQueueService, (String)"gcpPubSubQueueService");
        Intrinsics.checkNotNullParameter(awsSqsQueueService, (String)"awsSqsQueueService");
        Intrinsics.checkNotNullParameter(noOpQueueService, (String)"noOpQueueService");
        return switch (WhenMappings.$EnumSwitchMapping$0[clusterMetadata.getClusterType().ordinal()]) {
            case 1 -> {
                Object v0 = gcpPubSubQueueService.get();
                Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"get(...)");
                yield (QueueService)v0;
            }
            case 2 -> {
                Object v2 = awsSqsQueueService.get();
                Intrinsics.checkNotNullExpressionValue((Object)v2, (String)"get(...)");
                yield (QueueService)v2;
            }
            default -> {
                Object v3 = noOpQueueService.get();
                Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"get(...)");
                yield (QueueService)v3;
            }
        };
    }

    @Provides
    @NotNull
    public final Publisher provideGcpPubSubPublisher(@NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        String projectId = clusterMetadata.getProjectID();
        String topicId = StringsKt.replace$default((String)clusterMetadata.getClusterName(), (String)"-cluster", (String)"", (boolean)false, (int)4, null) + "-event-topic";
        TopicName topicName = TopicName.of((String)projectId, (String)topicId);
        Publisher publisher = Publisher.newBuilder((TopicName)topicName).setBatchingSettings(BatchingSettings.newBuilder().setElementCountThreshold(Long.valueOf(10L)).setRequestByteThreshold(Long.valueOf(10240L)).setDelayThreshold(Duration.ofMillis((long)50L)).build()).build();
        Intrinsics.checkNotNullExpressionValue((Object)publisher, (String)"build(...)");
        return publisher;
    }

    @Provides
    @NotNull
    public final GrpcSubscriberStub provideGcpPubSubSubscriber() {
        SubscriberStubSettings subscriberStubSettings = SubscriberStubSettings.newBuilder().build();
        GrpcSubscriberStub grpcSubscriberStub = GrpcSubscriberStub.create((SubscriberStubSettings)subscriberStubSettings);
        Intrinsics.checkNotNullExpressionValue((Object)grpcSubscriberStub, (String)"create(...)");
        return grpcSubscriberStub;
    }

    @Provides
    @NotNull
    public final SqsAsyncClient provideAWSSqsAsyncClient(@NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Object object = ((SqsAsyncClientBuilder)SqsAsyncClient.builder().region(Region.of((String)clusterMetadata.getClusterRegion()))).build();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"build(...)");
        return (SqsAsyncClient)object;
    }

    @Provides
    @NotNull
    public final SqsAsyncBatchManager provideAWSSqsAsyncBatchManager(@NotNull SqsAsyncClient sqsAsyncClient) {
        Intrinsics.checkNotNullParameter((Object)sqsAsyncClient, (String)"sqsAsyncClient");
        SqsAsyncBatchManager sqsAsyncBatchManager = sqsAsyncClient.batchManager();
        Intrinsics.checkNotNullExpressionValue((Object)sqsAsyncBatchManager, (String)"batchManager(...)");
        return sqsAsyncBatchManager;
    }

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[ClusterType.values().length];
            try {
                nArray[ClusterType.GCP_GKE.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[ClusterType.AWS_EKS.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

