/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.ChannelBatchProcessorKt
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDaoCacheWrapper
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.storage.config.ConfigAccessor
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ConversionKt
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.MetaCAPIConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.SolutionsHubConfig
 *  io.vertx.core.buffer.Buffer
 *  io.vertx.core.json.JsonArray
 *  io.vertx.core.json.JsonObject
 *  io.vertx.ext.web.client.HttpResponse
 *  javax.inject.Inject
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.reflect.KClass
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.channels.SendChannel
 *  kotlinx.coroutines.channels.SendChannel$DefaultImpls
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.telemetry.app;

import com.facebook.business.cloudbridge.commons.activeTelemetry.TelemetryMessage;
import com.facebook.business.cloudbridge.commons.coroutine.ChannelBatchProcessorKt;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.storage.config.ConfigAccessor;
import com.facebook.business.cloudbridge.storage.config.dataobjects.ConversionKt;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.MetaCAPIConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.SolutionsHubConfig;
import com.facebook.business.cloudbridge.telemetry.app.AppInstrumentTelemetryProcessor;
import com.facebook.business.cloudbridge.telemetry.web.TelemetryPublisher;
import io.vertx.core.buffer.Buffer;
import io.vertx.core.json.JsonArray;
import io.vertx.core.json.JsonObject;
import io.vertx.ext.web.client.HttpResponse;
import java.time.Clock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.SendChannel;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Singleton
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\n\b\u0017\u0018\u0000 ,2\u00020\u0001:\u0001,B7\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u00a2\u0006\u0002\u0010\u000eB=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u00a2\u0006\u0002\u0010\u0011J\u0006\u0010\u0019\u001a\u00020\u001aJ\u0010\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u0014H\u0002J\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001e\u001a\u00020\u0017H\u0082@\u00a2\u0006\u0002\u0010\u001fJ*\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00140!2\u0006\u0010\u001c\u001a\u00020\u00142\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00170#H\u0082@\u00a2\u0006\u0002\u0010$J$\u0010%\u001a\u00020\u001a2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00140#2\u0006\u0010'\u001a\u00020\u0017H\u0082@\u00a2\u0006\u0002\u0010(J\u0016\u0010)\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u0014H\u0086@\u00a2\u0006\u0002\u0010*J\u0016\u0010+\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u0014H\u0086@\u00a2\u0006\u0002\u0010*R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006-"}, d2={"Lcom/facebook/business/cloudbridge/telemetry/app/AppInstrumentTelemetryProcessor;", "", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "telemetryPublisher", "Lcom/facebook/business/cloudbridge/telemetry/web/TelemetryPublisher;", "configAccessor", "Lcom/facebook/business/cloudbridge/storage/config/ConfigAccessor;", "dataSourceCache", "Lcom/facebook/business/cloudbridge/dao/datasource/DataSourceDbDaoCacheWrapper;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "clock", "Ljava/time/Clock;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/telemetry/web/TelemetryPublisher;Lcom/facebook/business/cloudbridge/storage/config/ConfigAccessor;Lcom/facebook/business/cloudbridge/dao/datasource/DataSourceDbDaoCacheWrapper;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Ljava/time/Clock;)V", "batchPeriod", "", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/telemetry/web/TelemetryPublisher;Lcom/facebook/business/cloudbridge/storage/config/ConfigAccessor;Lcom/facebook/business/cloudbridge/dao/datasource/DataSourceDbDaoCacheWrapper;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Ljava/time/Clock;J)V", "crashBatchProcessor", "Lkotlinx/coroutines/channels/SendChannel;", "Lio/vertx/core/json/JsonObject;", "logCache", "", "", "telemetryBatchProcessor", "close", "", "deduplicateLogs", "event", "getTargetId", "dataSourceId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTelemetryMessage", "Lcom/facebook/business/cloudbridge/commons/activeTelemetry/TelemetryMessage;", "dataSourceIds", "", "(Lio/vertx/core/json/JsonObject;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processBatch", "batch", "key", "(Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processCrashData", "(Lio/vertx/core/json/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processTelemetryData", "Companion", "signals.cloudbridge.v2.libs.common.v2-common-telemetry.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAppInstrumentTelemetryProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppInstrumentTelemetryProcessor.kt\ncom/facebook/business/cloudbridge/telemetry/app/AppInstrumentTelemetryProcessor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,218:1\n1611#2,9:219\n1863#2:228\n1864#2:230\n1620#2:231\n1611#2,9:232\n1863#2:241\n1864#2:243\n1620#2:244\n1863#2,2:245\n1557#2:247\n1628#2,3:248\n774#2:251\n865#2,2:252\n1611#2,9:254\n1863#2:263\n1864#2:265\n1620#2:266\n1#3:229\n1#3:242\n1#3:264\n*S KotlinDebug\n*F\n+ 1 AppInstrumentTelemetryProcessor.kt\ncom/facebook/business/cloudbridge/telemetry/app/AppInstrumentTelemetryProcessor\n*L\n91#1:219,9\n91#1:228\n91#1:230\n91#1:231\n92#1:232,9\n92#1:241\n92#1:243\n92#1:244\n129#1:245,2\n156#1:247\n156#1:248,3\n157#1:251\n157#1:252,2\n190#1:254,9\n190#1:263\n190#1:265\n190#1:266\n91#1:229\n92#1:242\n190#1:264\n*E\n"})
public class AppInstrumentTelemetryProcessor {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final TelemetryPublisher telemetryPublisher;
    @NotNull
    private final ConfigAccessor configAccessor;
    @NotNull
    private final DataSourceDbDaoCacheWrapper dataSourceCache;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final Clock clock;
    @NotNull
    private final Set<String> logCache;
    @NotNull
    private final SendChannel<JsonObject> telemetryBatchProcessor;
    @NotNull
    private final SendChannel<JsonObject> crashBatchProcessor;
    @NotNull
    private static final String ID = "id";
    @NotNull
    private static final String TELEMETRY_REPORT_KEY = "telemetry_report";
    @NotNull
    private static final String TELEMETRY_METRICS_KEY = "metrics";
    @NotNull
    private static final String TELEMETRY_LOGGING_KEY = "error_logging";
    @NotNull
    private static final String TELEMETRY_MESSAGE_KEY = "message";
    @NotNull
    private static final String TELEMETRY_FILE_NAME_KEY = "file_name";
    @NotNull
    private static final String CRASH_REPORT_KEY = "crash_reports";
    @NotNull
    public static final String SYSTEM = "APP-INSTRUMENT-EVENT";
    @NotNull
    public static final String PAYLOAD_VERSION = "app-instrument-event-payload-v1";
    public static final int MAX_BATCH_SIZE = 1000;
    public static final long BATCH_PUBLISH_PERIOD = 60000L;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    public AppInstrumentTelemetryProcessor(@NotNull CloudBridgeScopes scopes, @NotNull TelemetryPublisher telemetryPublisher, @NotNull ConfigAccessor configAccessor, @NotNull DataSourceDbDaoCacheWrapper dataSourceCache, @NotNull ClusterMetadata clusterMetadata, @NotNull Clock clock, long batchPeriod) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)telemetryPublisher, (String)"telemetryPublisher");
        Intrinsics.checkNotNullParameter((Object)configAccessor, (String)"configAccessor");
        Intrinsics.checkNotNullParameter((Object)dataSourceCache, (String)"dataSourceCache");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)clock, (String)"clock");
        this.telemetryPublisher = telemetryPublisher;
        this.configAccessor = configAccessor;
        this.dataSourceCache = dataSourceCache;
        this.clusterMetadata = clusterMetadata;
        this.clock = clock;
        this.logCache = new LinkedHashSet();
        this.telemetryBatchProcessor = ChannelBatchProcessorKt.channelBatchProcessor((CoroutineScope)scopes.newScope("SDKTelemetryBatchProcessor"), (int)1000, (long)batchPeriod, (Function2)((Function2)new Function2<List<? extends JsonObject>, Continuation<? super Unit>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ AppInstrumentTelemetryProcessor this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var7_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        it = (List)this.L$0;
                        var3_4 = this.this$0;
                        $this$invokeSuspend_u24lambda_u240 = var3_4;
                        $i$a$-runCatching-AppInstrumentTelemetryProcessor$telemetryBatchProcessor$1$1 = false;
                        this.L$0 = $this$invokeSuspend_u24lambda_u240;
                        this.label = 1;
                        v0 = AppInstrumentTelemetryProcessor.access$processBatch($this$invokeSuspend_u24lambda_u240, it, "telemetry_report", (Continuation)this);
                        ** if (v0 != var7_2) goto lbl17
lbl16:
                        // 1 sources

                        return var7_2;
lbl17:
                        // 1 sources

                        ** GOTO lbl25
                    }
                    case 1: {
                        $i$a$-runCatching-AppInstrumentTelemetryProcessor$telemetryBatchProcessor$1$1 = false;
                        $this$invokeSuspend_u24lambda_u240 = (AppInstrumentTelemetryProcessor)this.L$0;
                        try {
                            ResultKt.throwOnFailure((Object)$result);
                            v0 = $result;
lbl25:
                            // 2 sources

                            AppInstrumentTelemetryProcessor.access$getLogCache$p($this$invokeSuspend_u24lambda_u240).clear();
                            var4_5 = Result.constructor-impl((Object)Unit.INSTANCE);
                        }
                        catch (Throwable $i$a$-runCatching-AppInstrumentTelemetryProcessor$telemetryBatchProcessor$1$1) {
                            var4_5 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-AppInstrumentTelemetryProcessor$telemetryBatchProcessor$1$1));
                        }
                        var3_4 = var4_5;
                        if (Result.isSuccess-impl((Object)var3_4)) {
                            (Unit)var3_4;
                            $i$a$-onSuccess-AppInstrumentTelemetryProcessor$telemetryBatchProcessor$1$2 = false;
                            AppInstrumentTelemetryProcessor.access$getLogger$cp().info((Function0)telemetryBatchProcessor.2.1.INSTANCE);
                        }
                        v1 = Result.exceptionOrNull-impl((Object)var3_4);
                        if (v1 != null) {
                            it = var4_5 = v1;
                            $i$a$-onFailure-AppInstrumentTelemetryProcessor$telemetryBatchProcessor$1$3 = false;
                            AppInstrumentTelemetryProcessor.access$getLogger$cp().error((Throwable)it, (Function0)telemetryBatchProcessor.3.1.INSTANCE);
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

            public final Object invoke(List<? extends JsonObject> p1, Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
        this.crashBatchProcessor = ChannelBatchProcessorKt.channelBatchProcessor((CoroutineScope)scopes.newScope("SDKCrashBatchProcessor"), (int)1000, (long)batchPeriod, (Function2)((Function2)new Function2<List<? extends JsonObject>, Continuation<? super Unit>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ AppInstrumentTelemetryProcessor this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var7_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        it = (List)this.L$0;
                        var3_4 = this.this$0;
                        $this$invokeSuspend_u24lambda_u240 = var3_4;
                        $i$a$-runCatching-AppInstrumentTelemetryProcessor$crashBatchProcessor$1$1 = false;
                        this.label = 1;
                        v0 = AppInstrumentTelemetryProcessor.access$processBatch((AppInstrumentTelemetryProcessor)$this$invokeSuspend_u24lambda_u240, it, "crash_reports", (Continuation)this);
                        ** if (v0 != var7_2) goto lbl16
lbl15:
                        // 1 sources

                        return var7_2;
lbl16:
                        // 1 sources

                        ** GOTO lbl23
                    }
                    case 1: {
                        $i$a$-runCatching-AppInstrumentTelemetryProcessor$crashBatchProcessor$1$1 = false;
                        try {
                            ResultKt.throwOnFailure((Object)$result);
                            v0 = $result;
lbl23:
                            // 2 sources

                            var4_5 = Result.constructor-impl((Object)Unit.INSTANCE);
                        }
                        catch (Throwable $i$a$-runCatching-AppInstrumentTelemetryProcessor$crashBatchProcessor$1$1) {
                            var4_5 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-AppInstrumentTelemetryProcessor$crashBatchProcessor$1$1));
                        }
                        var3_4 = var4_5;
                        if (Result.isSuccess-impl((Object)var3_4)) {
                            (Unit)var3_4;
                            $i$a$-onSuccess-AppInstrumentTelemetryProcessor$crashBatchProcessor$1$2 = false;
                            AppInstrumentTelemetryProcessor.access$getLogger$cp().info((Function0)crashBatchProcessor.2.1.INSTANCE);
                        }
                        v1 = Result.exceptionOrNull-impl((Object)var3_4);
                        if (v1 != null) {
                            it = var4_5 = v1;
                            $i$a$-onFailure-AppInstrumentTelemetryProcessor$crashBatchProcessor$1$3 = false;
                            AppInstrumentTelemetryProcessor.access$getLogger$cp().error((Throwable)it, (Function0)crashBatchProcessor.3.1.INSTANCE);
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

            public final Object invoke(List<? extends JsonObject> p1, Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @Inject
    public AppInstrumentTelemetryProcessor(@NotNull CloudBridgeScopes scopes, @NotNull TelemetryPublisher telemetryPublisher, @NotNull ConfigAccessor configAccessor, @NotNull DataSourceDbDaoCacheWrapper dataSourceCache, @NotNull ClusterMetadata clusterMetadata, @NotNull Clock clock) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)telemetryPublisher, (String)"telemetryPublisher");
        Intrinsics.checkNotNullParameter((Object)configAccessor, (String)"configAccessor");
        Intrinsics.checkNotNullParameter((Object)dataSourceCache, (String)"dataSourceCache");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)clock, (String)"clock");
        this(scopes, telemetryPublisher, configAccessor, dataSourceCache, clusterMetadata, clock, 60000L);
    }

    /*
     * Unable to fully structure code
     */
    private final Object processBatch(List<? extends JsonObject> var1_1, String var2_2, Continuation<? super Unit> $completion) {
        if (!($completion instanceof processBatch.1)) ** GOTO lbl-1000
        var22_4 = $completion;
        if ((var22_4.label & -2147483648) != 0) {
            var22_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ AppInstrumentTelemetryProcessor this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return AppInstrumentTelemetryProcessor.access$processBatch(this.this$0, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var23_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $this$mapNotNull$iv = (Iterable)batch;
                $i$f$mapNotNull = false;
                var7_10 = $this$mapNotNull$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$mapNotNullTo = false;
                $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
                $i$f$forEach = false;
                var12_20 = $this$forEach$iv$iv$iv.iterator();
                while (var12_20.hasNext()) {
                    element$iv$iv = element$iv$iv$iv = var12_20.next();
                    $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv = false;
                    it = (JsonObject)element$iv$iv;
                    $i$a$-mapNotNull-AppInstrumentTelemetryProcessor$processBatch$reportPayload$1 = false;
                    if (it.getJsonObject((String)key) == null) continue;
                    $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv = false;
                    destination$iv$iv.add(it$iv$iv);
                }
                reportPayload = (List)destination$iv$iv;
                $this$mapNotNull$iv = (Iterable)batch;
                $i$f$mapNotNull = false;
                destination$iv$iv = $this$mapNotNull$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$mapNotNullTo = false;
                $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
                $i$f$forEach = false;
                var13_22 = $this$forEach$iv$iv$iv.iterator();
                while (var13_22.hasNext()) {
                    element$iv$iv = element$iv$iv$iv = var13_22.next();
                    $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv = false;
                    it = (JsonObject)element$iv$iv;
                    $i$a$-mapNotNull-AppInstrumentTelemetryProcessor$processBatch$dataSourceIds$1 = false;
                    if (it.getString("id") == null) continue;
                    $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv = false;
                    destination$iv$iv.add(it$iv$iv);
                }
                dataSourceIds = (List)destination$iv$iv;
                payload = JsonObject.of((String)key, (Object)reportPayload);
                Intrinsics.checkNotNull((Object)payload);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.getTelemetryMessage(payload, dataSourceIds, (Continuation<? super TelemetryMessage<JsonObject>>)$continuation);
                if (v0 == var23_6) {
                    return var23_6;
                }
                ** GOTO lbl62
            }
            case 1: {
                this = (AppInstrumentTelemetryProcessor)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl62:
                // 2 sources

                message = (TelemetryMessage)v0;
                var8_13 = JsonObject.mapFrom((Object)message);
                Intrinsics.checkNotNullExpressionValue((Object)var8_13, (String)"mapFrom(...)");
                $continuation.L$0 = null;
                $continuation.label = 2;
                v1 = this.telemetryPublisher.publish(var8_13, (Continuation<? super HttpResponse<Buffer>>)$continuation);
                if (v1 == var23_6) {
                    return var23_6;
                }
                ** GOTO lbl74
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl74:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object processTelemetryData(@NotNull JsonObject var1_1, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof processTelemetryData.1)) ** GOTO lbl-1000
        var8_3 = $completion;
        if ((var8_3.label & -2147483648) != 0) {
            var8_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ AppInstrumentTelemetryProcessor this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.processTelemetryData(null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var9_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = event;
                $continuation.label = 1;
                v0 = this.configAccessor.readConfigFast(Reflection.getOrCreateKotlinClass(SolutionsHubConfig.class), (Continuation)$continuation);
                if (v0 == var9_5) {
                    return var9_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                event = (JsonObject)$continuation.L$1;
                this = (AppInstrumentTelemetryProcessor)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                if (!((SolutionsHubConfig)v0).getShouldUseActiveTelemetry()) {
                    AppInstrumentTelemetryProcessor.logger.info((Function0)processTelemetryData.2.INSTANCE);
                    return Unit.INSTANCE;
                }
                updatedEvent = this.deduplicateLogs(event);
                var5_7 = updatedEvent.getJsonObject("telemetry_report");
                v1 = hasNoMetrics = var5_7 != null && (var6_8 = var5_7.getJsonObject("metrics")) != null ? Boxing.boxBoolean((boolean)var6_8.isEmpty()) : null;
                if (hasNoMetrics == null || Intrinsics.areEqual(hasNoMetrics, (Object)Boxing.boxBoolean((boolean)true))) {
                    return Unit.INSTANCE;
                }
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.label = 2;
                v2 = this.telemetryBatchProcessor.send((Object)updatedEvent, (Continuation)$continuation);
                if (v2 == var9_5) {
                    return var9_5;
                }
                ** GOTO lbl42
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl42:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object processCrashData(@NotNull JsonObject var1_1, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof processCrashData.1)) ** GOTO lbl-1000
        var14_3 = $completion;
        if ((var14_3.label & -2147483648) != 0) {
            var14_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ AppInstrumentTelemetryProcessor this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.processCrashData(null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var15_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = event;
                $continuation.label = 1;
                v0 = this.configAccessor.readConfigFast(Reflection.getOrCreateKotlinClass(SolutionsHubConfig.class), (Continuation)$continuation);
                if (v0 == var15_5) {
                    return var15_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                event = (JsonObject)$continuation.L$1;
                this = (AppInstrumentTelemetryProcessor)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                if (!((SolutionsHubConfig)v0).getShouldUseActiveTelemetry()) {
                    AppInstrumentTelemetryProcessor.logger.info((Function0)processCrashData.2.INSTANCE);
                    return Unit.INSTANCE;
                }
                crashReports = event.getJsonArray("crash_reports");
                if (crashReports == null || crashReports.isEmpty()) {
                    return Unit.INSTANCE;
                }
                id = event.getString("id");
                $this$forEach$iv = (Iterable)crashReports;
                $i$f$forEach = false;
                var7_10 = $this$forEach$iv.iterator();
lbl34:
                // 4 sources

                while (var7_10.hasNext()) {
                    crashReport = element$iv = var7_10.next();
                    $i$a$-forEach-AppInstrumentTelemetryProcessor$processCrashData$3 = false;
                    report = crashReport instanceof JsonObject != false ? (JsonObject)crashReport : null;
                    if (report == null) continue;
                    payload = JsonObject.of((String)"id", (Object)id, (String)"crash_reports", (Object)report);
                    Intrinsics.checkNotNull((Object)payload);
                    $continuation.L$0 = this;
                    $continuation.L$1 = id;
                    $continuation.L$2 = var7_10;
                    $continuation.label = 2;
                    v1 = this.crashBatchProcessor.send((Object)payload, (Continuation)$continuation);
                    if (v1 != var15_5) continue;
                    return var15_5;
                }
                break;
            }
            case 2: {
                $i$f$forEach = false;
                $i$a$-forEach-AppInstrumentTelemetryProcessor$processCrashData$3 = false;
                var7_10 = (Iterator<T>)$continuation.L$2;
                id = (String)$continuation.L$1;
                this = (AppInstrumentTelemetryProcessor)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
                ** GOTO lbl34
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - void declaration
     */
    private final JsonObject deduplicateLogs(JsonObject event) {
        JsonArray jsonArray;
        JsonObject mutableMetrics;
        JsonObject jsonObject;
        Object object;
        JsonObject $this$deduplicateLogs_u24lambda_u249_u24lambda_u248;
        JsonObject jsonObject2;
        JsonObject $this$deduplicateLogs_u24lambda_u249;
        JsonObject jsonObject3;
        block17: {
            JsonObject mutableEvent;
            block16: {
                Map map;
                JsonObject mutableReport;
                Object object2;
                block15: {
                    block14: {
                        Map map2;
                        Map map3 = event.getMap();
                        Intrinsics.checkNotNullExpressionValue((Object)map3, (String)"getMap(...)");
                        $this$deduplicateLogs_u24lambda_u249 = jsonObject3 = (mutableEvent = new JsonObject(MapsKt.toMutableMap((Map)map3)));
                        boolean bl = false;
                        object2 = $this$deduplicateLogs_u24lambda_u249.getJsonObject(TELEMETRY_REPORT_KEY);
                        if (object2 == null || (object2 = (map2 = object2.getMap())) == null) break block14;
                        Intrinsics.checkNotNull((Object)object2);
                        object2 = MapsKt.toMutableMap((Map)map2);
                        if (object2 != null) break block15;
                    }
                    return mutableEvent;
                }
                Object reportMap = object2;
                $this$deduplicateLogs_u24lambda_u249_u24lambda_u248 = jsonObject2 = (mutableReport = new JsonObject((Map)reportMap));
                boolean bl = false;
                object = $this$deduplicateLogs_u24lambda_u249_u24lambda_u248.getJsonObject(TELEMETRY_METRICS_KEY);
                if (object == null || (object = (map = object.getMap())) == null) break block16;
                Intrinsics.checkNotNull((Object)object);
                object = MapsKt.toMutableMap((Map)map);
                if (object != null) break block17;
            }
            return mutableEvent;
        }
        Object metricsMap = object;
        JsonObject $this$deduplicateLogs_u24lambda_u249_u24lambda_u248_u24lambda_u247 = jsonObject = (mutableMetrics = new JsonObject((Map)metricsMap));
        boolean bl = false;
        JsonArray jsonArray2 = jsonArray = $this$deduplicateLogs_u24lambda_u249_u24lambda_u248_u24lambda_u247.getJsonArray(TELEMETRY_LOGGING_KEY);
        if (jsonArray2 != null) {
            void $this$filterTo$iv$iv;
            void $this$filter$iv;
            void $this$mapTo$iv$iv;
            Iterable $this$map$iv;
            Intrinsics.checkNotNull((Object)jsonArray2);
            JsonArray logs = jsonArray;
            boolean bl2 = false;
            JsonArray filteredLogs = new JsonArray();
            Iterable iterable = (Iterable)logs;
            boolean $i$f$map = false;
            void var25_24 = $this$map$iv;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
            boolean $i$f$mapTo = false;
            Iterator iterator = $this$mapTo$iv$iv.iterator();
            while (iterator.hasNext()) {
                void it;
                Object item$iv$iv;
                Object t = item$iv$iv = iterator.next();
                Collection collection = destination$iv$iv;
                boolean bl3 = false;
                Intrinsics.checkNotNull((Object)it, (String)"null cannot be cast to non-null type io.vertx.core.json.JsonObject");
                collection.add((JsonObject)it);
            }
            $this$map$iv = (List)destination$iv$iv;
            boolean $i$f$filter = false;
            $this$mapTo$iv$iv = $this$filter$iv;
            destination$iv$iv = new ArrayList();
            boolean $i$f$filterTo = false;
            for (Object element$iv$iv : $this$filterTo$iv$iv) {
                String message;
                String fileName;
                String key;
                boolean bl4;
                JsonObject log2 = (JsonObject)element$iv$iv;
                boolean bl5 = false;
                boolean it = bl4 = log2.containsKey(TELEMETRY_MESSAGE_KEY) && log2.containsKey(TELEMETRY_FILE_NAME_KEY);
                boolean bl6 = false;
                if (it && !this.logCache.contains(key = (fileName = log2.getString(TELEMETRY_FILE_NAME_KEY)) + ":" + (message = log2.getString(TELEMETRY_MESSAGE_KEY)))) {
                    this.logCache.add(key);
                    filteredLogs.add((Object)log2);
                }
                if (!bl4) continue;
                destination$iv$iv.add(element$iv$iv);
            }
            List cfr_ignored_0 = (List)destination$iv$iv;
            if (filteredLogs.isEmpty()) {
                $this$deduplicateLogs_u24lambda_u249_u24lambda_u248_u24lambda_u247.remove(TELEMETRY_LOGGING_KEY);
            } else {
                $this$deduplicateLogs_u24lambda_u249_u24lambda_u248_u24lambda_u247.put(TELEMETRY_LOGGING_KEY, (Object)filteredLogs);
            }
        }
        JsonObject updatedMetrics = jsonObject;
        $this$deduplicateLogs_u24lambda_u249_u24lambda_u248.put(TELEMETRY_METRICS_KEY, (Object)updatedMetrics);
        JsonObject updatedReport = jsonObject2;
        $this$deduplicateLogs_u24lambda_u249.put(TELEMETRY_REPORT_KEY, (Object)updatedReport);
        JsonObject resultEvent = jsonObject3;
        return resultEvent;
    }

    /*
     * Unable to fully structure code
     */
    private final Object getTelemetryMessage(JsonObject var1_1, List<String> var2_2, Continuation<? super TelemetryMessage<JsonObject>> $completion) {
        if (!($completion instanceof getTelemetryMessage.1)) ** GOTO lbl-1000
        var21_4 = $completion;
        if ((var21_4.label & -2147483648) != 0) {
            var21_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                /* synthetic */ Object result;
                final /* synthetic */ AppInstrumentTelemetryProcessor this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return AppInstrumentTelemetryProcessor.access$getTelemetryMessage(this.this$0, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var22_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $this$mapNotNull$iv = (Iterable)dataSourceIds;
                $i$f$mapNotNull = false;
                var7_9 = $this$mapNotNull$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$mapNotNullTo = false;
                $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
                $i$f$forEach = false;
                var12_14 = $this$forEach$iv$iv$iv.iterator();
lbl20:
                // 3 sources

                while (var12_14.hasNext()) {
                    element$iv$iv = element$iv$iv$iv = var12_14.next();
                    $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv = false;
                    it = (String)element$iv$iv;
                    $i$a$-mapNotNull-AppInstrumentTelemetryProcessor$getTelemetryMessage$targetIds$1 = false;
                    $continuation.L$0 = this;
                    $continuation.L$1 = event;
                    $continuation.L$2 = destination$iv$iv;
                    $continuation.L$3 = var12_14;
                    $continuation.label = 1;
                    v0 = this.getTargetId(it, (Continuation<? super String>)$continuation);
                    if (v0 == var22_6) {
                        return var22_6;
                    }
                    ** GOTO lbl47
                }
                break;
            }
            case 1: {
                $i$f$mapNotNull = false;
                $i$f$mapNotNullTo = false;
                $i$f$forEach = false;
                $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv = false;
                $i$a$-mapNotNull-AppInstrumentTelemetryProcessor$getTelemetryMessage$targetIds$1 = false;
                var12_14 = (Iterator<T>)$continuation.L$3;
                destination$iv$iv = (Collection)$continuation.L$2;
                event = (JsonObject)$continuation.L$1;
                this = (AppInstrumentTelemetryProcessor)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl47:
                // 2 sources

                if ((String)v0 == null) ** GOTO lbl20
                $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv = false;
                destination$iv$iv.add(it$iv$iv);
                ** GOTO lbl20
            }
        }
        targetIds = (List)destination$iv$iv;
        return new TelemetryMessage<JsonObject>("APP-INSTRUMENT-EVENT", this.clusterMetadata.getAppVersion(), String.valueOf(this.clock.instant().getEpochSecond()), "app-instrument-event-payload-v1", targetIds, event);
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final Object getTargetId(String var1_1, Continuation<? super String> $completion) {
        if (!($completion instanceof getTargetId.1)) ** GOTO lbl-1000
        var7_3 = $completion;
        if ((var7_3.label & -2147483648) != 0) {
            var7_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ AppInstrumentTelemetryProcessor this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return AppInstrumentTelemetryProcessor.access$getTargetId(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var8_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = dataSourceId;
                $continuation.label = 1;
                v0 = this.dataSourceCache.getTenantId(dataSourceId, (Continuation)$continuation);
                if (v0 == var8_5) {
                    return var8_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                dataSourceId = (String)$continuation.L$1;
                this = (AppInstrumentTelemetryProcessor)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                if ((tenantId = (String)v0) == null) {
                    AppInstrumentTelemetryProcessor.logger.warn((Function0)new Function0<Object>(dataSourceId){
                        final /* synthetic */ String $dataSourceId;
                        {
                            this.$dataSourceId = $dataSourceId;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Datasource not found for id: " + this.$dataSourceId;
                        }
                    });
                    return null;
                }
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.label = 2;
                v1 = this.dataSourceCache.getById(tenantId, dataSourceId, (Continuation)$continuation);
                if (v1 == var8_5) {
                    return var8_5;
                }
                ** GOTO lbl37
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl37:
                // 2 sources

                v2 = metaCapiConfig = (v3 /* !! */  = (dataSourceConfig = (DataSourceConfig)v1)) != null && (v3 /* !! */  = v3 /* !! */ .getCustomConfigs()) != null ? (MetaCAPIConfig)ConversionKt.readConfig((Map)v3 /* !! */ , (String)MetaCAPIConfig.Companion.getKey(), (KClass)Reflection.getOrCreateKotlinClass(MetaCAPIConfig.class)) : null;
                return v2 != null ? v2.getDestinationId() : null;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final void close() {
        SendChannel.DefaultImpls.close$default(this.telemetryBatchProcessor, null, (int)1, null);
        SendChannel.DefaultImpls.close$default(this.crashBatchProcessor, null, (int)1, null);
    }

    public static final /* synthetic */ Object access$processBatch(AppInstrumentTelemetryProcessor $this, List batch, String key, Continuation $completion) {
        return $this.processBatch(batch, key, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$getTelemetryMessage(AppInstrumentTelemetryProcessor $this, JsonObject event, List dataSourceIds, Continuation $completion) {
        return $this.getTelemetryMessage(event, dataSourceIds, (Continuation<? super TelemetryMessage<JsonObject>>)$completion);
    }

    public static final /* synthetic */ Object access$getTargetId(AppInstrumentTelemetryProcessor $this, String dataSourceId, Continuation $completion) {
        return $this.getTargetId(dataSourceId, (Continuation<? super String>)$completion);
    }

    public static final /* synthetic */ Set access$getLogCache$p(AppInstrumentTelemetryProcessor $this) {
        return $this.logCache;
    }

    public static final /* synthetic */ KLogger access$getLogger$cp() {
        return logger;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0006X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0006X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0006X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0006X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0013"}, d2={"Lcom/facebook/business/cloudbridge/telemetry/app/AppInstrumentTelemetryProcessor$Companion;", "", "()V", "BATCH_PUBLISH_PERIOD", "", "CRASH_REPORT_KEY", "", "ID", "MAX_BATCH_SIZE", "", "PAYLOAD_VERSION", "SYSTEM", "TELEMETRY_FILE_NAME_KEY", "TELEMETRY_LOGGING_KEY", "TELEMETRY_MESSAGE_KEY", "TELEMETRY_METRICS_KEY", "TELEMETRY_REPORT_KEY", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.libs.common.v2-common-telemetry.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

