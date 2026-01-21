/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Ref$ObjectRef
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.DelayKt
 *  kotlinx.coroutines.Job
 *  kotlinx.coroutines.channels.ProducerScope
 *  kotlinx.coroutines.flow.Flow
 *  kotlinx.coroutines.flow.FlowCollector
 *  kotlinx.coroutines.flow.FlowKt
 *  kotlinx.coroutines.sync.Mutex
 *  kotlinx.coroutines.sync.MutexKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.commons.coroutine;

import com.facebook.business.cloudbridge.commons.coroutine.BatchKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.jetbrains.annotations.NotNull;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u001a<\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u00020\u0001\"\u0004\b\u0000\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00030\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007\u00f8\u0001\u0000\u00a2\u0006\u0004\b\b\u0010\t\u0082\u0002\u0007\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006\n"}, d2={"batch", "Lkotlinx/coroutines/flow/Flow;", "", "T", "duration", "Lkotlin/time/Duration;", "size", "", "batch-8Mi8wO0", "(Lkotlinx/coroutines/flow/Flow;JI)Lkotlinx/coroutines/flow/Flow;", "signals.cloudbridge.v2.libs.common.v2-common-kotlin-coroutine.jar-java17"})
public final class BatchKt {
    @NotNull
    public static final <T> Flow<List<T>> batch-8Mi8wO0(@NotNull Flow<? extends T> $this$batch_u2d8Mi8wO0, long duration, int size) {
        Intrinsics.checkNotNullParameter($this$batch_u2d8Mi8wO0, (String)"$this$batch");
        return FlowKt.channelFlow((Function2)new Function2<ProducerScope<? super List<? extends T>>, Continuation<? super Unit>, Object>($this$batch_u2d8Mi8wO0, size, duration, null){
            int label;
            private /* synthetic */ Object L$0;
            final /* synthetic */ Flow<T> $this_batch;
            final /* synthetic */ int $size;
            final /* synthetic */ long $duration;
            {
                this.$this_batch = $receiver;
                this.$size = $size;
                this.$duration = $duration;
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
                        ProducerScope $this$channelFlow = (ProducerScope)this.L$0;
                        Mutex mutex = MutexKt.Mutex$default((boolean)false, (int)1, null);
                        Ref.ObjectRef window = new Ref.ObjectRef();
                        window.element = new ArrayList<E>();
                        Ref.ObjectRef job = new Ref.ObjectRef();
                        this.label = 1;
                        Object object3 = this.$this_batch.collect(new FlowCollector(window, (Ref.ObjectRef<Job>)job, $this$channelFlow, this.$size, this.$duration, mutex){
                            final /* synthetic */ Ref.ObjectRef<List<T>> $window;
                            final /* synthetic */ Ref.ObjectRef<Job> $job;
                            final /* synthetic */ ProducerScope<List<? extends T>> $$this$channelFlow;
                            final /* synthetic */ int $size;
                            final /* synthetic */ long $duration;
                            final /* synthetic */ Mutex $mutex;
                            {
                                this.$window = $window;
                                this.$job = $job;
                                this.$$this$channelFlow = $$this$channelFlow;
                                this.$size = $size;
                                this.$duration = $duration;
                                this.$mutex = $mutex;
                            }

                            public final Object emit(T value, Continuation<? super Unit> $completion) {
                                Object object = batch.1.access$invokeSuspend$withStateEmitWindowOnTrue(this.$mutex, this.$job, this.$window, this.$$this$channelFlow, (Function0)new Function0<Boolean>(this.$window, value, this.$job, this.$$this$channelFlow, this.$size, this.$duration, this.$mutex){
                                    final /* synthetic */ Ref.ObjectRef<List<T>> $window;
                                    final /* synthetic */ T $value;
                                    final /* synthetic */ Ref.ObjectRef<Job> $job;
                                    final /* synthetic */ ProducerScope<List<? extends T>> $$this$channelFlow;
                                    final /* synthetic */ int $size;
                                    final /* synthetic */ long $duration;
                                    final /* synthetic */ Mutex $mutex;
                                    {
                                        this.$window = $window;
                                        this.$value = $value;
                                        this.$job = $job;
                                        this.$$this$channelFlow = $$this$channelFlow;
                                        this.$size = $size;
                                        this.$duration = $duration;
                                        this.$mutex = $mutex;
                                        super(0);
                                    }

                                    public final Boolean invoke() {
                                        ((List)this.$window.element).add(this.$value);
                                        Job job = (Job)this.$job.element;
                                        if (job == null) {
                                            job = BuildersKt.launch$default((CoroutineScope)((CoroutineScope)this.$$this$channelFlow), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$duration, this.$job, this.$mutex, this.$window, this.$$this$channelFlow, null){
                                                int label;
                                                final /* synthetic */ long $duration;
                                                final /* synthetic */ Ref.ObjectRef<Job> $job;
                                                final /* synthetic */ Mutex $mutex;
                                                final /* synthetic */ Ref.ObjectRef<List<T>> $window;
                                                final /* synthetic */ ProducerScope<List<? extends T>> $$this$channelFlow;
                                                {
                                                    this.$duration = $duration;
                                                    this.$job = $job;
                                                    this.$mutex = $mutex;
                                                    this.$window = $window;
                                                    this.$$this$channelFlow = $$this$channelFlow;
                                                    super(2, $completion);
                                                }

                                                /*
                                                 * Unable to fully structure code
                                                 */
                                                public final Object invokeSuspend(Object var1_1) {
                                                    var2_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                    switch (this.label) {
                                                        case 0: {
                                                            ResultKt.throwOnFailure((Object)var1_1);
                                                            this.label = 1;
                                                            v0 = DelayKt.delay-VtjQ1oo((long)this.$duration, (Continuation)((Continuation)this));
                                                            if (v0 == var2_2) {
                                                                return var2_2;
                                                            }
                                                            ** GOTO lbl13
                                                        }
                                                        case 1: {
                                                            ResultKt.throwOnFailure((Object)$result);
                                                            v0 = $result;
lbl13:
                                                            // 2 sources

                                                            this.label = 2;
                                                            v1 = batch.1.access$invokeSuspend$withStateEmitWindowOnTrue(this.$mutex, this.$job, this.$window, this.$$this$channelFlow, (Function0)new Function0<Boolean>(this.$job){
                                                                final /* synthetic */ Ref.ObjectRef<Job> $job;
                                                                {
                                                                    this.$job = $job;
                                                                    super(0);
                                                                }

                                                                public final Boolean invoke() {
                                                                    return this.$job.element != null;
                                                                }
                                                            }, (Continuation)this);
                                                            if (v1 == var2_2) {
                                                                return var2_2;
                                                            }
                                                            ** GOTO lbl21
                                                        }
                                                        case 2: {
                                                            ResultKt.throwOnFailure((Object)$result);
                                                            v1 = $result;
lbl21:
                                                            // 2 sources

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
                                            }), (int)3, null);
                                        }
                                        Job curJob2 = job;
                                        this.$job.element = curJob2;
                                        Boolean bl = ((List)this.$window.element).size() >= this.$size;
                                        boolean it = bl;
                                        boolean bl2 = false;
                                        if (it) {
                                            curJob2.cancel();
                                        }
                                        return bl;
                                    }
                                }, $completion);
                                if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                    return object;
                                }
                                return Unit.INSTANCE;
                            }
                        }, (Continuation)this);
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
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(ProducerScope<? super List<? extends T>> p1, Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }

            /*
             * WARNING - Removed try catching itself - possible behaviour change.
             * Unable to fully structure code
             */
            private static final Object invokeSuspend$withStateEmitWindowOnTrue(Mutex var0, Ref.ObjectRef<Job> var1_1, Ref.ObjectRef<List<T>> var2_2, ProducerScope<? super List<? extends T>> var3_3, Function0<Boolean> var4_4, Continuation<? super Unit> $completion) {
                if (!($completion instanceof batch.withStateEmitWindowOnTrue.1)) ** GOTO lbl-1000
                var15_6 = $completion;
                if ((var15_6.label & -2147483648) != 0) {
                    var15_6.label -= -2147483648;
                } else lbl-1000:
                // 2 sources

                {
                    $continuation = new ContinuationImpl($completion){
                        Object L$0;
                        Object L$1;
                        Object L$2;
                        Object L$3;
                        Object L$4;
                        /* synthetic */ Object result;
                        int label;

                        public final Object invokeSuspend(Object $result) {
                            this.result = $result;
                            this.label |= Integer.MIN_VALUE;
                            return batch.1.access$invokeSuspend$withStateEmitWindowOnTrue(null, null, null, null, null, (Continuation)this);
                        }
                    };
                }
                $result = $continuation.result;
                var16_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch ($continuation.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        $this$withLock_u24default$iv = mutex;
                        owner$iv = null;
                        $i$f$withLock = false;
                        $continuation.L$0 = job;
                        $continuation.L$1 = window;
                        $continuation.L$2 = $this$channelFlow;
                        $continuation.L$3 = block;
                        $continuation.L$4 = $this$withLock_u24default$iv;
                        $continuation.label = 1;
                        v0 = $this$withLock_u24default$iv.lock(owner$iv, (Continuation)$continuation);
                        if (v0 == var16_8) {
                            return var16_8;
                        }
                        ** GOTO lbl37
                    }
                    case 1: {
                        $i$f$withLock = false;
                        owner$iv = null;
                        $this$withLock_u24default$iv = (Mutex)$continuation.L$4;
                        block = (Function0)$continuation.L$3;
                        $this$channelFlow = (ProducerScope)$continuation.L$2;
                        window = (Ref.ObjectRef)$continuation.L$1;
                        job = (Ref.ObjectRef)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl37:
                        // 2 sources

                        try {
                            $i$a$-withLock$default-BatchKt$batch$1$withStateEmitWindowOnTrue$2 = false;
                            if (((Boolean)block.invoke()).booleanValue()) {
                                job.element = null;
                                var11_14 = window.element;
                                (List)var11_14;
                                $i$a$-also-BatchKt$batch$1$withStateEmitWindowOnTrue$2$1 = false;
                                window.element = new ArrayList<E>();
                                v1 = (List)var11_14;
                            } else {
                                v1 = null;
                            }
                            var13_16 = v1;
                        }
                        finally {
                            $this$withLock_u24default$iv.unlock(owner$iv);
                        }
                        var6_18 = var13_16;
                        if (var6_18 == null) break;
                        it = var6_18;
                        $i$a$-let-BatchKt$batch$1$withStateEmitWindowOnTrue$3 = false;
                        $continuation.L$0 = null;
                        $continuation.L$1 = null;
                        $continuation.L$2 = null;
                        $continuation.L$3 = null;
                        $continuation.L$4 = null;
                        $continuation.label = 2;
                        v2 = $this$channelFlow.send((Object)it, (Continuation)$continuation);
                        if (v2 == var16_8) {
                            return var16_8;
                        }
                        break;
                    }
                    case 2: {
                        $i$a$-let-BatchKt$batch$1$withStateEmitWindowOnTrue$3 = false;
                        ResultKt.throwOnFailure((Object)$result);
                        v2 = $result;
                        break;
                    }
                }
                return Unit.INSTANCE;
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public static final /* synthetic */ Object access$invokeSuspend$withStateEmitWindowOnTrue(Mutex mutex, Ref.ObjectRef job, Ref.ObjectRef window, ProducerScope $this$channelFlow, Function0 block, Continuation $completion) {
                return batch.1.invokeSuspend$withStateEmitWindowOnTrue(mutex, (Ref.ObjectRef<Job>)job, window, $this$channelFlow, (Function0<Boolean>)block, (Continuation<? super Unit>)$completion);
            }
        });
    }
}

