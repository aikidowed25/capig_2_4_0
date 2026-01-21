/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.channels.Channel
 *  kotlinx.coroutines.channels.ChannelKt
 *  kotlinx.coroutines.channels.ReceiveChannel
 *  kotlinx.coroutines.channels.SendChannel
 *  kotlinx.coroutines.flow.Flow
 *  kotlinx.coroutines.flow.FlowKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.commons.coroutine;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a8\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u001c\u0010\u0005\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0007\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006\u00a8\u0006\b"}, d2={"channelProcessor", "Lkotlinx/coroutines/channels/SendChannel;", "T", "scope", "Lkotlinx/coroutines/CoroutineScope;", "transform", "Lkotlin/Function1;", "Lkotlinx/coroutines/flow/Flow;", "signals.cloudbridge.v2.libs.common.v2-common-kotlin-coroutine.jar-java17"})
@SourceDebugExtension(value={"SMAP\nChannelProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChannelProcessor.kt\ncom/facebook/business/cloudbridge/commons/coroutine/ChannelProcessorKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,32:1\n1#2:33\n*E\n"})
public final class ChannelProcessorKt {
    @NotNull
    public static final <T> SendChannel<T> channelProcessor(@NotNull CoroutineScope scope, @NotNull Function1<? super Flow<? extends T>, ? extends Flow<?>> transform) {
        Channel channel2;
        Intrinsics.checkNotNullParameter((Object)scope, (String)"scope");
        Intrinsics.checkNotNullParameter(transform, (String)"transform");
        Channel $this$channelProcessor_u24lambda_u240 = channel2 = ChannelKt.Channel$default((int)Integer.MAX_VALUE, null, null, (int)6, null);
        boolean bl = false;
        FlowKt.launchIn((Flow)((Flow)transform.invoke((Object)FlowKt.consumeAsFlow((ReceiveChannel)((ReceiveChannel)$this$channelProcessor_u24lambda_u240)))), (CoroutineScope)scope);
        return (SendChannel)channel2;
    }
}

