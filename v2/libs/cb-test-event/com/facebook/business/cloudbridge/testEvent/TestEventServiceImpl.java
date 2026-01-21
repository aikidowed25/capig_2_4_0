/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.extension.service.meters.MetersTimer
 *  com.facebook.business.cloudbridge.commons.cache.BuildSuspendKt
 *  com.facebook.business.cloudbridge.commons.cache.SuspendCacheLoader
 *  com.facebook.business.cloudbridge.commons.cache.SuspendCacheLoader$DefaultImpls
 *  com.facebook.business.cloudbridge.config.access.TestEventConfigAccessPatterns
 *  com.facebook.business.cloudbridge.config.access.TestEventConfigEntry
 *  com.facebook.business.cloudbridge.config.access.TestEventSessionConfigAccessPatterns
 *  com.facebook.business.cloudbridge.config.access.TestEventSessionConfigEntry
 *  com.facebook.business.cloudbridge.config.access.TestEventSessionConfigKey
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics$DefaultImpls
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTracker
 *  com.facebook.business.cloudbridge.metrics.UsageTracker
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.TestEventConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.TestEventSessionConfig
 *  com.facebook.business.cloudbridge.testEvent.TestEvent
 *  com.facebook.business.cloudbridge.testEvent.TestEventService
 *  com.github.benmanes.caffeine.cache.AsyncLoadingCache
 *  com.github.benmanes.caffeine.cache.Caffeine
 *  io.micrometer.core.instrument.Timer$Sample
 *  javax.inject.Inject
 *  kotlin.KotlinNothingValueException
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.random.Random
 *  kotlinx.coroutines.future.FutureKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.testEvent;

