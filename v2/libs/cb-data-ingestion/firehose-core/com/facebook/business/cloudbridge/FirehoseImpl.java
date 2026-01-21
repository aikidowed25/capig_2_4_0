/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.audience.infra.CloudResourcesInfo
 *  com.facebook.business.cloudbridge.Firehose
 *  com.facebook.business.cloudbridge.FirehoseConfig
 *  com.facebook.business.cloudbridge.FirehoseResponseStatus
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  javax.inject.Inject
 *  kotlin.Lazy
 *  kotlin.LazyKt
 *  kotlin.Metadata
 *  kotlin.NotImplementedError
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  software.amazon.awssdk.auth.credentials.AwsCredentialsProvider
 *  software.amazon.awssdk.auth.credentials.DefaultCredentialsProvider
 *  software.amazon.awssdk.core.SdkBytes
 *  software.amazon.awssdk.regions.Region
 *  software.amazon.awssdk.services.firehose.FirehoseClient
 *  software.amazon.awssdk.services.firehose.FirehoseClientBuilder
 *  software.amazon.awssdk.services.firehose.model.FirehoseRequest
 *  software.amazon.awssdk.services.firehose.model.PutRecordBatchRequest
 *  software.amazon.awssdk.services.firehose.model.PutRecordBatchResponse
 *  software.amazon.awssdk.services.firehose.model.PutRecordRequest
 *  software.amazon.awssdk.services.firehose.model.PutRecordResponse
 *  software.amazon.awssdk.services.firehose.model.Record
 */
package com.facebook.business.cloudbridge;

