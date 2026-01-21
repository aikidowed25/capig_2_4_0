/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Deprecated
 *  kotlin.DeprecationLevel
 *  kotlin.Metadata
 *  kotlin.ReplaceWith
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.time.DurationKt
 *  kotlin.time.DurationUnit
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.SupervisorKt
 *  kotlinx.coroutines.channels.SendChannel
 *  kotlinx.coroutines.flow.Flow
 *  kotlinx.coroutines.flow.FlowKt
 *  kotlinx.coroutines.selects.SelectClause2
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.commons.coroutine;

import com.facebook.business.cloudbridge.commons.coroutine.BatchKt;
import com.facebook.business.cloudbridge.commons.coroutine.ChannelBatchProcessorKt;
import com.facebook.business.cloudbridge.commons.coroutine.ChannelProcessorKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.selects.SelectClause2;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u00004\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u001aY\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2(\u0010\t\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\n\u00a2\u0006\u0002\u0010\u000f\u00a8\u0006\u0010"}, d2={"channelBatchProcessor", "Lkotlinx/coroutines/channels/SendChannel;", "T", "scope", "Lkotlinx/coroutines/CoroutineScope;", "maxSize", "", "periodMs", "", "process", "Lkotlin/Function2;", "", "Lkotlin/coroutines/Continuation;", "", "", "(Lkotlinx/coroutines/CoroutineScope;IJLkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/channels/SendChannel;", "signals.cloudbridge.v2.libs.common.v2-common-kotlin-coroutine.jar-java17"})
public final class ChannelBatchProcessorKt {
    @NotNull
    public static final <T> SendChannel<T> channelBatchProcessor(@NotNull CoroutineScope scope, int maxSize, long periodMs, @NotNull Function2<? super List<? extends T>, ? super Continuation<? super Unit>, ? extends Object> process) {
        Intrinsics.checkNotNullParameter((Object)scope, (String)"scope");
        Intrinsics.checkNotNullParameter(process, (String)"process");
        List pendingItems = new ArrayList();
        Object lock = new Object();
        SendChannel channel2 = (SendChannel)BuildersKt.runBlocking$default(null, (Function2)new Function2<CoroutineScope, Continuation<? super SendChannel<? super T>>, Object>(scope, periodMs, maxSize, process, null){
            int label;
            final /* synthetic */ CoroutineScope $scope;
            final /* synthetic */ long $periodMs;
            final /* synthetic */ int $maxSize;
            final /* synthetic */ Function2<List<? extends T>, Continuation<? super Unit>, Object> $process;
            {
                this.$scope = $scope;
                this.$periodMs = $periodMs;
                this.$maxSize = $maxSize;
                this.$process = $process;
                super(2, $completion);
            }

            public final Object invokeSuspend(Object object) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)object);
                        return ChannelProcessorKt.channelProcessor(this.$scope, (Function1)new Function1<Flow<? extends T>, Flow<?>>(this.$periodMs, this.$maxSize, this.$scope, this.$process){
                            final /* synthetic */ long $periodMs;
                            final /* synthetic */ int $maxSize;
                            final /* synthetic */ CoroutineScope $scope;
                            final /* synthetic */ Function2<List<? extends T>, Continuation<? super Unit>, Object> $process;
                            {
                                this.$periodMs = $periodMs;
                                this.$maxSize = $maxSize;
                                this.$scope = $scope;
                                this.$process = $process;
                                super(1);
                            }

                            public final Flow<?> invoke(Flow<? extends T> flow) {
                                Intrinsics.checkNotNullParameter(flow, (String)"flow");
                                return FlowKt.onEach(BatchKt.batch-8Mi8wO0(flow, DurationKt.toDuration((long)this.$periodMs, (DurationUnit)DurationUnit.MILLISECONDS), this.$maxSize), (Function2)((Function2)new Function2<List<? extends T>, Continuation<? super Unit>, Object>(this.$scope, this.$process, null){
                                    int label;
                                    /* synthetic */ Object L$0;
                                    final /* synthetic */ CoroutineScope $scope;
                                    final /* synthetic */ Function2<List<? extends T>, Continuation<? super Unit>, Object> $process;
                                    {
                                        this.$scope = $scope;
                                        this.$process = $process;
                                        super(2, $completion);
                                    }

                                    public final Object invokeSuspend(Object object) {
                                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                        switch (this.label) {
                                            case 0: {
                                                ResultKt.throwOnFailure((Object)object);
                                                List it = (List)this.L$0;
                                                BuildersKt.launch$default((CoroutineScope)this.$scope, (CoroutineContext)((CoroutineContext)SupervisorKt.SupervisorJob$default(null, (int)1, null)), null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$process, it, null){
                                                    int label;
                                                    final /* synthetic */ Function2<List<? extends T>, Continuation<? super Unit>, Object> $process;
                                                    final /* synthetic */ List<T> $it;
                                                    {
                                                        this.$process = $process;
                                                        this.$it = $it;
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
                                                                Object object3 = this.$process.invoke(this.$it, (Object)((Object)this));
                                                                if (object3 != object2) return Unit.INSTANCE;
                                                                return object2;
                                                            }
                                                            case 1: {
                                                                void $result;
                                                                ResultKt.throwOnFailure((Object)$result);
                                                                Object object3 = $result;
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
                                                return Unit.INSTANCE;
                                            }
                                        }
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }

                                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                        var var3_3 = new /* invalid duplicate definition of identical inner class */;
                                        var3_3.L$0 = value;
                                        return (Continuation)var3_3;
                                    }

                                    public final Object invoke(List<? extends T> p1, Continuation<? super Unit> p2) {
                                        return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                                    }
                                }));
                            }
                        });
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super SendChannel<? super T>> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }, (int)1, null);
        SendChannel wrappedChannel2 = new SendChannel<T>(channel2, lock, pendingItems){
            private final /* synthetic */ SendChannel<T> $$delegate_0;
            final /* synthetic */ SendChannel<T> $channel;
            final /* synthetic */ Object $lock;
            final /* synthetic */ List<T> $pendingItems;
            {
                this.$channel = $channel;
                this.$lock = $lock;
                this.$pendingItems = $pendingItems;
                this.$$delegate_0 = $channel;
            }

            public boolean isClosedForSend() {
                return this.$$delegate_0.isClosedForSend();
            }

            public SelectClause2<T, SendChannel<T>> getOnSend() {
                return this.$$delegate_0.getOnSend();
            }

            public boolean close(Throwable cause) {
                return this.$$delegate_0.close(cause);
            }

            public void invokeOnClose(Function1<? super Throwable, Unit> handler) {
                Intrinsics.checkNotNullParameter(handler, (String)"handler");
                this.$$delegate_0.invokeOnClose(handler);
            }

            @Deprecated(message="Deprecated in the favour of 'trySend' method", replaceWith=@ReplaceWith(expression="trySend(element).isSuccess", imports={}), level=DeprecationLevel.ERROR)
            public boolean offer(T element) {
                return this.$$delegate_0.offer(element);
            }

            public Object trySend-JP2dKIU(T element) {
                return this.$$delegate_0.trySend-JP2dKIU(element);
            }

            /*
             * WARNING - Removed try catching itself - possible behaviour change.
             */
            public Object send(T element, Continuation<? super Unit> $completion) {
                Object object = this.$lock;
                List<T> list = this.$pendingItems;
                Object object2 = object;
                synchronized (object2) {
                    boolean bl = false;
                    boolean bl2 = list.add(element);
                }
                Object object3 = this.$channel.send(element, $completion);
                if (object3 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return object3;
                }
                return Unit.INSTANCE;
            }
        };
        return new SendChannel<T>(wrappedChannel2, lock, process, pendingItems){
            private final /* synthetic */ channelBatchProcessor.wrappedChannel.1 $$delegate_0;
            final /* synthetic */ channelBatchProcessor.wrappedChannel.1 $wrappedChannel;
            final /* synthetic */ Object $lock;
            final /* synthetic */ Function2<List<? extends T>, Continuation<? super Unit>, Object> $process;
            final /* synthetic */ List<T> $pendingItems;
            {
                this.$wrappedChannel = $wrappedChannel;
                this.$lock = $lock;
                this.$process = $process;
                this.$pendingItems = $pendingItems;
                this.$$delegate_0 = $wrappedChannel;
            }

            public boolean isClosedForSend() {
                return this.$$delegate_0.isClosedForSend();
            }

            public SelectClause2<T, SendChannel<T>> getOnSend() {
                return this.$$delegate_0.getOnSend();
            }

            public void invokeOnClose(Function1<? super Throwable, Unit> handler) {
                Intrinsics.checkNotNullParameter(handler, (String)"handler");
                this.$$delegate_0.invokeOnClose(handler);
            }

            @Deprecated(message="Deprecated in the favour of 'trySend' method", replaceWith=@ReplaceWith(expression="trySend(element).isSuccess", imports={}), level=DeprecationLevel.ERROR)
            public boolean offer(T element) {
                return this.$$delegate_0.offer(element);
            }

            public Object send(T element, Continuation<? super Unit> $completion) {
                return this.$$delegate_0.send(element, $completion);
            }

            public Object trySend-JP2dKIU(T element) {
                return this.$$delegate_0.trySend-JP2dKIU(element);
            }

            public boolean close(Throwable cause) {
                BuildersKt.runBlocking$default(null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$lock, this.$process, this.$pendingItems, null){
                    int label;
                    final /* synthetic */ Object $lock;
                    final /* synthetic */ Function2<List<? extends T>, Continuation<? super Unit>, Object> $process;
                    final /* synthetic */ List<T> $pendingItems;
                    {
                        this.$lock = $lock;
                        this.$process = $process;
                        this.$pendingItems = $pendingItems;
                        super(2, $completion);
                    }

                    /*
                     * WARNING - Removed try catching itself - possible behaviour change.
                     * WARNING - void declaration
                     * Enabled force condition propagation
                     * Lifted jumps to return sites
                     */
                    public final Object invokeSuspend(Object object) {
                        Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                List list;
                                ResultKt.throwOnFailure((Object)object);
                                Object object3 = this.$lock;
                                List<T> list2 = this.$pendingItems;
                                Object object4 = object3;
                                synchronized (object4) {
                                    boolean bl = false;
                                    List copy = CollectionsKt.toList((Iterable)list2);
                                    list2.clear();
                                    list = copy;
                                }
                                List remaining = list;
                                if (!(!((Collection)remaining).isEmpty())) return Unit.INSTANCE;
                                this.label = 1;
                                Object object5 = this.$process.invoke((Object)remaining, (Object)((Object)this));
                                if (object5 != object2) return Unit.INSTANCE;
                                return object2;
                            }
                            case 1: {
                                void $result;
                                ResultKt.throwOnFailure((Object)$result);
                                Object object5 = $result;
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
                }), (int)1, null);
                return this.$wrappedChannel.close(cause);
            }
        };
    }
}