import com.facebook.business.capig.extension.service.meters.MetersTimer;
import com.facebook.business.cloudbridge.commons.cache.BuildSuspendKt;
import com.facebook.business.cloudbridge.commons.cache.SuspendCacheLoader;
import com.facebook.business.cloudbridge.config.access.TestEventConfigAccessPatterns;
import com.facebook.business.cloudbridge.config.access.TestEventConfigEntry;
import com.facebook.business.cloudbridge.config.access.TestEventSessionConfigAccessPatterns;
import com.facebook.business.cloudbridge.config.access.TestEventSessionConfigEntry;
import com.facebook.business.cloudbridge.config.access.TestEventSessionConfigKey;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTracker;
import com.facebook.business.cloudbridge.metrics.UsageTracker;
import com.facebook.business.cloudbridge.storage.config.dataobjects.TestEventConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.TestEventSessionConfig;
import com.facebook.business.cloudbridge.testEvent.TestEvent;
import com.facebook.business.cloudbridge.testEvent.TestEventService;
import com.facebook.business.cloudbridge.testEvent.TestEventServiceImpl;
import com.github.benmanes.caffeine.cache.AsyncLoadingCache;
import com.github.benmanes.caffeine.cache.Caffeine;
import io.micrometer.core.instrument.Timer;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlinx.coroutines.future.FutureKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u0000 (2\u00020\u0001:\u0002'(B'\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nB\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\u000bJ\u001c\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u00102\u0006\u0010\u0015\u001a\u00020\tH\u0002J.\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\tH\u0016J&\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001aH\u0096@\u00a2\u0006\u0002\u0010 J(\u0010!\u001a\u00020\"2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020\u0018H\u0016J(\u0010$\u001a\u00020\"2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020\tH\u0016J\u0018\u0010&\u001a\u00020\"2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006)"}, d2={"Lcom/facebook/business/cloudbridge/testEvent/TestEventServiceImpl;", "Lcom/facebook/business/cloudbridge/testEvent/TestEventService;", "sessionAccess", "Lcom/facebook/business/cloudbridge/config/access/TestEventSessionConfigAccessPatterns;", "eventAccess", "Lcom/facebook/business/cloudbridge/config/access/TestEventConfigAccessPatterns;", "metrics", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;", "sessionCacheDurationSeconds", "", "(Lcom/facebook/business/cloudbridge/config/access/TestEventSessionConfigAccessPatterns;Lcom/facebook/business/cloudbridge/config/access/TestEventConfigAccessPatterns;Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;J)V", "(Lcom/facebook/business/cloudbridge/config/access/TestEventSessionConfigAccessPatterns;Lcom/facebook/business/cloudbridge/config/access/TestEventConfigAccessPatterns;Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;)V", "getTestEventsTracker", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker;", "putTestEventTracker", "sessionConfigCache", "Lcom/github/benmanes/caffeine/cache/AsyncLoadingCache;", "Lcom/facebook/business/cloudbridge/testEvent/TestEventServiceImpl$CacheKey;", "Lcom/facebook/business/cloudbridge/config/access/TestEventSessionConfigEntry;", "startOrExtendSessionTracker", "createSessionCache", "expirationSeconds", "getTestEvents", "", "Lcom/facebook/business/cloudbridge/testEvent/TestEvent;", "tenantId", "", "dataSourceId", "sessionCode", "lookbackSeconds", "isSessionActive", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "putTestEvent", "", "testEvent", "startOrExtendSession", "enableForSeconds", "terminateSession", "CacheKey", "Companion", "signals.cloudbridge.v2.libs.cb-test-event.jar-java17"})
@SourceDebugExtension(value={"SMAP\nTestEventServiceImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TestEventServiceImpl.kt\ncom/facebook/business/cloudbridge/testEvent/TestEventServiceImpl\n+ 2 CloudbridgeMetricsTracker.kt\ncom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker\n+ 3 MetersTimer.kt\ncom/facebook/business/capig/extension/service/meters/MetersTimer\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,149:1\n59#2,2:150\n61#2:155\n62#2,2:157\n66#2:160\n59#2,2:161\n61#2:166\n62#2,5:173\n59#2,2:178\n61#2:183\n62#2,2:185\n66#2:188\n55#3,3:152\n59#3:159\n55#3,3:163\n59#3:172\n55#3,3:180\n59#3:187\n1#4:156\n1#4:167\n1#4:184\n1557#5:168\n1628#5,3:169\n*S KotlinDebug\n*F\n+ 1 TestEventServiceImpl.kt\ncom/facebook/business/cloudbridge/testEvent/TestEventServiceImpl\n*L\n73#1:150,2\n73#1:155\n73#1:157,2\n73#1:160\n93#1:161,2\n93#1:166\n93#1:173,5\n118#1:178,2\n118#1:183\n118#1:185,2\n118#1:188\n73#1:152,3\n73#1:159\n93#1:163,3\n93#1:172\n118#1:180,3\n118#1:187\n73#1:156\n93#1:167\n118#1:184\n97#1:168\n97#1:169,3\n*E\n"})
public final class TestEventServiceImpl
implements TestEventService {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final TestEventSessionConfigAccessPatterns sessionAccess;
    @NotNull
    private final TestEventConfigAccessPatterns eventAccess;
    @NotNull
    private final CloudbridgeMetricsTracker startOrExtendSessionTracker;
    @NotNull
    private final CloudbridgeMetricsTracker getTestEventsTracker;
    @NotNull
    private final CloudbridgeMetricsTracker putTestEventTracker;
    @NotNull
    private AsyncLoadingCache<CacheKey, TestEventSessionConfigEntry> sessionConfigCache;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public TestEventServiceImpl(@NotNull TestEventSessionConfigAccessPatterns sessionAccess, @NotNull TestEventConfigAccessPatterns eventAccess, @NotNull CloudbridgeMetrics metrics) {
        Intrinsics.checkNotNullParameter((Object)sessionAccess, (String)"sessionAccess");
        Intrinsics.checkNotNullParameter((Object)eventAccess, (String)"eventAccess");
        Intrinsics.checkNotNullParameter((Object)metrics, (String)"metrics");
        this.sessionAccess = sessionAccess;
        this.eventAccess = eventAccess;
        this.startOrExtendSessionTracker = CloudbridgeMetrics.DefaultImpls.tracker$default((CloudbridgeMetrics)metrics, (String)"TestEventService_startOrExtendSession", (boolean)false, (int)2, null);
        this.getTestEventsTracker = CloudbridgeMetrics.DefaultImpls.tracker$default((CloudbridgeMetrics)metrics, (String)"TestEventService_getTestEvents", (boolean)false, (int)2, null);
        this.putTestEventTracker = CloudbridgeMetrics.DefaultImpls.tracker$default((CloudbridgeMetrics)metrics, (String)"TestEventService_putTestEvent", (boolean)false, (int)2, null);
        this.sessionConfigCache = this.createSessionCache(15L);
    }

    public TestEventServiceImpl(@NotNull TestEventSessionConfigAccessPatterns sessionAccess, @NotNull TestEventConfigAccessPatterns eventAccess, @NotNull CloudbridgeMetrics metrics, long sessionCacheDurationSeconds) {
        Intrinsics.checkNotNullParameter((Object)sessionAccess, (String)"sessionAccess");
        Intrinsics.checkNotNullParameter((Object)eventAccess, (String)"eventAccess");
        Intrinsics.checkNotNullParameter((Object)metrics, (String)"metrics");
        this(sessionAccess, eventAccess, metrics);
        this.sessionConfigCache = this.createSessionCache(sessionCacheDurationSeconds);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object isSessionActive(@NotNull String var1_1, @NotNull String var2_2, @NotNull String var3_3, @NotNull Continuation<? super Boolean> $completion) {
        if (!($completion instanceof isSessionActive.1)) ** GOTO lbl-1000
        var8_5 = $completion;
        if ((var8_5.label & -2147483648) != 0) {
            var8_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ TestEventServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.isSessionActive(null, null, null, (Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var9_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var6_8 = this.sessionConfigCache.get((Object)new CacheKey((String)tenantId, (String)dataSourceId));
                Intrinsics.checkNotNullExpressionValue((Object)var6_8, (String)"get(...)");
                $continuation.L$0 = sessionCode;
                $continuation.label = 1;
                v0 = FutureKt.await((CompletionStage)var6_8, (Continuation)$continuation);
                if (v0 == var9_7) {
                    return var9_7;
                }
                ** GOTO lbl24
            }
            case 1: {
                sessionCode = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                if ((v1 = (TestEventSessionConfigEntry)v0) == null || (v1 = v1.getConfig()) == null) {
                    return Boxing.boxBoolean((boolean)false);
                }
                config = v1;
                return Boxing.boxBoolean((boolean)(Intrinsics.areEqual((Object)config.getSessionCode(), (Object)sessionCode) != false && config.getExpireSeconds() > Instant.now().getEpochSecond()));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void startOrExtendSession(@NotNull String tenantId, @NotNull String dataSourceId, @NotNull String sessionCode, long enableForSeconds) {
        Intrinsics.checkNotNullParameter((Object)tenantId, (String)"tenantId");
        Intrinsics.checkNotNullParameter((Object)dataSourceId, (String)"dataSourceId");
        Intrinsics.checkNotNullParameter((Object)sessionCode, (String)"sessionCode");
        CloudbridgeMetricsTracker this_$iv = this.startOrExtendSessionTracker;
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
                    CloudbridgeMetricsTracker $this$track_u24lambda_u242_u24lambda_u240$iv = object2;
                    boolean bl2 = false;
                    CloudbridgeMetricsTracker markUsed = UsageTracker.constructor-impl((CloudbridgeMetricsTracker)$this$track_u24lambda_u242_u24lambda_u240$iv);
                    boolean bl3 = false;
                    long now = Instant.now().plusSeconds(enableForSeconds).getEpochSecond();
                    this.sessionAccess.putConfig(tenantId, dataSourceId, new TestEventSessionConfig(now, sessionCode));
                    UsageTracker.invoke-impl((CloudbridgeMetricsTracker)markUsed);
                    object = Result.constructor-impl((Object)Unit.INSTANCE);
                }
                catch (Throwable bl2) {
                    object = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)bl2));
                }
                object2 = object;
                Throwable throwable = Result.exceptionOrNull-impl((Object)object2);
                if (throwable != null) {
                    Throwable it$iv = throwable;
                    boolean bl4 = false;
                    this_$iv.getMeters().errorCounter().increment();
                }
                ResultKt.throwOnFailure((Object)object2);
                Object object3 = object2;
            }
            finally {
                this_$iv$iv.stop(sample$iv$iv);
            }
        }
        CloudbridgeMetricsTracker markUsed = CloudbridgeMetricsTracker.Companion.getNULL_USAGE-0FyfaWo();
        boolean bl = false;
        long now = Instant.now().plusSeconds(enableForSeconds).getEpochSecond();
        this.sessionAccess.putConfig(tenantId, dataSourceId, new TestEventSessionConfig(now, sessionCode));
        UsageTracker.invoke-impl((CloudbridgeMetricsTracker)markUsed);
    }

    public void terminateSession(@NotNull String tenantId, @NotNull String dataSourceId) {
        Intrinsics.checkNotNullParameter((Object)tenantId, (String)"tenantId");
        Intrinsics.checkNotNullParameter((Object)dataSourceId, (String)"dataSourceId");
        this.sessionAccess.deleteConfig(tenantId, dataSourceId);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     * WARNING - void declaration
     */
    @NotNull
    public List<TestEvent> getTestEvents(@NotNull String tenantId, @NotNull String dataSourceId, @NotNull String sessionCode, long lookbackSeconds) {
        block10: {
            Intrinsics.checkNotNullParameter((Object)tenantId, (String)"tenantId");
            Intrinsics.checkNotNullParameter((Object)dataSourceId, (String)"dataSourceId");
            Intrinsics.checkNotNullParameter((Object)sessionCode, (String)"sessionCode");
            CloudbridgeMetricsTracker this_$iv = this.getTestEventsTracker;
            boolean $i$f$track = false;
            if (((Boolean)this_$iv.isEnabled().invoke()).booleanValue()) {
                void $this$mapTo$iv$iv;
                void $this$map$iv;
                MetersTimer this_$iv$iv = this_$iv.getMeters().timer();
                boolean $i$f$record = false;
                Timer.Sample sample$iv$iv = this_$iv$iv.start();
                boolean bl = false;
                Object object = this_$iv;
                CloudbridgeMetricsTracker $this$track_u24lambda_u242_u24lambda_u240$iv = object;
                boolean bl22222 = false;
                CloudbridgeMetricsTracker markUsed = UsageTracker.constructor-impl((CloudbridgeMetricsTracker)$this$track_u24lambda_u242_u24lambda_u240$iv);
                boolean bl3 = false;
                Iterable iterable = this.eventAccess.getTestEventsConfig(tenantId, dataSourceId, sessionCode, lookbackSeconds);
                boolean $i$f$map = false;
                void var19_24 = $this$map$iv;
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                boolean $i$f$mapTo = false;
                for (Object item$iv$iv : $this$mapTo$iv$iv) {
                    void it;
                    TestEventConfigEntry testEventConfigEntry = (TestEventConfigEntry)item$iv$iv;
                    Collection collection = destination$iv$iv;
                    boolean bl4 = false;
                    collection.add(new TestEvent(it.getConfig().getId(), it.getConfig().getName(), it.getKey().getEpochSeconds()));
                }
                List events = (List)destination$iv$iv;
                UsageTracker.invoke-impl((CloudbridgeMetricsTracker)markUsed);
                List list = events;
                this_$iv$iv.stop(sample$iv$iv);
                return list;
                {
                    catch (Throwable bl22222) {
                        try {
                            object = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)bl22222));
                            Throwable throwable = Result.exceptionOrNull-impl((Object)object);
                            if (throwable != null) {
                                Throwable it$iv = throwable;
                                boolean bl5 = false;
                                this_$iv.getMeters().errorCounter().increment();
                            }
                            ResultKt.throwOnFailure((Object)object);
                            Object object2 = object;
                            break block10;
                        }
                        catch (Throwable throwable) {
                            throw throwable;
                        }
                        finally {
                            this_$iv$iv.stop(sample$iv$iv);
                        }
                    }
                }
            }
            CloudbridgeMetricsTracker markUsed = CloudbridgeMetricsTracker.Companion.getNULL_USAGE-0FyfaWo();
            boolean bl = false;
            Iterable $this$map$iv = this.eventAccess.getTestEventsConfig(tenantId, dataSourceId, sessionCode, lookbackSeconds);
            boolean $i$f$map = false;
            Iterable $this$mapTo$iv$iv = $this$map$iv;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
            boolean $i$f$mapTo = false;
            for (Object item$iv$iv : $this$mapTo$iv$iv) {
                TestEventConfigEntry it = (TestEventConfigEntry)item$iv$iv;
                Collection collection = destination$iv$iv;
                boolean bl6 = false;
                collection.add(new TestEvent(it.getConfig().getId(), it.getConfig().getName(), it.getKey().getEpochSeconds()));
            }
            List events = (List)destination$iv$iv;
            UsageTracker.invoke-impl((CloudbridgeMetricsTracker)markUsed);
            return events;
        }
        throw new KotlinNothingValueException();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void putTestEvent(@NotNull String tenantId, @NotNull String dataSourceId, @NotNull String sessionCode, @NotNull TestEvent testEvent) {
        Intrinsics.checkNotNullParameter((Object)tenantId, (String)"tenantId");
        Intrinsics.checkNotNullParameter((Object)dataSourceId, (String)"dataSourceId");
        Intrinsics.checkNotNullParameter((Object)sessionCode, (String)"sessionCode");
        Intrinsics.checkNotNullParameter((Object)testEvent, (String)"testEvent");
        CloudbridgeMetricsTracker this_$iv = this.putTestEventTracker;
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
                    CloudbridgeMetricsTracker $this$track_u24lambda_u242_u24lambda_u240$iv = object2;
                    boolean bl2 = false;
                    CloudbridgeMetricsTracker markUsed = UsageTracker.constructor-impl((CloudbridgeMetricsTracker)$this$track_u24lambda_u242_u24lambda_u240$iv);
                    boolean bl3 = false;
                    this.eventAccess.putTestEventConfig(tenantId, dataSourceId, sessionCode, testEvent.getTimeInSeconds(), String.valueOf(Random.Default.nextInt(0, Integer.MAX_VALUE)), new TestEventConfig(testEvent.getId(), testEvent.getName()));
                    UsageTracker.invoke-impl((CloudbridgeMetricsTracker)markUsed);
                    object = Result.constructor-impl((Object)Unit.INSTANCE);
                }
                catch (Throwable bl2) {
                    object = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)bl2));
                }
                object2 = object;
                Throwable throwable = Result.exceptionOrNull-impl((Object)object2);
                if (throwable != null) {
                    Throwable it$iv = throwable;
                    boolean bl4 = false;
                    this_$iv.getMeters().errorCounter().increment();
                }
                ResultKt.throwOnFailure((Object)object2);
                Object object3 = object2;
            }
            finally {
                this_$iv$iv.stop(sample$iv$iv);
            }
        }
        CloudbridgeMetricsTracker markUsed = CloudbridgeMetricsTracker.Companion.getNULL_USAGE-0FyfaWo();
        boolean bl = false;
        this.eventAccess.putTestEventConfig(tenantId, dataSourceId, sessionCode, testEvent.getTimeInSeconds(), String.valueOf(Random.Default.nextInt(0, Integer.MAX_VALUE)), new TestEventConfig(testEvent.getId(), testEvent.getName()));
        UsageTracker.invoke-impl((CloudbridgeMetricsTracker)markUsed);
    }

    private final AsyncLoadingCache<CacheKey, TestEventSessionConfigEntry> createSessionCache(long expirationSeconds) {
        Caffeine caffeine = Caffeine.newBuilder().expireAfterWrite(Duration.ofSeconds(expirationSeconds));
        Intrinsics.checkNotNullExpressionValue((Object)caffeine, (String)"expireAfterWrite(...)");
        return BuildSuspendKt.buildSuspend$default((Caffeine)caffeine, null, (SuspendCacheLoader)new SuspendCacheLoader(this){
            final /* synthetic */ TestEventServiceImpl this$0;
            {
                this.this$0 = $receiver;
            }

            public final Object load(CacheKey key, Continuation<? super TestEventSessionConfigEntry> $completion) {
                TestEventServiceImpl.access$getLogger$cp().debug((Function0)new Function0<Object>(key){
                    final /* synthetic */ CacheKey $key;
                    {
                        this.$key = $key;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Reading from test session db for key: " + this.$key;
                    }
                });
                TestEventSessionConfigEntry testEventSessionConfigEntry = TestEventServiceImpl.access$getSessionAccess$p(this.this$0).getConfig(key.getTenantId(), key.getDataSourceId());
                if (testEventSessionConfigEntry == null) {
                    testEventSessionConfigEntry = new TestEventSessionConfigEntry(new TestEventSessionConfigKey(key.getTenantId(), key.getDataSourceId()), new TestEventSessionConfig(0L, "0"));
                }
                return testEventSessionConfigEntry;
            }

            public Object reload(K key, V oldValue, Continuation<? super V> $completion) {
                return SuspendCacheLoader.DefaultImpls.reload((SuspendCacheLoader)this, key, oldValue, $completion);
            }
        }, (int)1, null);
    }

    public static final /* synthetic */ KLogger access$getLogger$cp() {
        return logger;
    }

    public static final /* synthetic */ TestEventSessionConfigAccessPatterns access$getSessionAccess$p(TestEventServiceImpl $this) {
        return $this.sessionAccess;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/testEvent/TestEventServiceImpl$CacheKey;", "", "tenantId", "", "dataSourceId", "(Ljava/lang/String;Ljava/lang/String;)V", "getDataSourceId", "()Ljava/lang/String;", "getTenantId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.cb-test-event.jar-java17"})
    private static final class CacheKey {
        @NotNull
        private final String tenantId;
        @NotNull
        private final String dataSourceId;

        public CacheKey(@NotNull String tenantId, @NotNull String dataSourceId) {
            Intrinsics.checkNotNullParameter((Object)tenantId, (String)"tenantId");
            Intrinsics.checkNotNullParameter((Object)dataSourceId, (String)"dataSourceId");
            this.tenantId = tenantId;
            this.dataSourceId = dataSourceId;
        }

        @NotNull
        public final String getTenantId() {
            return this.tenantId;
        }

        @NotNull
        public final String getDataSourceId() {
            return this.dataSourceId;
        }

        @NotNull
        public final String component1() {
            return this.tenantId;
        }

        @NotNull
        public final String component2() {
            return this.dataSourceId;
        }

        @NotNull
        public final CacheKey copy(@NotNull String tenantId, @NotNull String dataSourceId) {
            Intrinsics.checkNotNullParameter((Object)tenantId, (String)"tenantId");
            Intrinsics.checkNotNullParameter((Object)dataSourceId, (String)"dataSourceId");
            return new CacheKey(tenantId, dataSourceId);
        }

        public static /* synthetic */ CacheKey copy$default(CacheKey cacheKey, String string, String string2, int n, Object object) {
            if ((n & 1) != 0) {
                string = cacheKey.tenantId;
            }
            if ((n & 2) != 0) {
                string2 = cacheKey.dataSourceId;
            }
            return cacheKey.copy(string, string2);
        }

        @NotNull
        public String toString() {
            return "CacheKey(tenantId=" + this.tenantId + ", dataSourceId=" + this.dataSourceId + ")";
        }

        public int hashCode() {
            int result = this.tenantId.hashCode();
            result = result * 31 + this.dataSourceId.hashCode();
            return result;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CacheKey)) {
                return false;
            }
            CacheKey cacheKey = (CacheKey)other;
            if (!Intrinsics.areEqual((Object)this.tenantId, (Object)cacheKey.tenantId)) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.dataSourceId, (Object)cacheKey.dataSourceId);
        }
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/testEvent/TestEventServiceImpl$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.libs.cb-test-event.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