import com.facebook.business.audience.infra.CloudResourcesInfo;
import com.facebook.business.cloudbridge.Firehose;
import com.facebook.business.cloudbridge.FirehoseConfig;
import com.facebook.business.cloudbridge.FirehoseImpl;
import com.facebook.business.cloudbridge.FirehoseResponseStatus;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import software.amazon.awssdk.auth.credentials.AwsCredentialsProvider;
import software.amazon.awssdk.auth.credentials.DefaultCredentialsProvider;
import software.amazon.awssdk.core.SdkBytes;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.firehose.FirehoseClient;
import software.amazon.awssdk.services.firehose.FirehoseClientBuilder;
import software.amazon.awssdk.services.firehose.model.FirehoseRequest;
import software.amazon.awssdk.services.firehose.model.PutRecordBatchRequest;
import software.amazon.awssdk.services.firehose.model.PutRecordBatchResponse;
import software.amazon.awssdk.services.firehose.model.PutRecordRequest;
import software.amazon.awssdk.services.firehose.model.PutRecordResponse;
import software.amazon.awssdk.services.firehose.model.Record;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\u0018\u0000 \u001b2\u00020\u00012\u00020\u0002:\u0001\u001bB\u0017\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007B\r\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\b\u0010\u0011\u001a\u00020\u0012H\u0016J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0096@\u00a2\u0006\u0002\u0010\u0017J\u001c\u0010\u0018\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0019H\u0096@\u00a2\u0006\u0002\u0010\u001aR\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001c"}, d2={"Lcom/facebook/business/cloudbridge/FirehoseImpl;", "Lcom/facebook/business/cloudbridge/Firehose;", "Ljava/lang/AutoCloseable;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "cloudResourcesInfo", "Lcom/facebook/business/audience/infra/CloudResourcesInfo;", "(Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/audience/infra/CloudResourcesInfo;)V", "firehoseConfig", "Lcom/facebook/business/cloudbridge/FirehoseConfig;", "(Lcom/facebook/business/cloudbridge/FirehoseConfig;)V", "firehoseClient", "Lsoftware/amazon/awssdk/services/firehose/FirehoseClient;", "getFirehoseClient", "()Lsoftware/amazon/awssdk/services/firehose/FirehoseClient;", "firehoseClient$delegate", "Lkotlin/Lazy;", "close", "", "putRecord", "Lcom/facebook/business/cloudbridge/FirehoseResponseStatus;", "data", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "putRecordBatch", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.libs.cb-data-ingestion.firehose-core.jar-java17"})
@SourceDebugExtension(value={"SMAP\nFirehoseImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FirehoseImpl.kt\ncom/facebook/business/cloudbridge/FirehoseImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,126:1\n1557#2:127\n1628#2,3:128\n*S KotlinDebug\n*F\n+ 1 FirehoseImpl.kt\ncom/facebook/business/cloudbridge/FirehoseImpl\n*L\n103#1:127\n103#1:128,3\n*E\n"})
public final class FirehoseImpl
implements Firehose,
AutoCloseable {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final FirehoseConfig firehoseConfig;
    @NotNull
    private final Lazy firehoseClient$delegate;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    public FirehoseImpl(@NotNull FirehoseConfig firehoseConfig) {
        Intrinsics.checkNotNullParameter((Object)firehoseConfig, (String)"firehoseConfig");
        this.firehoseConfig = firehoseConfig;
        this.firehoseClient$delegate = LazyKt.lazy((Function0)((Function0)new Function0<FirehoseClient>(this){
            final /* synthetic */ FirehoseImpl this$0;
            {
                this.this$0 = $receiver;
                super(0);
            }

            public final FirehoseClient invoke() {
                return (FirehoseClient)((FirehoseClientBuilder)((FirehoseClientBuilder)FirehoseClient.builder().region(Region.of((String)FirehoseImpl.access$getFirehoseConfig$p(this.this$0).getRegion()))).credentialsProvider((AwsCredentialsProvider)DefaultCredentialsProvider.create())).build();
            }
        }));
    }

    @Inject
    public FirehoseImpl(@NotNull ClusterMetadata clusterMetadata, @NotNull CloudResourcesInfo cloudResourcesInfo) {
        String string;
        FirehoseImpl firehoseImpl;
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)cloudResourcesInfo, (String)"cloudResourcesInfo");
        FirehoseImpl firehoseImpl2 = this;
        try {
            firehoseImpl = firehoseImpl2;
            string = cloudResourcesInfo.getAudienceDeliveryStreamName();
        }
        catch (NotImplementedError notImplementedError) {
            firehoseImpl = firehoseImpl2;
            logger.error((Function0)1.INSTANCE);
            string = null;
        }
        String string2 = clusterMetadata.getClusterRegion();
        String string3 = string;
        firehoseImpl(new FirehoseConfig(string3, string2));
    }

    private final FirehoseClient getFirehoseClient() {
        Lazy lazy = this.firehoseClient$delegate;
        Object object = lazy.getValue();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"getValue(...)");
        return (FirehoseClient)object;
    }

    @Nullable
    public Object putRecord(@NotNull String data, @NotNull Continuation<? super FirehoseResponseStatus> $completion) {
        if (this.firehoseConfig.getDeliveryStreamName() == null) {
            logger.error((Function0)putRecord.2.INSTANCE);
            return FirehoseResponseStatus.FAILED;
        }
        FirehoseRequest firehoseRequest = PutRecordRequest.builder().deliveryStreamName(this.firehoseConfig.getDeliveryStreamName()).record((Record)Record.builder().data(SdkBytes.fromUtf8String((String)data)).build()).build();
        Intrinsics.checkNotNullExpressionValue((Object)firehoseRequest, (String)"build(...)");
        PutRecordRequest request = (PutRecordRequest)firehoseRequest;
        PutRecordResponse response = this.getFirehoseClient().putRecord(request);
        if (response.sdkHttpResponse().statusCode() == 200) {
            return FirehoseResponseStatus.SUCCESS;
        }
        logger.error((Function0)new Function0<Object>(response, this){
            final /* synthetic */ PutRecordResponse $response;
            final /* synthetic */ FirehoseImpl this$0;
            {
                this.$response = $response;
                this.this$0 = $receiver;
                super(0);
            }

            public final Object invoke() {
                return "Failed to send data to Firehose: " + this.$response.sdkHttpResponse().statusCode() + ", Delivery Stream: " + FirehoseImpl.access$getFirehoseConfig$p(this.this$0).getDeliveryStreamName();
            }
        });
        return FirehoseResponseStatus.FAILED;
    }

    /*
     * WARNING - void declaration
     */
    @Nullable
    public Object putRecordBatch(@NotNull List<String> data, @NotNull Continuation<? super FirehoseResponseStatus> $completion) {
        void $this$mapTo$iv$iv;
        if (this.firehoseConfig.getDeliveryStreamName() == null) {
            logger.error((Function0)putRecordBatch.2.INSTANCE);
            return FirehoseResponseStatus.FAILED;
        }
        Iterable $this$map$iv = data;
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void item;
            String string = (String)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add((Record)Record.builder().data(SdkBytes.fromUtf8String((String)item)).build());
        }
        List records = (List)destination$iv$iv;
        PutRecordBatchRequest request = (PutRecordBatchRequest)PutRecordBatchRequest.builder().deliveryStreamName(this.firehoseConfig.getDeliveryStreamName()).records((Collection)records).build();
        PutRecordBatchResponse response = this.getFirehoseClient().putRecordBatch(request);
        if (response.sdkHttpResponse().statusCode() == 200) {
            return FirehoseResponseStatus.SUCCESS;
        }
        logger.error((Function0)new Function0<Object>(response, this){
            final /* synthetic */ PutRecordBatchResponse $response;
            final /* synthetic */ FirehoseImpl this$0;
            {
                this.$response = $response;
                this.this$0 = $receiver;
                super(0);
            }

            public final Object invoke() {
                return "Failed to send data to Firehose: " + this.$response.sdkHttpResponse().statusCode() + ", Delivery Stream: " + FirehoseImpl.access$getFirehoseConfig$p(this.this$0).getDeliveryStreamName();
            }
        });
        return FirehoseResponseStatus.FAILED;
    }

    @Override
    public void close() {
        this.getFirehoseClient().close();
    }

    public static final /* synthetic */ FirehoseConfig access$getFirehoseConfig$p(FirehoseImpl $this) {
        return $this.firehoseConfig;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/FirehoseImpl$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.libs.cb-data-ingestion.firehose-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

