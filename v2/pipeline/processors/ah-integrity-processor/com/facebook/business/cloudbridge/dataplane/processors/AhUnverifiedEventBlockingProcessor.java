/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics$DefaultImpls
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTracker
 *  com.facebook.business.cloudbridge.metrics.eventmetrics.Counters
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ProcessableEvent
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent
 *  com.facebook.business.pipeline.api.PipelineSinkProcessor
 *  com.facebook.business.pipeline.api.PipelineSinkProcessor$DefaultImpls
 *  io.vertx.core.json.JsonArray
 *  io.vertx.core.json.JsonObject
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.SetsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.dataplane.processors;

import com.facebook.business.cloudbridge.dataplane.processors.AhUnverifiedEventBlockingProcessor;
import com.facebook.business.cloudbridge.dataplane.processors.AhintegrityProcessorUtil;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTracker;
import com.facebook.business.cloudbridge.metrics.eventmetrics.Counters;
import com.facebook.business.cloudbridge.service.eventbridge.data.ProcessableEvent;
import com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent;
import com.facebook.business.pipeline.api.PipelineSinkProcessor;
import io.vertx.core.json.JsonArray;
import io.vertx.core.json.JsonObject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\u0018\u0000 !2\u00020\u0001:\u0001!B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ&\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0082@\u00a2\u0006\u0002\u0010\u0012J\u0016\u0010\u0013\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0014H\u0082@\u00a2\u0006\u0002\u0010\u0015J\u0016\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0010H\u0082@\u00a2\u0006\u0002\u0010\u0018J\u0018\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00100\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0010H\u0002J\u001e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0082@\u00a2\u0006\u0002\u0010\u001eJ\u001c\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00140 2\u0006\u0010\r\u001a\u00020\u0014H\u0096@\u00a2\u0006\u0002\u0010\u0015R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\""}, d2={"Lcom/facebook/business/cloudbridge/dataplane/processors/AhUnverifiedEventBlockingProcessor;", "Lcom/facebook/business/pipeline/api/PipelineSinkProcessor;", "counters", "Lcom/facebook/business/cloudbridge/metrics/eventmetrics/Counters;", "ahintegrityProcessorUtil", "Lcom/facebook/business/cloudbridge/dataplane/processors/AhintegrityProcessorUtil;", "metrics", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;", "(Lcom/facebook/business/cloudbridge/metrics/eventmetrics/Counters;Lcom/facebook/business/cloudbridge/dataplane/processors/AhintegrityProcessorUtil;Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;)V", "protectedDataTracker", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker;", "blockUnverifiedEventNamesForApp", "", "event", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent;", "destinationId", "", "tenantId", "(Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "blockUnverifiedEventNamesForPixel", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ProcessableEvent;", "(Lcom/facebook/business/cloudbridge/service/eventbridge/data/ProcessableEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUnverifiedEventDataFromPixelConfig", "metaPixelId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUnverifiedEventNames", "", "unverifiedConfigData", "getUnverifiedEventNamesForApp", "Lio/vertx/core/json/JsonArray;", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "process", "", "Companion", "signals.cloudbridge.v2.pipeline.processors.ah-integrity-processor.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAhUnverifiedEventBlockingProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AhUnverifiedEventBlockingProcessor.kt\ncom/facebook/business/cloudbridge/dataplane/processors/AhUnverifiedEventBlockingProcessor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,148:1\n1#2:149\n1557#3:150\n1628#3,3:151\n*S KotlinDebug\n*F\n+ 1 AhUnverifiedEventBlockingProcessor.kt\ncom/facebook/business/cloudbridge/dataplane/processors/AhUnverifiedEventBlockingProcessor\n*L\n94#1:150\n94#1:151,3\n*E\n"})
public final class AhUnverifiedEventBlockingProcessor
implements PipelineSinkProcessor {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final Counters counters;
    @NotNull
    private final AhintegrityProcessorUtil ahintegrityProcessorUtil;
    @NotNull
    private final CloudbridgeMetrics metrics;
    @NotNull
    private final CloudbridgeMetricsTracker protectedDataTracker;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public AhUnverifiedEventBlockingProcessor(@NotNull Counters counters, @NotNull AhintegrityProcessorUtil ahintegrityProcessorUtil, @NotNull CloudbridgeMetrics metrics) {
        Intrinsics.checkNotNullParameter((Object)counters, (String)"counters");
        Intrinsics.checkNotNullParameter((Object)ahintegrityProcessorUtil, (String)"ahintegrityProcessorUtil");
        Intrinsics.checkNotNullParameter((Object)metrics, (String)"metrics");
        this.counters = counters;
        this.ahintegrityProcessorUtil = ahintegrityProcessorUtil;
        this.metrics = metrics;
        this.protectedDataTracker = CloudbridgeMetrics.DefaultImpls.tracker$default((CloudbridgeMetrics)this.metrics, (String)"ah-unverified-event-blocking-processor", (boolean)false, (int)2, null);
    }

    /*
     * Exception decompiling
     */
    @Nullable
    public Object process(@NotNull ProcessableEvent var1_1, @NotNull Continuation<? super List<ProcessableEvent>> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [7[CASE], 5[SWITCH]], but top level block is 1[TRYBLOCK]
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
     * Unable to fully structure code
     */
    private final Object getUnverifiedEventDataFromPixelConfig(String var1_1, Continuation<? super String> $completion) {
        if (!($completion instanceof getUnverifiedEventDataFromPixelConfig.1)) ** GOTO lbl-1000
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
                final /* synthetic */ AhUnverifiedEventBlockingProcessor this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return AhUnverifiedEventBlockingProcessor.access$getUnverifiedEventDataFromPixelConfig(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var9_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = metaPixelId;
                $continuation.label = 1;
                v0 = AhintegrityProcessorUtil.getCachedPixelIntegrityResponse$default(this.ahintegrityProcessorUtil, metaPixelId, null, (Continuation)$continuation, 2, null);
                if (v0 == var9_5) {
                    return var9_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                metaPixelId = (String)$continuation.L$1;
                this = (AhUnverifiedEventBlockingProcessor)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                if (!((var4_7 = (CharSequence)(metaPixelConfigResponse = (String)v0)) == null || var4_7.length() == 0) && (isOptin = this.ahintegrityProcessorUtil.isOptinPixelIntegrityFeature(metaPixelConfigResponse, optInResponse = "instance.optIn(\"" + metaPixelId + "\", \"EventValidation\", true)"))) {
                    expectedRules = "config.set(\"" + metaPixelId + "\", \"eventValidation\", ";
                    return this.ahintegrityProcessorUtil.getJsonString(metaPixelConfigResponse, expectedRules);
                }
                return "";
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - void declaration
     */
    private final Set<String> getUnverifiedEventNames(String unverifiedConfigData) {
        CharSequence charSequence = unverifiedConfigData;
        if (charSequence == null || charSequence.length() == 0) {
            return SetsKt.emptySet();
        }
        JsonObject jsonObject = new JsonObject(unverifiedConfigData);
        JsonArray unverifiedEventNames = jsonObject.getJsonArray("unverifiedEventNames");
        if (!unverifiedEventNames.isEmpty()) {
            void $this$mapTo$iv$iv;
            Intrinsics.checkNotNull((Object)unverifiedEventNames);
            Iterable $this$map$iv = (Iterable)unverifiedEventNames;
            boolean $i$f$map = false;
            Iterable iterable = $this$map$iv;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
            boolean $i$f$mapTo = false;
            Iterator iterator = $this$mapTo$iv$iv.iterator();
            while (iterator.hasNext()) {
                void it;
                Object item$iv$iv;
                Object t = item$iv$iv = iterator.next();
                Collection collection = destination$iv$iv;
                boolean bl = false;
                Intrinsics.checkNotNull((Object)it, (String)"null cannot be cast to non-null type kotlin.String");
                collection.add((String)it);
            }
            return CollectionsKt.toSet((Iterable)((List)destination$iv$iv));
        }
        return SetsKt.emptySet();
    }

    /*
     * Unable to fully structure code
     */
    private final Object blockUnverifiedEventNamesForPixel(ProcessableEvent var1_1, Continuation<? super Boolean> $completion) {
        if (!($completion instanceof blockUnverifiedEventNamesForPixel.1)) ** GOTO lbl-1000
        var8_3 = $completion;
        if ((var8_3.label & -2147483648) != 0) {
            var8_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ AhUnverifiedEventBlockingProcessor this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return AhUnverifiedEventBlockingProcessor.access$blockUnverifiedEventNamesForPixel(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var9_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                eventName = event.getServerSideEvent().getEventName();
                $continuation.L$0 = this;
                $continuation.L$1 = event;
                $continuation.L$2 = eventName;
                $continuation.label = 1;
                v0 = this.ahintegrityProcessorUtil.getPixelId(event, (Continuation<? super String>)$continuation);
                if (v0 == var9_5) {
                    return var9_5;
                }
                ** GOTO lbl27
            }
            case 1: {
                eventName = (String)$continuation.L$2;
                event = (ProcessableEvent)$continuation.L$1;
                this = (AhUnverifiedEventBlockingProcessor)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl27:
                // 2 sources

                metaPixelId = (String)v0;
                $continuation.L$0 = this;
                $continuation.L$1 = event;
                $continuation.L$2 = eventName;
                $continuation.label = 2;
                v1 = this.getUnverifiedEventDataFromPixelConfig(metaPixelId, (Continuation<? super String>)$continuation);
                if (v1 == var9_5) {
                    return var9_5;
                }
                ** GOTO lbl42
            }
            case 2: {
                eventName = (String)$continuation.L$2;
                event = (ProcessableEvent)$continuation.L$1;
                this = (AhUnverifiedEventBlockingProcessor)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl42:
                // 2 sources

                if (((Collection)(unverifiedEventNames = this.getUnverifiedEventNames(unverifiedConfigData = (String)v1))).isEmpty() == false && CollectionsKt.contains((Iterable)unverifiedEventNames, (Object)eventName)) {
                    AhUnverifiedEventBlockingProcessor.logger.debug((Function0)new Function0<Object>(eventName, event){
                        final /* synthetic */ String $eventName;
                        final /* synthetic */ ProcessableEvent $event;
                        {
                            this.$eventName = $eventName;
                            this.$event = $event;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Dropping event - eventName " + this.$eventName + " is in the pixel unverified event name block list (destinationId: " + this.$event.getDestinationId() + ")";
                        }
                    });
                    return Boxing.boxBoolean((boolean)true);
                }
                return Boxing.boxBoolean((boolean)false);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object getUnverifiedEventNamesForApp(String var1_1, String var2_2, Continuation<? super JsonArray> $completion) {
        if (!($completion instanceof getUnverifiedEventNamesForApp.1)) ** GOTO lbl-1000
        var7_4 = $completion;
        if ((var7_4.label & -2147483648) != 0) {
            var7_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ AhUnverifiedEventBlockingProcessor this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return AhUnverifiedEventBlockingProcessor.access$getUnverifiedEventNamesForApp(this.this$0, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var8_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.ahintegrityProcessorUtil.getCachedIntegrityAppResponse((String)destinationId, (String)tenantId, (Continuation<? super JsonArray>)$continuation);
                if (v0 == var8_6) {
                    return var8_6;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                if (!(appIntegrityConfigResponse = (JsonArray)v0).isEmpty() && appIntegrityConfigResponse.getJsonObject(0).containsKey("app_unverified_event")) {
                    appUnverifiedEvents = appIntegrityConfigResponse.getJsonObject(0).getJsonArray("app_unverified_event");
                    v1 = appUnverifiedEvents;
                    if (v1 == null) {
                        v1 = new JsonArray();
                    }
                    return v1;
                }
                return new JsonArray();
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object blockUnverifiedEventNamesForApp(ServerSideEvent var1_1, String var2_2, String var3_3, Continuation<? super Boolean> $completion) {
        if (!($completion instanceof blockUnverifiedEventNamesForApp.1)) ** GOTO lbl-1000
        var8_5 = $completion;
        if ((var8_5.label & -2147483648) != 0) {
            var8_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ AhUnverifiedEventBlockingProcessor this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return AhUnverifiedEventBlockingProcessor.access$blockUnverifiedEventNamesForApp(this.this$0, null, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var9_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                eventName = event.getEventName();
                $continuation.L$0 = destinationId;
                $continuation.L$1 = eventName;
                $continuation.label = 1;
                v0 = this.getUnverifiedEventNamesForApp(destinationId, (String)tenantId, (Continuation<? super JsonArray>)$continuation);
                if (v0 == var9_7) {
                    return var9_7;
                }
                ** GOTO lbl25
            }
            case 1: {
                eventName = (String)$continuation.L$1;
                destinationId = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl25:
                // 2 sources

                if ((unverifiedEventNames = (JsonArray)v0).contains((Object)eventName)) {
                    AhUnverifiedEventBlockingProcessor.logger.debug((Function0)new Function0<Object>(eventName, destinationId){
                        final /* synthetic */ String $eventName;
                        final /* synthetic */ String $destinationId;
                        {
                            this.$eventName = $eventName;
                            this.$destinationId = $destinationId;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Dropping event - eventName " + this.$eventName + " is in the pixel unverified event name block list (destinationId: " + this.$destinationId + ")";
                        }
                    });
                    return Boxing.boxBoolean((boolean)true);
                }
                return Boxing.boxBoolean((boolean)false);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @NotNull
    public String getName() {
        return PipelineSinkProcessor.DefaultImpls.getName((PipelineSinkProcessor)this);
    }

    @Nullable
    public Object stop(@NotNull Continuation<? super Unit> $completion) {
        return PipelineSinkProcessor.DefaultImpls.stop((PipelineSinkProcessor)this, $completion);
    }

    public static final /* synthetic */ Object access$getUnverifiedEventDataFromPixelConfig(AhUnverifiedEventBlockingProcessor $this, String metaPixelId, Continuation $completion) {
        return $this.getUnverifiedEventDataFromPixelConfig(metaPixelId, (Continuation<? super String>)$completion);
    }

    public static final /* synthetic */ Object access$blockUnverifiedEventNamesForPixel(AhUnverifiedEventBlockingProcessor $this, ProcessableEvent event, Continuation $completion) {
        return $this.blockUnverifiedEventNamesForPixel(event, (Continuation<? super Boolean>)$completion);
    }

    public static final /* synthetic */ Object access$getUnverifiedEventNamesForApp(AhUnverifiedEventBlockingProcessor $this, String destinationId, String tenantId, Continuation $completion) {
        return $this.getUnverifiedEventNamesForApp(destinationId, tenantId, (Continuation<? super JsonArray>)$completion);
    }

    public static final /* synthetic */ Object access$blockUnverifiedEventNamesForApp(AhUnverifiedEventBlockingProcessor $this, ServerSideEvent event, String destinationId, String tenantId, Continuation $completion) {
        return $this.blockUnverifiedEventNamesForApp(event, destinationId, tenantId, (Continuation<? super Boolean>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/processors/AhUnverifiedEventBlockingProcessor$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.pipeline.processors.ah-integrity-processor.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

