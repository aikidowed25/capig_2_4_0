/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.flow.Flow
 *  kotlinx.coroutines.flow.FlowKt
 *  kotlinx.coroutines.flow.StateFlow
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.commons.coroutine;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.commons.coroutine.LazyAsync;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u001aE\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u00020\u0001\"\u0004\b\u0000\u0010\u0003*\u00020\u00042\"\u0010\u0005\u001a\u001e\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006\u00a2\u0006\u0002\u0010\n\u00a8\u0006\u000b"}, d2={"lazyStateFlow", "Lcom/facebook/business/cloudbridge/commons/coroutine/LazyAsync;", "Lkotlinx/coroutines/flow/StateFlow;", "T", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "block", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Lkotlinx/coroutines/flow/Flow;", "", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lkotlin/jvm/functions/Function1;)Lcom/facebook/business/cloudbridge/commons/coroutine/LazyAsync;", "signals.cloudbridge.v2.libs.common.v2-common-kotlin-coroutine.jar-java17"})
public final class LazyStateFlowKt {
    @NotNull
    public static final <T> LazyAsync<StateFlow<T>> lazyStateFlow(@NotNull CloudBridgeScopes $this$lazyStateFlow, @NotNull Function1<? super Continuation<? super Flow<? extends T>>, ? extends Object> block) {
        Intrinsics.checkNotNullParameter((Object)$this$lazyStateFlow, (String)"<this>");
        Intrinsics.checkNotNullParameter(block, (String)"block");
        return new LazyAsync<StateFlow<T>>((Function2)new Function2<String, Continuation<? super StateFlow<? extends T>>, Object>(block, $this$lazyStateFlow, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ Function1<Continuation<? super Flow<? extends T>>, Object> $block;
            final /* synthetic */ CloudBridgeScopes $this_lazyStateFlow;
            {
                this.$block = $block;
                this.$this_lazyStateFlow = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var3_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        name = (String)this.L$0;
                        this.L$0 = name;
                        this.label = 1;
                        v0 = this.$block.invoke((Object)this);
                        if (v0 == var3_2) {
                            return var3_2;
                        }
                        ** GOTO lbl16
                    }
                    case 1: {
                        name = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl16:
                        // 2 sources

                        this.L$0 = null;
                        this.label = 2;
                        v1 = FlowKt.stateIn((Flow)((Flow)v0), (CoroutineScope)this.$this_lazyStateFlow.newScope("LazyStateFlow(" + name + ")"), (Continuation)((Continuation)this));
                        if (v1 == var3_2) {
                            return var3_2;
                        }
                        ** GOTO lbl25
                    }
                    case 2: {
                        ResultKt.throwOnFailure((Object)$result);
                        v1 = $result;
lbl25:
                        // 2 sources

                        return v1;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(String p1, Continuation<? super StateFlow<? extends T>> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        });
    }
}

