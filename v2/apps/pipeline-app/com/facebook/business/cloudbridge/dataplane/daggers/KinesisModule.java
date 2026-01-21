/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  dagger.Module
 *  dagger.Provides
 *  javax.inject.Named
 *  kotlin.Metadata
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  software.amazon.awssdk.auth.credentials.AwsCredentialsProvider
 *  software.amazon.awssdk.auth.credentials.DefaultCredentialsProvider
 *  software.amazon.awssdk.awscore.client.builder.AwsClientBuilder
 *  software.amazon.awssdk.services.cloudwatch.CloudWatchAsyncClient
 *  software.amazon.awssdk.services.cloudwatch.CloudWatchAsyncClientBuilder
 *  software.amazon.awssdk.services.dynamodb.DynamoDbAsyncClient
 *  software.amazon.awssdk.services.dynamodb.DynamoDbAsyncClientBuilder
 *  software.amazon.awssdk.services.kinesis.KinesisAsyncClient
 *  software.amazon.awssdk.services.kinesis.KinesisAsyncClientBuilder
 */
package com.facebook.business.cloudbridge.dataplane.daggers;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.dataplane.channels.KinesisPipelineEmitter;
import com.facebook.business.cloudbridge.dataplane.channels.KinesisPipelineImplTopic;
import com.facebook.business.cloudbridge.dataplane.daggers.KinesisModule;
import dagger.Module;
import dagger.Provides;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import software.amazon.awssdk.auth.credentials.AwsCredentialsProvider;
import software.amazon.awssdk.auth.credentials.DefaultCredentialsProvider;
import software.amazon.awssdk.awscore.client.builder.AwsClientBuilder;
import software.amazon.awssdk.services.cloudwatch.CloudWatchAsyncClient;
import software.amazon.awssdk.services.cloudwatch.CloudWatchAsyncClientBuilder;
import software.amazon.awssdk.services.dynamodb.DynamoDbAsyncClient;
import software.amazon.awssdk.services.dynamodb.DynamoDbAsyncClientBuilder;
import software.amazon.awssdk.services.kinesis.KinesisAsyncClient;
import software.amazon.awssdk.services.kinesis.KinesisAsyncClientBuilder;

@Module
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007J\b\u0010\u0005\u001a\u00020\u0006H\u0007J\b\u0010\u0007\u001a\u00020\bH\u0007J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\bH\u0007J(\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0004H\u0007\u00a8\u0006\u0013"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/daggers/KinesisModule;", "", "()V", "provideCloudWatchAsyncClientBuilder", "Lsoftware/amazon/awssdk/services/cloudwatch/CloudWatchAsyncClientBuilder;", "provideDynamoDbAsyncClientBuilder", "Lsoftware/amazon/awssdk/services/dynamodb/DynamoDbAsyncClientBuilder;", "provideKinesisAsyncClientBuilder", "Lsoftware/amazon/awssdk/services/kinesis/KinesisAsyncClientBuilder;", "providesKinesisMainPipelineEmitter", "Lcom/facebook/business/cloudbridge/dataplane/channels/KinesisPipelineEmitter;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "kinesisAsyncClientBuilder", "providesKinesisMainPipelineTopic", "Lcom/facebook/business/cloudbridge/dataplane/channels/KinesisPipelineImplTopic;", "dynamoDbAsyncClientBuilder", "cloudWatchAsyncClientBuilder", "Companion", "signals.cloudbridge.v2.apps.pipeline-app.jar-java17"})
public final class KinesisModule {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);
    @NotNull
    public static final String KINESIS_FALLBACK_STREAM_NAME = "DataBagStream-dev";

    @Provides
    @NotNull
    public final KinesisAsyncClientBuilder provideKinesisAsyncClientBuilder() {
        AwsClientBuilder awsClientBuilder = KinesisAsyncClient.builder().credentialsProvider((AwsCredentialsProvider)DefaultCredentialsProvider.create());
        Intrinsics.checkNotNullExpressionValue((Object)awsClientBuilder, (String)"credentialsProvider(...)");
        return (KinesisAsyncClientBuilder)awsClientBuilder;
    }

    @Provides
    @NotNull
    public final DynamoDbAsyncClientBuilder provideDynamoDbAsyncClientBuilder() {
        AwsClientBuilder awsClientBuilder = DynamoDbAsyncClient.builder().credentialsProvider((AwsCredentialsProvider)DefaultCredentialsProvider.create());
        Intrinsics.checkNotNullExpressionValue((Object)awsClientBuilder, (String)"credentialsProvider(...)");
        return (DynamoDbAsyncClientBuilder)awsClientBuilder;
    }

    @Provides
    @NotNull
    public final CloudWatchAsyncClientBuilder provideCloudWatchAsyncClientBuilder() {
        AwsClientBuilder awsClientBuilder = CloudWatchAsyncClient.builder().credentialsProvider((AwsCredentialsProvider)DefaultCredentialsProvider.create());
        Intrinsics.checkNotNullExpressionValue((Object)awsClientBuilder, (String)"credentialsProvider(...)");
        return (CloudWatchAsyncClientBuilder)awsClientBuilder;
    }

    @Provides
    @Named(value="KinesisEmitter")
    @NotNull
    public final KinesisPipelineEmitter providesKinesisMainPipelineEmitter(@NotNull CloudBridgeScopes scopes, @NotNull KinesisAsyncClientBuilder kinesisAsyncClientBuilder) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)kinesisAsyncClientBuilder, (String)"kinesisAsyncClientBuilder");
        Object object = kinesisAsyncClientBuilder.build();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"build(...)");
        return new KinesisPipelineEmitter(scopes, KINESIS_FALLBACK_STREAM_NAME, (KinesisAsyncClient)object);
    }

    @Provides
    @Named(value="KinesisTopic")
    @NotNull
    public final KinesisPipelineImplTopic providesKinesisMainPipelineTopic(@NotNull CloudBridgeScopes scopes, @NotNull KinesisAsyncClientBuilder kinesisAsyncClientBuilder, @NotNull DynamoDbAsyncClientBuilder dynamoDbAsyncClientBuilder, @NotNull CloudWatchAsyncClientBuilder cloudWatchAsyncClientBuilder) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)kinesisAsyncClientBuilder, (String)"kinesisAsyncClientBuilder");
        Intrinsics.checkNotNullParameter((Object)dynamoDbAsyncClientBuilder, (String)"dynamoDbAsyncClientBuilder");
        Intrinsics.checkNotNullParameter((Object)cloudWatchAsyncClientBuilder, (String)"cloudWatchAsyncClientBuilder");
        Object object = kinesisAsyncClientBuilder.build();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"build(...)");
        KinesisAsyncClient kinesisAsyncClient = (KinesisAsyncClient)object;
        Object object2 = dynamoDbAsyncClientBuilder.build();
        Intrinsics.checkNotNullExpressionValue((Object)object2, (String)"build(...)");
        DynamoDbAsyncClient dynamoDbAsyncClient = (DynamoDbAsyncClient)object2;
        Object object3 = cloudWatchAsyncClientBuilder.build();
        Intrinsics.checkNotNullExpressionValue((Object)object3, (String)"build(...)");
        return new KinesisPipelineImplTopic(scopes, KINESIS_FALLBACK_STREAM_NAME, kinesisAsyncClient, dynamoDbAsyncClient, (CloudWatchAsyncClient)object3);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/daggers/KinesisModule$Companion;", "", "()V", "KINESIS_FALLBACK_STREAM_NAME", "", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.apps.pipeline-app.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

