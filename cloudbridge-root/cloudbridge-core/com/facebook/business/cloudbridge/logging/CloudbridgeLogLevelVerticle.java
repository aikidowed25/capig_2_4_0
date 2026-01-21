/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  ch.qos.logback.classic.Level
 *  ch.qos.logback.classic.Logger
 *  ch.qos.logback.classic.LoggerContext
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlagSet
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  io.vertx.kotlin.coroutines.CoroutineVerticle
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.SetsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.Job
 *  kotlinx.coroutines.flow.Flow
 *  kotlinx.coroutines.flow.FlowKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  org.slf4j.ILoggerFactory
 *  org.slf4j.LoggerFactory
 */
package com.facebook.business.cloudbridge.logging;

import ch.qos.logback.classic.Level;
import ch.qos.logback.classic.Logger;
import ch.qos.logback.classic.LoggerContext;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlagSet;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.logging.CloudbridgeLogLevelVerticle;
import io.vertx.kotlin.coroutines.CoroutineVerticle;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.ILoggerFactory;
import org.slf4j.LoggerFactory;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\tH\u0002J\u0018\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\nH\u0002J\u000e\u0010\u0012\u001a\u00020\u000eH\u0096@\u00a2\u0006\u0002\u0010\u0013J\u000e\u0010\u0014\u001a\u00020\u000eH\u0094@\u00a2\u0006\u0002\u0010\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016"}, d2={"Lcom/facebook/business/cloudbridge/logging/CloudbridgeLogLevelVerticle;", "Lio/vertx/kotlin/coroutines/CoroutineVerticle;", "cloudbridgeFlags", "Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;", "(Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;)V", "factory", "Lch/qos/logback/classic/LoggerContext;", "originalLevels", "", "", "Lch/qos/logback/classic/Level;", "watchJob", "Lkotlinx/coroutines/Job;", "resetLogLevel", "", "loggerName", "setLogLevel", "level", "start", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "stop", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-core.jar-java17"})
public final class CloudbridgeLogLevelVerticle
extends CoroutineVerticle {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final CloudbridgeFlags cloudbridgeFlags;
    @NotNull
    private final LoggerContext factory;
    @NotNull
    private final Map<String, Level> originalLevels;
    @Nullable
    private Job watchJob;
    @NotNull
    public static final String LOG_LEVEL_KEY = "log_level";

    @Inject
    public CloudbridgeLogLevelVerticle(@NotNull CloudbridgeFlags cloudbridgeFlags) {
        Intrinsics.checkNotNullParameter((Object)cloudbridgeFlags, (String)"cloudbridgeFlags");
        this.cloudbridgeFlags = cloudbridgeFlags;
        ILoggerFactory iLoggerFactory = LoggerFactory.getILoggerFactory();
        Intrinsics.checkNotNull((Object)iLoggerFactory, (String)"null cannot be cast to non-null type ch.qos.logback.classic.LoggerContext");
        this.factory = (LoggerContext)iLoggerFactory;
        this.originalLevels = new LinkedHashMap();
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object start(@NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof start.1)) ** GOTO lbl-1000
        var4_2 = $completion;
        if ((var4_2.label & -2147483648) != 0) {
            var4_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ CloudbridgeLogLevelVerticle this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.start((Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var5_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var2_5 = this;
                $continuation.L$0 = this;
                $continuation.L$1 = var2_5;
                $continuation.label = 1;
                v0 = this.cloudbridgeFlags.watch("log_level", (Continuation)$continuation);
                if (v0 == var5_4) {
                    return var5_4;
                }
                ** GOTO lbl25
            }
            case 1: {
                var2_5 = (CloudbridgeLogLevelVerticle)$continuation.L$1;
                this = (CloudbridgeLogLevelVerticle)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl25:
                // 2 sources

                var2_5.watchJob = FlowKt.launchIn((Flow)FlowKt.onEach((Flow)((Flow)v0), (Function2)((Function2)new Function2<CloudbridgeFlagSet, Continuation<? super Unit>, Object>(this, null){
                    int label;
                    /* synthetic */ Object L$0;
                    final /* synthetic */ CloudbridgeLogLevelVerticle this$0;
                    {
                        this.this$0 = $receiver;
                        super(2, $completion);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object object) {
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                void $this$forEach$iv;
                                void $this$forEach$iv2;
                                ResultKt.throwOnFailure((Object)object);
                                CloudbridgeFlagSet config = (CloudbridgeFlagSet)this.L$0;
                                Iterable iterable = config.getFlagNames();
                                Object object2 = this.this$0;
                                boolean $i$f$forEach = false;
                                for (T element$iv : $this$forEach$iv2) {
                                    String loggerName = (String)element$iv;
                                    boolean bl = false;
                                    Level newLevel = Level.toLevel((String)config.getString(loggerName));
                                    Intrinsics.checkNotNull((Object)newLevel);
                                    CloudbridgeLogLevelVerticle.access$setLogLevel(object2, loggerName, newLevel);
                                }
                                Set removedLoggers = SetsKt.minus(CloudbridgeLogLevelVerticle.access$getOriginalLevels$p(this.this$0).keySet(), (Iterable)config.getFlagNames());
                                object2 = removedLoggers;
                                CloudbridgeLogLevelVerticle cloudbridgeLogLevelVerticle = this.this$0;
                                boolean $i$f$forEach2 = false;
                                for (T element$iv : $this$forEach$iv) {
                                    String loggerName = (String)element$iv;
                                    boolean bl = false;
                                    CloudbridgeLogLevelVerticle.access$resetLogLevel(cloudbridgeLogLevelVerticle, loggerName);
                                }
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

                    public final Object invoke(CloudbridgeFlagSet p1, Continuation<? super Unit> p2) {
                        return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                    }
                })), (CoroutineScope)((CoroutineScope)this));
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    protected Object stop(@NotNull Continuation<? super Unit> $completion) {
        block0: {
            Job job = this.watchJob;
            if (job == null) break block0;
            job.cancel();
        }
        return Unit.INSTANCE;
    }

    private final void setLogLevel(String loggerName, Level level) {
        Logger logger = this.factory.getLogger(loggerName);
        this.originalLevels.putIfAbsent(loggerName, logger.getLevel());
        logger.setLevel(level);
    }

    private final void resetLogLevel(String loggerName) {
        block0: {
            Level level = this.originalLevels.remove(loggerName);
            if (level == null) break block0;
            Level it = level;
            boolean bl = false;
            Logger logger = this.factory.getLogger(loggerName);
            logger.setLevel(it);
        }
    }

    public static final /* synthetic */ Map access$getOriginalLevels$p(CloudbridgeLogLevelVerticle $this) {
        return $this.originalLevels;
    }

    public static final /* synthetic */ void access$setLogLevel(CloudbridgeLogLevelVerticle $this, String loggerName, Level level) {
        $this.setLogLevel(loggerName, level);
    }

    public static final /* synthetic */ void access$resetLogLevel(CloudbridgeLogLevelVerticle $this, String loggerName) {
        $this.resetLogLevel(loggerName);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/logging/CloudbridgeLogLevelVerticle$Companion;", "", "()V", "LOG_LEVEL_KEY", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

