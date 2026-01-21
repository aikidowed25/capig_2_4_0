/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.ChannelBatchProcessorKt
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.commons.logging.pii.PIIRedactionUtil
 *  com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDaoCacheWrapper
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.datamodels.tenant.Tenant
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlagSet
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.storage.config.TenantAwareConfigAccessor
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.SolutionsHubConfig
 *  io.vertx.core.buffer.Buffer
 *  io.vertx.core.json.JsonArray
 *  io.vertx.core.json.JsonObject
 *  io.vertx.ext.web.client.HttpResponse
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.channels.SendChannel
 *  kotlinx.coroutines.channels.SendChannel$DefaultImpls
 *  kotlinx.coroutines.flow.Flow
 *  kotlinx.coroutines.flow.FlowCollector
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.telemetry.web;

import com.facebook.business.cloudbridge.commons.activeTelemetry.TelemetryMessage;
import com.facebook.business.cloudbridge.commons.coroutine.ChannelBatchProcessorKt;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.commons.logging.pii.PIIRedactionUtil;
import com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlagSet;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.storage.config.TenantAwareConfigAccessor;
import com.facebook.business.cloudbridge.storage.config.dataobjects.SolutionsHubConfig;
import com.facebook.business.cloudbridge.telemetry.util.web.GetPixelsForAllTenantsKt;
import com.facebook.business.cloudbridge.telemetry.web.LoggerProcessor;
import com.facebook.business.cloudbridge.telemetry.web.TelemetryPublisher;
import io.vertx.core.buffer.Buffer;
import io.vertx.core.json.JsonArray;
import io.vertx.core.json.JsonObject;
import io.vertx.ext.web.client.HttpResponse;
import java.lang.invoke.LambdaMetafactory;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 -2\u00020\u0001:\u0001-B?\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\u0002\u0010\u0010BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u00a2\u0006\u0002\u0010\u0013J*\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00190\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00160\u00192\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u0006\u0010\u001d\u001a\u00020\u001eJ(\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00190 2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00160\u0019H\u0082@\u00a2\u0006\u0002\u0010\"J\u001c\u0010#\u001a\u00020\u001e2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00160\u0019H\u0082@\u00a2\u0006\u0002\u0010\"J\u0016\u0010$\u001a\u00020%2\u0006\u0010!\u001a\u00020&H\u0086@\u00a2\u0006\u0002\u0010'J\u001c\u0010(\u001a\u00020%2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00160)H\u0086@\u00a2\u0006\u0002\u0010*J\u0010\u0010+\u001a\u00020\u001e2\u0006\u0010,\u001a\u00020\u0016H\u0002R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006."}, d2={"Lcom/facebook/business/cloudbridge/telemetry/web/LoggerProcessor;", "", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "configAccessor", "Lcom/facebook/business/cloudbridge/storage/config/TenantAwareConfigAccessor;", "telemetryPublisher", "Lcom/facebook/business/cloudbridge/telemetry/web/TelemetryPublisher;", "tenantDbDao", "Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;", "flags", "Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;", "dataSourceDbDao", "Lcom/facebook/business/cloudbridge/dao/datasource/DataSourceDbDaoCacheWrapper;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/cloudbridge/storage/config/TenantAwareConfigAccessor;Lcom/facebook/business/cloudbridge/telemetry/web/TelemetryPublisher;Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;Lcom/facebook/business/cloudbridge/dao/datasource/DataSourceDbDaoCacheWrapper;)V", "batchPeriod", "", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/cloudbridge/storage/config/TenantAwareConfigAccessor;Lcom/facebook/business/cloudbridge/telemetry/web/TelemetryPublisher;Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;Lcom/facebook/business/cloudbridge/dao/datasource/DataSourceDbDaoCacheWrapper;J)V", "batcher", "Lkotlinx/coroutines/channels/SendChannel;", "Lio/vertx/core/json/JsonObject;", "characterCountBatcher", "chunkBatchOnCharacterLimit", "", "batch", "maxCharLimit", "", "close", "", "getMessage", "Lcom/facebook/business/cloudbridge/commons/activeTelemetry/TelemetryMessage;", "payload", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processTelemetryBatch", "publish", "", "Lio/vertx/core/json/JsonArray;", "(Lio/vertx/core/json/JsonArray;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "publishStream", "Lkotlinx/coroutines/flow/Flow;", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "redactPii", "log", "Companion", "signals.cloudbridge.v2.libs.common.v2-common-telemetry.jar-java17"})
@SourceDebugExtension(value={"SMAP\nLoggerProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LoggerProcessor.kt\ncom/facebook/business/cloudbridge/telemetry/web/LoggerProcessor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,241:1\n1#2:242\n1557#3:243\n1628#3,3:244\n1863#3,2:247\n*S KotlinDebug\n*F\n+ 1 LoggerProcessor.kt\ncom/facebook/business/cloudbridge/telemetry/web/LoggerProcessor\n*L\n106#1:243\n106#1:244,3\n143#1:247,2\n*E\n"})
public final class LoggerProcessor {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final TenantAwareConfigAccessor configAccessor;
    @NotNull
    private final TelemetryPublisher telemetryPublisher;
    @NotNull
    private final TenantDbDao tenantDbDao;
    @NotNull
    private final CloudbridgeFlags flags;
    @NotNull
    private final DataSourceDbDaoCacheWrapper dataSourceDbDao;
    @NotNull
    private final SendChannel<JsonObject> characterCountBatcher;
    @NotNull
    private final SendChannel<JsonObject> batcher;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);
    public static final int MAX_BATCH_SIZE = 1000;
    public static final int MAX_BATCH_CHARACTER_SIZE = 19000;
    @NotNull
    public static final String SYSTEM = "telemetry-logger";
    @NotNull
    public static final String PAYLOAD_VERSION = "telemetry-logger-v1";
    public static final long BATCH_PUBLISH_PERIOD = 60000L;
    @NotNull
    public static final String LOGGER_PROCESSOR_FLAGSET = "logger_processor";
    @NotNull
    public static final String SEND_STACK_TRACES_FLAG = "send_stack_traces";
    public static final boolean SEND_STACK_TRACES_DEFAULT = true;

    public LoggerProcessor(@NotNull CloudBridgeScopes scopes, @NotNull ClusterMetadata clusterMetadata, @NotNull TenantAwareConfigAccessor configAccessor, @NotNull TelemetryPublisher telemetryPublisher, @NotNull TenantDbDao tenantDbDao, @NotNull CloudbridgeFlags flags, @NotNull DataSourceDbDaoCacheWrapper dataSourceDbDao, long batchPeriod) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)configAccessor, (String)"configAccessor");
        Intrinsics.checkNotNullParameter((Object)telemetryPublisher, (String)"telemetryPublisher");
        Intrinsics.checkNotNullParameter((Object)tenantDbDao, (String)"tenantDbDao");
        Intrinsics.checkNotNullParameter((Object)flags, (String)"flags");
        Intrinsics.checkNotNullParameter((Object)dataSourceDbDao, (String)"dataSourceDbDao");
        this.clusterMetadata = clusterMetadata;
        this.configAccessor = configAccessor;
        this.telemetryPublisher = telemetryPublisher;
        this.tenantDbDao = tenantDbDao;
        this.flags = flags;
        this.dataSourceDbDao = dataSourceDbDao;
        this.characterCountBatcher = ChannelBatchProcessorKt.channelBatchProcessor((CoroutineScope)scopes.newScope("Batcher"), (int)1000, (long)batchPeriod, (Function2)((Function2)new Function2<List<? extends JsonObject>, Continuation<? super Unit>, Object>(this, null){
            Object L$1;
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ LoggerProcessor this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var10_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        batch = (List)this.L$0;
                        var3_4 = LoggerProcessor.access$chunkBatchOnCharacterLimit(this.this$0, batch, 19000);
                        var4_5 = this.this$0;
                        $i$f$forEach = false;
                        var6_7 = $this$forEach$iv.iterator();
lbl10:
                        // 3 sources

                        while (var6_7.hasNext()) {
                            element$iv = var6_7.next();
                            chunk = (List)element$iv;
                            $i$a$-forEach-LoggerProcessor$characterCountBatcher$1$1 = false;
                            this.L$0 = var4_5;
                            this.L$1 = var6_7;
                            this.label = 1;
                            v0 = LoggerProcessor.access$processTelemetryBatch(var4_5, chunk, (Continuation)this);
                            if (v0 != var10_2) continue;
                            return var10_2;
                        }
                        break;
                    }
                    case 1: {
                        $i$f$forEach = false;
                        $i$a$-forEach-LoggerProcessor$characterCountBatcher$1$1 = false;
                        var6_7 = (Iterator<T>)this.L$1;
                        var4_5 = (LoggerProcessor)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
                        ** GOTO lbl10
                    }
                }
                return Unit.INSTANCE;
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
        this.batcher = ChannelBatchProcessorKt.channelBatchProcessor((CoroutineScope)scopes.newScope("Batcher"), (int)1000, (long)batchPeriod, (Function2)((Function2)new Function2<List<? extends JsonObject>, Continuation<? super Unit>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ LoggerProcessor this$0;
            {
                this.this$0 = $receiver;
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
                        List batch = (List)this.L$0;
                        this.label = 1;
                        Object object3 = LoggerProcessor.access$processTelemetryBatch(this.this$0, batch, (Continuation)this);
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

            public final Object invoke(List<? extends JsonObject> p1, Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @Inject
    public LoggerProcessor(@NotNull CloudBridgeScopes scopes, @NotNull ClusterMetadata clusterMetadata, @NotNull TenantAwareConfigAccessor configAccessor, @NotNull TelemetryPublisher telemetryPublisher, @NotNull TenantDbDao tenantDbDao, @NotNull CloudbridgeFlags flags, @NotNull DataSourceDbDaoCacheWrapper dataSourceDbDao) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)configAccessor, (String)"configAccessor");
        Intrinsics.checkNotNullParameter((Object)telemetryPublisher, (String)"telemetryPublisher");
        Intrinsics.checkNotNullParameter((Object)tenantDbDao, (String)"tenantDbDao");
        Intrinsics.checkNotNullParameter((Object)flags, (String)"flags");
        Intrinsics.checkNotNullParameter((Object)dataSourceDbDao, (String)"dataSourceDbDao");
        this(scopes, clusterMetadata, configAccessor, telemetryPublisher, tenantDbDao, flags, dataSourceDbDao, 60000L);
    }

    /*
     * Unable to fully structure code
     */
    private final Object processTelemetryBatch(List<? extends JsonObject> var1_1, Continuation<? super Unit> $completion) {
        if (!($completion instanceof processTelemetryBatch.1)) ** GOTO lbl-1000
        var9_3 = $completion;
        if ((var9_3.label & -2147483648) != 0) {
            var9_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ LoggerProcessor this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return LoggerProcessor.access$processTelemetryBatch(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var10_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var3_6 = this;
                $this$processTelemetryBatch_u24lambda_u241 = var3_6;
                $i$a$-runCatching-LoggerProcessor$processTelemetryBatch$2 = false;
                batch.parallelStream().forEach((Consumer<Object>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)V, processTelemetryBatch$lambda$1$lambda$0(kotlin.jvm.functions.Function1 java.lang.Object ), (Ljava/lang/Object;)V)((Function1)((Function1)new Function1<JsonObject, Unit>((LoggerProcessor)$this$processTelemetryBatch_u24lambda_u241){
                    final /* synthetic */ LoggerProcessor $this_runCatching;
                    {
                        this.$this_runCatching = $receiver;
                        super(1);
                    }

                    public final void invoke(JsonObject item) {
                        JsonObject log2 = item.getJsonObject("log");
                        Intrinsics.checkNotNull((Object)log2);
                        LoggerProcessor.access$redactPii(this.$this_runCatching, log2);
                    }
                })));
                $continuation.L$0 = $this$processTelemetryBatch_u24lambda_u241;
                $continuation.label = 1;
                v0 = super.getMessage((List<? extends JsonObject>)batch, (Continuation<? super TelemetryMessage<List<JsonObject>>>)$continuation);
                ** if (v0 != var10_5) goto lbl24
lbl23:
                // 1 sources

                return var10_5;
lbl24:
                // 1 sources

                ** GOTO lbl32
            }
            case 1: {
                $i$a$-runCatching-LoggerProcessor$processTelemetryBatch$2 = false;
                $this$processTelemetryBatch_u24lambda_u241 = (LoggerProcessor)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl32:
                // 2 sources

                msg = (TelemetryMessage)v0;
                v1 = $this$processTelemetryBatch_u24lambda_u241.telemetryPublisher;
                var7_13 = JsonObject.mapFrom((Object)msg);
                Intrinsics.checkNotNullExpressionValue((Object)var7_13, (String)"mapFrom(...)");
                $continuation.L$0 = null;
                $continuation.label = 2;
                v2 = v1.publish(var7_13, (Continuation<? super HttpResponse<Buffer>>)$continuation);
                ** if (v2 != var10_5) goto lbl41
lbl40:
                // 1 sources

                return var10_5;
lbl41:
                // 1 sources

                ** GOTO lbl48
            }
            case 2: {
                $i$a$-runCatching-LoggerProcessor$processTelemetryBatch$2 = false;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v2 = $result;
lbl48:
                    // 2 sources

                    $this$processTelemetryBatch_u24lambda_u241 = Result.constructor-impl((Object)((HttpResponse)v2));
                }
                catch (Throwable $i$a$-runCatching-LoggerProcessor$processTelemetryBatch$2) {
                    $this$processTelemetryBatch_u24lambda_u241 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-LoggerProcessor$processTelemetryBatch$2));
                }
                var3_6 = $this$processTelemetryBatch_u24lambda_u241;
                if (Result.isSuccess-impl((Object)var3_6)) {
                    it = (HttpResponse)var3_6;
                    $i$a$-onSuccess-LoggerProcessor$processTelemetryBatch$3 = false;
                    LoggerProcessor.logger.info((Function0)new Function0<Object>((HttpResponse<Buffer>)it){
                        final /* synthetic */ HttpResponse<Buffer> $it;
                        {
                            this.$it = $it;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Response from active telemetry: " + this.$it.bodyAsString();
                        }
                    });
                }
                v3 = Result.exceptionOrNull-impl((Object)var3_6);
                if (v3 != null) {
                    it = var4_7 = v3;
                    $i$a$-onFailure-LoggerProcessor$processTelemetryBatch$4 = false;
                    LoggerProcessor.logger.error(it, (Function0)processTelemetryBatch.4.1.INSTANCE);
                }
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object getMessage(List<? extends JsonObject> var1_1, Continuation<? super TelemetryMessage<List<JsonObject>>> $completion) {
        if (!($completion instanceof getMessage.1)) ** GOTO lbl-1000
        var15_3 = $completion;
        if ((var15_3.label & -2147483648) != 0) {
            var15_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ LoggerProcessor this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return LoggerProcessor.access$getMessage(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var16_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = payload;
                $continuation.label = 1;
                v0 = this.tenantDbDao.getAllFast((Continuation)$continuation);
                if (v0 == var16_5) {
                    return var16_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                payload = (List)$continuation.L$1;
                this = (LoggerProcessor)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                $this$map$iv = (Iterable)v0;
                $i$f$map = false;
                var6_8 = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                for (T item$iv$iv : $this$mapTo$iv$iv) {
                    var11_13 = (Tenant)item$iv$iv;
                    var13_15 = destination$iv$iv;
                    $i$a$-map-LoggerProcessor$getMessage$tenantIds$1 = false;
                    var13_15.add(it.getId());
                }
                tenantIds = (List)destination$iv$iv;
                $continuation.L$0 = this;
                $continuation.L$1 = payload;
                $continuation.label = 2;
                v1 = GetPixelsForAllTenantsKt.getPixelsForAllTenants(tenantIds, this.dataSourceDbDao, (Continuation<? super List<String>>)$continuation);
                if (v1 == var16_5) {
                    return var16_5;
                }
                ** GOTO lbl49
            }
            case 2: {
                payload = (List)$continuation.L$1;
                this = (LoggerProcessor)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl49:
                // 2 sources

                pixels = (List)v1;
                return new TelemetryMessage<List>("telemetry-logger", this.clusterMetadata.getAppVersion(), String.valueOf(Instant.now().getEpochSecond()), "telemetry-logger-v1", pixels, payload);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final void redactPii(JsonObject log2) {
        String stackTrace;
        String string;
        String message;
        String string2 = log2.getString("message");
        if (string2 == null) {
            string2 = message = "null";
        }
        if ((string = log2.getString("stack_trace")) == null) {
            string = "null";
        }
        if (Intrinsics.areEqual((Object)(stackTrace = string), (Object)"null")) {
            logger.trace((Function0)new Function0<Object>(log2){
                final /* synthetic */ JsonObject $log;
                {
                    this.$log = $log;
                    super(0);
                }

                public final Object invoke() {
                    return "Empty stack trace logger found, raw data: " + this.$log;
                }
            });
        }
        log2.put("message", (Object)PIIRedactionUtil.Companion.maskMessage(message));
        log2.put("stack_trace", (Object)PIIRedactionUtil.Companion.maskMessage(stackTrace));
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object publish(@NotNull JsonArray var1_1, @NotNull Continuation<? super String> $completion) {
        if (!($completion instanceof publish.1)) ** GOTO lbl-1000
        var15_3 = $completion;
        if ((var15_3.label & -2147483648) != 0) {
            var15_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                boolean Z$0;
                /* synthetic */ Object result;
                final /* synthetic */ LoggerProcessor this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.publish(null, (Continuation<? super String>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var16_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = payload;
                $continuation.label = 1;
                v0 = this.configAccessor.readConfigFast(Reflection.getOrCreateKotlinClass(SolutionsHubConfig.class), (Continuation)$continuation);
                if (v0 == var16_5) {
                    return var16_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                payload = (JsonArray)$continuation.L$1;
                this = (LoggerProcessor)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                shouldUseActiveTelemetry = ((SolutionsHubConfig)v0).getShouldUseActiveTelemetry();
                $continuation.L$0 = this;
                $continuation.L$1 = payload;
                $continuation.Z$0 = shouldUseActiveTelemetry;
                $continuation.label = 2;
                v1 = this.flags.get("logger_processor", (Continuation)$continuation);
                if (v1 == var16_5) {
                    return var16_5;
                }
                ** GOTO lbl39
            }
            case 2: {
                shouldUseActiveTelemetry = $continuation.Z$0;
                payload = (JsonArray)$continuation.L$1;
                this = (LoggerProcessor)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl39:
                // 2 sources

                v2 = ((CloudbridgeFlagSet)v1).getBool("send_stack_traces");
                v3 = shouldSendStackTraces = v2 != null ? v2 : true;
                if (!shouldUseActiveTelemetry || !shouldSendStackTraces) {
                    return "Active telemetry or Send Stack traces flag disabled";
                }
                $this$forEach$iv = (Iterable)payload;
                $i$f$forEach = false;
                var7_10 = $this$forEach$iv.iterator();
lbl46:
                // 3 sources

                while (var7_10.hasNext()) {
                    it = element$iv = var7_10.next();
                    $i$a$-forEach-LoggerProcessor$publish$2 = false;
                    Intrinsics.checkNotNull(it, (String)"null cannot be cast to non-null type io.vertx.core.json.JsonObject");
                    obj = (JsonObject)it;
                    try {
                        $i$a$-runCatching-LoggerProcessor$publish$2$1 = false;
                        log = obj.getJsonObject("log");
                        if (log.containsKey("log")) {
                            obj.put("log", (Object)new JsonObject(log.getString("log")));
                        }
                        var12_16 = Result.constructor-impl((Object)Unit.INSTANCE);
                    }
                    catch (Throwable var13_19) {
                        var12_16 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var13_19));
                    }
                    $continuation.L$0 = this;
                    $continuation.L$1 = var7_10;
                    $continuation.label = 3;
                    v4 = this.batcher.send((Object)obj, (Continuation)$continuation);
                    if (v4 != var16_5) continue;
                    return var16_5;
                }
                break;
            }
            case 3: {
                $i$f$forEach = false;
                $i$a$-forEach-LoggerProcessor$publish$2 = false;
                var7_10 = (Iterator<T>)$continuation.L$1;
                this = (LoggerProcessor)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v4 = $result;
                    ** GOTO lbl46
                }
                catch (Exception e) {
                    LoggerProcessor.logger.error((Throwable)e, (Function0)publish.2.2.INSTANCE);
                    return "Error processing log - " + e.getMessage();
                }
            }
        }
        return "Error logs processed";
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object publishStream(@NotNull Flow<? extends JsonObject> var1_1, @NotNull Continuation<? super String> $completion) {
        if (!($completion instanceof publishStream.1)) ** GOTO lbl-1000
        var8_3 = $completion;
        if ((var8_3.label & -2147483648) != 0) {
            var8_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                boolean Z$0;
                /* synthetic */ Object result;
                final /* synthetic */ LoggerProcessor this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.publishStream(null, (Continuation<? super String>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var9_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = payload;
                $continuation.label = 1;
                v0 = this.configAccessor.readConfigFast(Reflection.getOrCreateKotlinClass(SolutionsHubConfig.class), (Continuation)$continuation);
                if (v0 == var9_5) {
                    return var9_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                payload = (Flow)$continuation.L$1;
                this = (LoggerProcessor)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                shouldUseActiveTelemetry = ((SolutionsHubConfig)v0).getShouldUseActiveTelemetry();
                $continuation.L$0 = this;
                $continuation.L$1 = payload;
                $continuation.Z$0 = shouldUseActiveTelemetry;
                $continuation.label = 2;
                v1 = this.flags.get("logger_processor", (Continuation)$continuation);
                if (v1 == var9_5) {
                    return var9_5;
                }
                ** GOTO lbl39
            }
            case 2: {
                shouldUseActiveTelemetry = $continuation.Z$0;
                payload = (Flow)$continuation.L$1;
                this = (LoggerProcessor)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl39:
                // 2 sources

                v2 = ((CloudbridgeFlagSet)v1).getBool("send_stack_traces");
                v3 = shouldSendStackTraces = v2 != null ? v2 : true;
                if (!shouldUseActiveTelemetry || !shouldSendStackTraces) {
                    return "Active telemetry or Send Stack traces flag disabled";
                }
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.label = 3;
                v4 = payload.collect(new FlowCollector(this){
                    final /* synthetic */ LoggerProcessor this$0;
                    {
                        this.this$0 = $receiver;
                    }

                    /*
                     * Unable to fully structure code
                     */
                    public final Object emit(JsonObject var1_1, Continuation<? super Unit> $completion) {
                        if (!($completion instanceof publishStream.emit.1)) ** GOTO lbl-1000
                        var6_3 = $completion;
                        if ((var6_3.label & -2147483648) != 0) {
                            var6_3.label -= -2147483648;
                        } else lbl-1000:
                        // 2 sources

                        {
                            $continuation = new ContinuationImpl(this, $completion){
                                /* synthetic */ Object result;
                                final /* synthetic */ publishStream.2<T> this$0;
                                int label;
                                {
                                    this.this$0 = this$0;
                                    super($completion);
                                }

                                public final Object invokeSuspend(Object $result) {
                                    this.result = $result;
                                    this.label |= Integer.MIN_VALUE;
                                    return this.this$0.emit(null, (Continuation<Unit>)((Continuation)this));
                                }
                            };
                        }
                        $result = $continuation.result;
                        var7_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch ($continuation.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)$result);
                                try {
                                    $i$a$-runCatching-LoggerProcessor$publishStream$2$1 = false;
                                    log = obj.getJsonObject("log");
                                    if (log.containsKey("log")) {
                                        obj.put("log", (Object)new JsonObject(log.getString("log")));
                                    }
                                    $i$a$-runCatching-LoggerProcessor$publishStream$2$1 = Result.constructor-impl((Object)Unit.INSTANCE);
                                }
                                catch (Throwable var4_11) {
                                    $i$a$-runCatching-LoggerProcessor$publishStream$2$1 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var4_11));
                                }
                                $continuation.label = 1;
                                v0 = LoggerProcessor.access$getCharacterCountBatcher$p(this.this$0).send((Object)obj, (Continuation)$continuation);
                                ** if (v0 != var7_5) goto lbl32
lbl31:
                                // 1 sources

                                return var7_5;
lbl32:
                                // 1 sources

                                ** GOTO lbl43
                            }
                            case 1: {
                                try {
                                    ResultKt.throwOnFailure((Object)$result);
                                    v0 = $result;
                                }
                                catch (Exception e) {
                                    LoggerProcessor.access$getLogger$cp().error((Throwable)e, (Function0)publishStream.2.INSTANCE);
                                    "Error processing log - " + e.getMessage();
                                }
lbl43:
                                // 3 sources

                                return Unit.INSTANCE;
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }, (Continuation)$continuation);
                ** if (v4 != var9_5) goto lbl51
lbl50:
                // 1 sources

                return var9_5;
lbl51:
                // 1 sources

                ** GOTO lbl57
            }
            case 3: {
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v4 = $result;
lbl57:
                    // 2 sources

                    var5_8 = "Error logs processed";
                }
                catch (Exception e) {
                    LoggerProcessor.logger.error((Throwable)e, (Function0)publishStream.3.INSTANCE);
                    var5_8 = "Error processing log - " + e.getMessage();
                }
                return var5_8;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final List<List<JsonObject>> chunkBatchOnCharacterLimit(List<? extends JsonObject> batch, int maxCharLimit) {
        List chunks = new ArrayList();
        List currentChunk = new ArrayList();
        for (JsonObject jsonObject : batch) {
            int singleItemLength;
            List candidateChunk = CollectionsKt.plus((Collection)currentChunk, (Iterable)((Iterable)jsonObject));
            JsonArray candidateArray = new JsonArray(candidateChunk);
            if (candidateArray.encode().length() <= maxCharLimit) {
                currentChunk.add(jsonObject);
                continue;
            }
            if (!((Collection)currentChunk).isEmpty()) {
                chunks.add(currentChunk);
            }
            if ((singleItemLength = new JsonArray(CollectionsKt.listOf((Object)jsonObject)).encode().length()) > maxCharLimit) {
                chunks.add(CollectionsKt.listOf((Object)jsonObject));
                currentChunk = new ArrayList();
                continue;
            }
            Object[] objectArray = new JsonObject[]{jsonObject};
            currentChunk = CollectionsKt.mutableListOf((Object[])objectArray);
        }
        if (!((Collection)currentChunk).isEmpty()) {
            chunks.add(currentChunk);
        }
        return chunks;
    }

    public final void close() {
        SendChannel.DefaultImpls.close$default(this.batcher, null, (int)1, null);
        SendChannel.DefaultImpls.close$default(this.characterCountBatcher, null, (int)1, null);
    }

    private static final void processTelemetryBatch$lambda$1$lambda$0(Function1 $tmp0, Object p0) {
        $tmp0.invoke(p0);
    }

    public static final /* synthetic */ Object access$processTelemetryBatch(LoggerProcessor $this, List batch, Continuation $completion) {
        return $this.processTelemetryBatch(batch, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$getMessage(LoggerProcessor $this, List payload, Continuation $completion) {
        return $this.getMessage(payload, (Continuation<? super TelemetryMessage<List<JsonObject>>>)$completion);
    }

    public static final /* synthetic */ SendChannel access$getCharacterCountBatcher$p(LoggerProcessor $this) {
        return $this.characterCountBatcher;
    }

    public static final /* synthetic */ KLogger access$getLogger$cp() {
        return logger;
    }

    public static final /* synthetic */ void access$redactPii(LoggerProcessor $this, JsonObject log2) {
        $this.redactPii(log2);
    }

    public static final /* synthetic */ List access$chunkBatchOnCharacterLimit(LoggerProcessor $this, List batch, int maxCharLimit) {
        return $this.chunkBatchOnCharacterLimit(batch, maxCharLimit);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0006X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0006X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0011"}, d2={"Lcom/facebook/business/cloudbridge/telemetry/web/LoggerProcessor$Companion;", "", "()V", "BATCH_PUBLISH_PERIOD", "", "LOGGER_PROCESSOR_FLAGSET", "", "MAX_BATCH_CHARACTER_SIZE", "", "MAX_BATCH_SIZE", "PAYLOAD_VERSION", "SEND_STACK_TRACES_DEFAULT", "", "SEND_STACK_TRACES_FLAG", "SYSTEM", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.libs.common.v2-common-telemetry.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

