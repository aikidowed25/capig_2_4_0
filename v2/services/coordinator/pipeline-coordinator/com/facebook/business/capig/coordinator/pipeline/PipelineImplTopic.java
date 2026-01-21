/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.pipeline.api.vos.PipelineDataRequestVO
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.jvm.functions.Function2
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.capig.coordinator.pipeline;

import com.facebook.business.pipeline.api.vos.PipelineDataRequestVO;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u00e6\u0080\u0001\u0018\u00002\u00020\u0001J1\u0010\u0002\u001a\u00020\u00032\"\u0010\u0004\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005H&\u00a2\u0006\u0002\u0010\t\u00a8\u0006\n"}, d2={"Lcom/facebook/business/capig/coordinator/pipeline/PipelineImplTopic;", "", "subscribe", "Ljava/lang/AutoCloseable;", "consumer", "Lkotlin/Function2;", "Lcom/facebook/business/pipeline/api/vos/PipelineDataRequestVO;", "Lkotlin/coroutines/Continuation;", "", "(Lkotlin/jvm/functions/Function2;)Ljava/lang/AutoCloseable;", "signals.cloudbridge.v2.services.coordinator.pipeline-coordinator.jar-java17"})
public interface PipelineImplTopic {
    @NotNull
    public AutoCloseable subscribe(@NotNull Function2<? super PipelineDataRequestVO, ? super Continuation<? super Unit>, ? extends Object> var1);
}

