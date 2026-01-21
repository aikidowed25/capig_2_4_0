/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.pipeline.api.vos.PipelineDataRequestVO
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  software.amazon.kinesis.processor.ShardRecordProcessor
 *  software.amazon.kinesis.processor.ShardRecordProcessorFactory
 */
package com.facebook.business.cloudbridge.dataplane.channels;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.dataplane.channels.DataBagRecordProcessor;
import com.facebook.business.pipeline.api.vos.PipelineDataRequestVO;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import software.amazon.kinesis.processor.ShardRecordProcessor;
import software.amazon.kinesis.processor.ShardRecordProcessorFactory;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\"\u0010\u0004\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0005\u00a2\u0006\u0002\u0010\nJ\b\u0010\f\u001a\u00020\rH\u0016R,\u0010\u0004\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0005X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/channels/DataBagProcessorFactory;", "Lsoftware/amazon/kinesis/processor/ShardRecordProcessorFactory;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "consumer", "Lkotlin/Function2;", "Lcom/facebook/business/pipeline/api/vos/PipelineDataRequestVO;", "Lkotlin/coroutines/Continuation;", "", "", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lkotlin/jvm/functions/Function2;)V", "Lkotlin/jvm/functions/Function2;", "shardRecordProcessor", "Lsoftware/amazon/kinesis/processor/ShardRecordProcessor;", "signals.cloudbridge.v2.apps.pipeline-app.jar-java17"})
public final class DataBagProcessorFactory
implements ShardRecordProcessorFactory {
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final Function2<PipelineDataRequestVO, Continuation<? super Unit>, Object> consumer;

    public DataBagProcessorFactory(@NotNull CloudBridgeScopes scopes, @NotNull Function2<? super PipelineDataRequestVO, ? super Continuation<? super Unit>, ? extends Object> consumer) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter(consumer, (String)"consumer");
        this.scopes = scopes;
        this.consumer = consumer;
    }

    @NotNull
    public ShardRecordProcessor shardRecordProcessor() {
        return new DataBagRecordProcessor(this.scopes, this.consumer, null, 4, null);
    }
}

