/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jdk7.AutoCloseableKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.time.Duration
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.TimeoutCancellationException
 *  kotlinx.coroutines.TimeoutKt
 *  kotlinx.coroutines.sync.Mutex
 *  kotlinx.coroutines.sync.Mutex$DefaultImpls
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.lock;

import com.facebook.business.cloudbridge.lock.LockNotAcquiredException;
import com.facebook.business.cloudbridge.lock.LockService;
import com.facebook.business.cloudbridge.lock.MariaDBLockService;
import java.lang.invoke.LambdaMetafactory;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.Instant;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import javax.inject.Inject;
import javax.sql.DataSource;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.sync.Mutex;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0004\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\u0018\u0000 &2\u00020\u0001:\u0001&B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002JO\u0010\u0011\u001a\u0002H\u0012\"\u0004\b\u0000\u0010\u00122\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u001c\u0010\u0017\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00120\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0018H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u001b\u0010\u001cJO\u0010\u001d\u001a\u0002H\u0012\"\u0004\b\u0000\u0010\u00122\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0013\u001a\u00020\u00142\u001c\u0010\u0017\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00120\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0018H\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0004\b \u0010!JG\u0010\"\u001a\u0002H\u0012\"\u0004\b\u0000\u0010\u00122\u0006\u0010\t\u001a\u00020\n2\u0006\u0010#\u001a\u00020\u00142\u001c\u0010\u0017\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00120\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0018H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0004\b$\u0010%R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006'"}, d2={"Lcom/facebook/business/cloudbridge/lock/MariaDBLockService;", "Lcom/facebook/business/cloudbridge/lock/LockService;", "dataSource", "Ljavax/sql/DataSource;", "(Ljavax/sql/DataSource;)V", "releaseDbLock", "", "connection", "Ljava/sql/Connection;", "lockKey", "", "runIntStmt", "", "stmt", "Ljava/sql/PreparedStatement;", "tryAcquireDbLock", "", "withDbLock", "T", "retryDelay", "Lkotlin/time/Duration;", "timeout", "Ljava/time/Instant;", "block", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "withDbLock-WPwdCS8", "(Ljava/lang/String;JLjava/time/Instant;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "withLock", "attemptCount", "", "withLock-1Y68eR8", "(Ljava/lang/String;IJLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "withMutexLock", "totalDurationForLock", "withMutexLock-dWUq8MI", "(Ljava/lang/String;JLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.services.lock.jar-java17"})
public final class MariaDBLockService
implements LockService {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final DataSource dataSource;
    @NotNull
    private static final String SQL_GET_LOCK = "SELECT get_lock(?, ?)";
    @NotNull
    private static final String SQL_RELEASE_LOCK = "SELECT release_lock(?)";
    @NotNull
    private static final ConcurrentHashMap<String, Mutex> mutexMap = new ConcurrentHashMap();
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public MariaDBLockService(@NotNull DataSource dataSource) {
        Intrinsics.checkNotNullParameter((Object)dataSource, (String)"dataSource");
        this.dataSource = dataSource;
    }

    @Override
    @Nullable
    public <T> Object withLock-1Y68eR8(@NotNull String lockKey, int attemptCount, long retryDelay, @NotNull Function1<? super Continuation<? super T>, ? extends Object> block, @NotNull Continuation<? super T> $completion) {
        Instant start = Instant.now();
        long totalRetryTime = Duration.times-UwyO8pc((long)retryDelay, (int)attemptCount);
        return this.withMutexLock-dWUq8MI(lockKey, totalRetryTime, (Function1)new Function1<Continuation<? super T>, Object>(start, totalRetryTime, this, lockKey, retryDelay, block, null){
            int label;
            final /* synthetic */ Instant $start;
            final /* synthetic */ long $totalRetryTime;
            final /* synthetic */ MariaDBLockService this$0;
            final /* synthetic */ String $lockKey;
            final /* synthetic */ long $retryDelay;
            final /* synthetic */ Function1<Continuation<? super T>, Object> $block;
            {
                this.$start = $start;
                this.$totalRetryTime = $totalRetryTime;
                this.this$0 = $receiver;
                this.$lockKey = $lockKey;
                this.$retryDelay = $retryDelay;
                this.$block = $block;
                super(1, $completion);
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
                        long l = this.$totalRetryTime;
                        int n = Duration.getNanosecondsComponent-impl((long)l);
                        long l2 = Duration.getInWholeSeconds-impl((long)l);
                        java.time.Duration duration = java.time.Duration.ofSeconds(l2, n);
                        Intrinsics.checkNotNullExpressionValue((Object)duration, (String)"toComponents-impl(...)");
                        Instant timeout = this.$start.plus(duration);
                        Intrinsics.checkNotNull((Object)timeout);
                        this.label = 1;
                        Object object3 = MariaDBLockService.access$withDbLock-WPwdCS8(this.this$0, this.$lockKey, this.$retryDelay, timeout, this.$block, (Continuation)this);
                        if (object3 != object2) return object3;
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object3 = $result;
                        return object3;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(Continuation<? super T> p1) {
                return (this.create(p1)).invokeSuspend(Unit.INSTANCE);
            }
        }, $completion);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     */
    private final <T> Object withMutexLock-dWUq8MI(String var1_1, long var2_2, Function1<? super Continuation<? super T>, ? extends Object> var4_3, Continuation<? super T> $completion) {
        if (!($completion instanceof withMutexLock.1)) ** GOTO lbl-1000
        var9_5 = $completion;
        if ((var9_5.label & -2147483648) != 0) {
            var9_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ MariaDBLockService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return MariaDBLockService.access$withMutexLock-dWUq8MI(this.this$0, null, 0L, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var10_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = MariaDBLockService.mutexMap.computeIfAbsent(lockKey, (Function<Object, Mutex>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, withMutexLock_dWUq8MI$lambda$0(kotlin.jvm.functions.Function1 java.lang.Object ), (Ljava/lang/Object;)Lkotlinx/coroutines/sync/Mutex;)((Function1)withMutexLock.mutex.1.INSTANCE));
                Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"computeIfAbsent(...)");
                mutex = v0;
                $continuation.L$0 = lockKey;
                $continuation.L$1 = block;
                $continuation.L$2 = mutex;
                $continuation.label = 1;
                v1 = TimeoutKt.withTimeout-KLykuaI((long)totalDurationForLock, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(mutex, null){
                    int label;
                    final /* synthetic */ Mutex $mutex;
                    {
                        this.$mutex = $mutex;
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
                                Object object3 = Mutex.DefaultImpls.lock$default((Mutex)this.$mutex, null, (Continuation)((Continuation)this), (int)1, null);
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
                }), $continuation);
                ** if (v1 != var10_7) goto lbl24
lbl23:
                // 1 sources

                return var10_7;
lbl24:
                // 1 sources

                ** GOTO lbl37
            }
            case 1: {
                mutex = (Mutex)$continuation.L$2;
                block = (Function1)$continuation.L$1;
                lockKey = (String)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
                }
                catch (TimeoutCancellationException var7_9) {
                    throw new LockNotAcquiredException("Giving up acquiring mutex lock for key " + lockKey);
                }
lbl37:
                // 3 sources

                $continuation.L$0 = mutex;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 2;
                v2 = block.invoke($continuation);
                ** if (v2 != var10_7) goto lbl45
lbl44:
                // 1 sources

                return var10_7;
lbl45:
                // 1 sources

                ** GOTO lbl52
            }
            case 2: {
                mutex = (Mutex)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v2 = $result;
lbl52:
                    // 2 sources

                    var7_10 = v2;
                    return var7_10;
                }
                catch (Throwable var7_11) {
                    throw var7_11;
                }
                finally {
                    Mutex.DefaultImpls.unlock$default((Mutex)mutex, null, (int)1, null);
                }
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Exception decompiling
     */
    private final <T> Object withDbLock-WPwdCS8(String var1_1, long var2_2, Instant var4_3, Function1<? super Continuation<? super T>, ? extends Object> var5_4, Continuation<? super T> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [2[TRYBLOCK], 6[SWITCH], 0[TRYBLOCK], 11[CATCHBLOCK], 8[CASE]], but top level block is 4[TRYBLOCK]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private final boolean tryAcquireDbLock(Connection connection, String lockKey) {
        boolean bl;
        AutoCloseable autoCloseable = connection.prepareStatement(SQL_GET_LOCK);
        Throwable throwable = null;
        try {
            boolean bl2;
            PreparedStatement stmt = (PreparedStatement)autoCloseable;
            boolean bl3 = false;
            stmt.setString(1, lockKey);
            stmt.setInt(2, 0);
            Intrinsics.checkNotNull((Object)stmt);
            Number number = this.runIntStmt(stmt);
            if (Intrinsics.areEqual((Object)number, (Object)1)) {
                bl2 = true;
            } else if (Intrinsics.areEqual((Object)number, (Object)0)) {
                logger.info("Timeout obtaining lock " + lockKey);
                bl2 = false;
            } else {
                logger.info("Error obtaining lock " + lockKey);
                bl2 = false;
            }
            bl = bl2;
        }
        catch (Throwable throwable2) {
            throwable = throwable2;
            throw throwable2;
        }
        finally {
            AutoCloseableKt.closeFinally((AutoCloseable)autoCloseable, (Throwable)throwable);
        }
        return bl;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private final void releaseDbLock(Connection connection, String lockKey) {
        AutoCloseable autoCloseable = connection.prepareStatement(SQL_RELEASE_LOCK);
        Throwable throwable = null;
        try {
            PreparedStatement stmt = (PreparedStatement)autoCloseable;
            boolean bl = false;
            stmt.setString(1, lockKey);
            Intrinsics.checkNotNull((Object)stmt);
            Number code = this.runIntStmt(stmt);
            if (Intrinsics.areEqual((Object)code, (Object)1)) {
                logger.info("Lock " + lockKey + " released");
            } else {
                logger.info("Unexpected code releasing lock " + lockKey + " : " + code);
            }
            Unit unit = Unit.INSTANCE;
        }
        catch (Throwable throwable2) {
            throwable = throwable2;
            throw throwable2;
        }
        finally {
            AutoCloseableKt.closeFinally((AutoCloseable)autoCloseable, (Throwable)throwable);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private final Number runIntStmt(PreparedStatement stmt) {
        Number number;
        AutoCloseable autoCloseable = stmt.executeQuery();
        Throwable throwable = null;
        try {
            ResultSet rs = (ResultSet)autoCloseable;
            boolean bl = false;
            rs.next();
            number = (Number)rs.getObject(1);
        }
        catch (Throwable throwable2) {
            throwable = throwable2;
            throw throwable2;
        }
        finally {
            AutoCloseableKt.closeFinally((AutoCloseable)autoCloseable, (Throwable)throwable);
        }
        return number;
    }

    private static final Mutex withMutexLock_dWUq8MI$lambda$0(Function1 $tmp0, Object p0) {
        return (Mutex)$tmp0.invoke(p0);
    }

    public static final /* synthetic */ Object access$withDbLock-WPwdCS8(MariaDBLockService $this, String lockKey, long retryDelay, Instant timeout, Function1 block, Continuation $completion) {
        return $this.withDbLock-WPwdCS8(lockKey, retryDelay, timeout, block, $completion);
    }

    public static final /* synthetic */ Object access$withMutexLock-dWUq8MI(MariaDBLockService $this, String lockKey, long totalDurationForLock, Function1 block, Continuation $completion) {
        return $this.withMutexLock-dWUq8MI(lockKey, totalDurationForLock, block, $completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/lock/MariaDBLockService$Companion;", "", "()V", "SQL_GET_LOCK", "", "SQL_RELEASE_LOCK", "logger", "Lmu/KLogger;", "mutexMap", "Ljava/util/concurrent/ConcurrentHashMap;", "Lkotlinx/coroutines/sync/Mutex;", "signals.cloudbridge.v2.services.lock.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

