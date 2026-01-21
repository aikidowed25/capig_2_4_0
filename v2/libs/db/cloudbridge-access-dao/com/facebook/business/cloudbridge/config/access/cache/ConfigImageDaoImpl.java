/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.extension.service.meters.MetersTimer
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.config.access.ConfigEntry
 *  com.facebook.business.cloudbridge.config.access.ConfigImageAccessPatterns
 *  com.facebook.business.cloudbridge.dao.cache.ConfigImage
 *  com.facebook.business.cloudbridge.dao.cache.ConfigImageDao
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTracker
 *  com.facebook.business.cloudbridge.metrics.UsageTracker
 *  io.micrometer.core.instrument.Timer$Sample
 *  javax.inject.Inject
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.sequences.Sequence
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.Dispatchers
 *  kotlinx.coroutines.Job
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.config.access.cache;

import com.facebook.business.capig.extension.service.meters.MetersTimer;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.config.access.ConfigEntry;
import com.facebook.business.cloudbridge.config.access.ConfigImageAccessPatterns;
import com.facebook.business.cloudbridge.config.access.cache.ConfigImageDaoImpl;
import com.facebook.business.cloudbridge.config.access.cache.ConfigImageDaoImplKt;
import com.facebook.business.cloudbridge.dao.cache.ConfigImage;
import com.facebook.business.cloudbridge.dao.cache.ConfigImageDao;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTracker;
import com.facebook.business.cloudbridge.metrics.UsageTracker;
import io.micrometer.core.instrument.Timer;
import java.util.concurrent.CancellationException;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Singleton
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ(\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u0016H\u0096@\u00a2\u0006\u0002\u0010\u0019J\u000e\u0010\t\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\u001aJ\b\u0010\u001b\u001a\u00020\u001cH\u0016J\u000e\u0010\u001d\u001a\u00020\nH\u0082@\u00a2\u0006\u0002\u0010\u001aR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001f"}, d2={"Lcom/facebook/business/cloudbridge/config/access/cache/ConfigImageDaoImpl;", "Lcom/facebook/business/cloudbridge/dao/cache/ConfigImageDao;", "configImageAccessPatterns", "Lcom/facebook/business/cloudbridge/config/access/ConfigImageAccessPatterns;", "metrics", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;", "cloudBridgeScopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "(Lcom/facebook/business/cloudbridge/config/access/ConfigImageAccessPatterns;Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;)V", "configImage", "Lcom/facebook/business/cloudbridge/dao/cache/ConfigImage;", "loadConfigImageJob", "Lkotlinx/coroutines/Job;", "loadConfigImageTracker", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker;", "loadFailure", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "applyConfigChange", "", "pk", "", "sk", "jsonValue", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isConfigImageLoadSuccessful", "", "loadConfigImage", "Companion", "signals.cloudbridge.v2.libs.db.cloudbridge-access-dao.jar-java17"})
@SourceDebugExtension(value={"SMAP\nConfigImageDaoImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConfigImageDaoImpl.kt\ncom/facebook/business/cloudbridge/config/access/cache/ConfigImageDaoImpl\n+ 2 CloudbridgeMetricsTracker.kt\ncom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker\n+ 3 MetersTimer.kt\ncom/facebook/business/capig/extension/service/meters/MetersTimer\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,132:1\n59#2,2:133\n61#2:138\n62#2,2:142\n66#2:145\n55#3,3:135\n59#3:144\n1#4:139\n1#4:146\n1317#5,2:140\n*S KotlinDebug\n*F\n+ 1 ConfigImageDaoImpl.kt\ncom/facebook/business/cloudbridge/config/access/cache/ConfigImageDaoImpl\n*L\n55#1:133,2\n55#1:138\n55#1:142,2\n55#1:145\n55#1:135,3\n55#1:144\n55#1:139\n59#1:140,2\n*E\n"})
public final class ConfigImageDaoImpl
implements ConfigImageDao {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final ConfigImageAccessPatterns configImageAccessPatterns;
    @NotNull
    private final CloudBridgeScopes cloudBridgeScopes;
    @NotNull
    private final CoroutineScope scope;
    @NotNull
    private final CloudbridgeMetricsTracker loadConfigImageTracker;
    private ConfigImage configImage;
    @Nullable
    private Throwable loadFailure;
    @NotNull
    private final Job loadConfigImageJob;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public ConfigImageDaoImpl(@NotNull ConfigImageAccessPatterns configImageAccessPatterns, @NotNull CloudbridgeMetrics metrics, @NotNull CloudBridgeScopes cloudBridgeScopes) {
        Intrinsics.checkNotNullParameter((Object)configImageAccessPatterns, (String)"configImageAccessPatterns");
        Intrinsics.checkNotNullParameter((Object)metrics, (String)"metrics");
        Intrinsics.checkNotNullParameter((Object)cloudBridgeScopes, (String)"cloudBridgeScopes");
        this.configImageAccessPatterns = configImageAccessPatterns;
        this.cloudBridgeScopes = cloudBridgeScopes;
        this.scope = this.cloudBridgeScopes.newScope("ConfigImageDao");
        this.loadConfigImageTracker = metrics.tracker("db_dao_get_ConfigImageDaoImpl", true);
        logger.info("Initializing ConfigImageDaoImpl");
        this.loadConfigImageJob = BuildersKt.launch$default((CoroutineScope)this.scope, (CoroutineContext)((CoroutineContext)Dispatchers.getIO()), null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null){
            Object L$0;
            int label;
            final /* synthetic */ ConfigImageDaoImpl this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var4_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        var3_3 = this.this$0;
                        this.L$0 = var3_3;
                        this.label = 1;
                        v0 = ConfigImageDaoImpl.access$loadConfigImage(this.this$0, (Continuation)this);
                        ** if (v0 != var4_2) goto lbl13
lbl12:
                        // 1 sources

                        return var4_2;
lbl13:
                        // 1 sources

                        ** GOTO lbl20
                    }
                    case 1: {
                        var3_3 = (ConfigImageDaoImpl)this.L$0;
                        try {
                            ResultKt.throwOnFailure((Object)$result);
                            v0 = $result;
lbl20:
                            // 2 sources

                            ConfigImageDaoImpl.access$setConfigImage$p(var3_3, (ConfigImage)v0);
                        }
                        catch (CancellationException e) {
                            ConfigImageDaoImpl.access$setLoadFailure$p(this.this$0, e);
                            ConfigImageDaoImpl.access$getLogger$cp().warn("loadConfigImage was cancelled: " + e.getMessage(), (Throwable)e);
                        }
                        catch (Exception e) {
                            ConfigImageDaoImpl.access$setLoadFailure$p(this.this$0, e);
                            ConfigImageDaoImpl.access$getLogger$cp().error("Error loadConfigImage: " + e.getMessage(), (Throwable)e);
                        }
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
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private final Object loadConfigImage(Continuation<? super ConfigImage> $completion) {
        Sequence allRecords;
        ConfigImage configImage2;
        ConfigImage configImage3;
        CloudbridgeMetricsTracker this_$iv = this.loadConfigImageTracker;
        boolean $i$f$track = false;
        if (((Boolean)this_$iv.isEnabled().invoke()).booleanValue()) {
            MetersTimer this_$iv$iv = this_$iv.getMeters().timer();
            boolean $i$f$record = false;
            Timer.Sample sample$iv$iv = this_$iv$iv.start();
            try {
                Object object;
                boolean bl = false;
                Object object2 = this_$iv;
                try {
                    Sequence allRecords2;
                    ConfigImage configImage4;
                    CloudbridgeMetricsTracker $this$track_u24lambda_u242_u24lambda_u240$iv = object2;
                    boolean bl2 = false;
                    CloudbridgeMetricsTracker it = UsageTracker.constructor-impl((CloudbridgeMetricsTracker)$this$track_u24lambda_u242_u24lambda_u240$iv);
                    boolean bl3 = false;
                    ConfigImage image = configImage4 = new ConfigImage(null, null, 3, null);
                    boolean bl4 = false;
                    int rows = 0;
                    Sequence $this$forEach$iv = allRecords2 = this.configImageAccessPatterns.getAllPipelineRows();
                    boolean $i$f$forEach = false;
                    for (Object element$iv : $this$forEach$iv) {
                        ConfigEntry it2 = (ConfigEntry)element$iv;
                        boolean bl5 = false;
                        ConfigImageDaoImplKt.access$applyConfigChange(image, it2.getPk(), it2.getSk(), it2.getValue());
                        ++rows;
                    }
                    logger.info("Loaded initial cache image [rows=" + rows + "]");
                    object = Result.constructor-impl((Object)configImage4);
                }
                catch (Throwable bl2) {
                    object = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)bl2));
                }
                object2 = object;
                Throwable throwable = Result.exceptionOrNull-impl((Object)object2);
                if (throwable != null) {
                    Throwable it$iv = throwable;
                    boolean bl6 = false;
                    this_$iv.getMeters().errorCounter().increment();
                }
                ResultKt.throwOnFailure((Object)object2);
                Object object3 = object2;
                configImage3 = object3;
            }
            finally {
                this_$iv$iv.stop(sample$iv$iv);
            }
        }
        CloudbridgeMetricsTracker it = CloudbridgeMetricsTracker.Companion.getNULL_USAGE-0FyfaWo();
        boolean bl = false;
        ConfigImage image = configImage2 = new ConfigImage(null, null, 3, null);
        boolean bl7 = false;
        int rows = 0;
        Sequence $this$forEach$iv = allRecords = this.configImageAccessPatterns.getAllPipelineRows();
        boolean $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            ConfigEntry it3 = (ConfigEntry)element$iv;
            boolean bl8 = false;
            ConfigImageDaoImplKt.access$applyConfigChange(image, it3.getPk(), it3.getSk(), it3.getValue());
            ++rows;
        }
        logger.info("Loaded initial cache image [rows=" + rows + "]");
        configImage3 = configImage2;
        return configImage3;
    }

    @Nullable
    public Object applyConfigChange(@NotNull String pk, @NotNull String sk, @Nullable String jsonValue, @NotNull Continuation<? super Unit> $completion) {
        ConfigImage configImage2 = this.configImage;
        if (configImage2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException((String)"configImage");
            configImage2 = null;
        }
        ConfigImage image = configImage2;
        ConfigImageDaoImplKt.access$applyConfigChange(image, pk, sk, jsonValue);
        return Unit.INSTANCE;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object configImage(@NotNull Continuation<? super ConfigImage> $completion) {
        if (!($completion instanceof configImage.1)) ** GOTO lbl-1000
        var5_2 = $completion;
        if ((var5_2.label & -2147483648) != 0) {
            var5_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ ConfigImageDaoImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.configImage((Continuation<? super ConfigImage>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var6_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.loadConfigImageJob.join((Continuation)$continuation);
                if (v0 == var6_4) {
                    return var6_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (ConfigImageDaoImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                v1 = this.loadFailure;
                if (v1 != null) {
                    it = v1;
                    $i$a$-let-ConfigImageDaoImpl$configImage$2 = false;
                    throw it;
                }
                v2 = this.configImage;
                if (v2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException((String)"configImage");
                    v2 = null;
                }
                return v2;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public boolean isConfigImageLoadSuccessful() {
        boolean isCompleted = this.loadConfigImageJob.isCompleted();
        boolean isCancelled = this.loadConfigImageJob.isCancelled();
        boolean hasFailure = this.loadFailure != null;
        boolean isSuccessful = isCompleted && !isCancelled && !hasFailure;
        return isSuccessful;
    }

    public static final /* synthetic */ Object access$loadConfigImage(ConfigImageDaoImpl $this, Continuation $completion) {
        return $this.loadConfigImage((Continuation<? super ConfigImage>)$completion);
    }

    public static final /* synthetic */ void access$setConfigImage$p(ConfigImageDaoImpl $this, ConfigImage configImage2) {
        $this.configImage = configImage2;
    }

    public static final /* synthetic */ void access$setLoadFailure$p(ConfigImageDaoImpl $this, Throwable throwable) {
        $this.loadFailure = throwable;
    }

    public static final /* synthetic */ KLogger access$getLogger$cp() {
        return logger;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/config/access/cache/ConfigImageDaoImpl$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.libs.db.cloudbridge-access-dao.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

