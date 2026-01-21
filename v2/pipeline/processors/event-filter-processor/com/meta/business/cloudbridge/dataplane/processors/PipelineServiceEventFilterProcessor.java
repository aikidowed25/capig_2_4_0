/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.metrics.eventmetrics.Counters
 *  com.facebook.business.cloudbridge.queue.QueueService
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ConversionKt
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.EventFilterProcessorConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ProcessorConfig
 *  com.facebook.business.pipeline.api.PipelineProcessor
 *  com.facebook.business.pipeline.api.PipelineProcessor$DefaultImpls
 *  com.facebook.business.pipeline.api.vos.PipelineDataRequestVO
 *  com.meta.business.cloudbridge.util.PipelineUtilsKt
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.SetsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.reflect.KClass
 *  kotlin.text.Regex
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.meta.business.cloudbridge.dataplane.processors;

import com.facebook.business.cloudbridge.metrics.eventmetrics.Counters;
import com.facebook.business.cloudbridge.queue.QueueService;
import com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent;
import com.facebook.business.cloudbridge.storage.config.dataobjects.ConversionKt;
import com.facebook.business.cloudbridge.storage.config.dataobjects.EventFilterProcessorConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.ProcessorConfig;
import com.facebook.business.pipeline.api.PipelineProcessor;
import com.facebook.business.pipeline.api.vos.PipelineDataRequestVO;
import com.meta.business.cloudbridge.dataplane.processors.FilterParametersConfig;
import com.meta.business.cloudbridge.dataplane.processors.PipelineServiceEventFilterProcessor;
import com.meta.business.cloudbridge.util.PipelineUtilsKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.text.Regex;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J$\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0094@\u00a2\u0006\u0002\u0010\u000eJ\u000e\u0010\u000f\u001a\u00020\rH\u0094@\u00a2\u0006\u0002\u0010\u0010J,\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\b2\b\b\u0002\u0010\u0016\u001a\u00020\rH\u0002J\u0016\u0010\u0017\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\u0018J(\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\bH\u0082@\u00a2\u0006\u0002\u0010\u001eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006 "}, d2={"Lcom/meta/business/cloudbridge/dataplane/processors/PipelineServiceEventFilterProcessor;", "Lcom/facebook/business/pipeline/api/PipelineProcessor;", "counters", "Lcom/facebook/business/cloudbridge/metrics/eventmetrics/Counters;", "queueService", "Lcom/facebook/business/cloudbridge/queue/QueueService;", "(Lcom/facebook/business/cloudbridge/metrics/eventmetrics/Counters;Lcom/facebook/business/cloudbridge/queue/QueueService;)V", "buildFilterParameters", "Lcom/meta/business/cloudbridge/dataplane/processors/FilterParametersConfig;", "data", "Lcom/facebook/business/pipeline/api/vos/PipelineDataRequestVO;", "defaultBlockedEvents", "", "", "(Lcom/facebook/business/pipeline/api/vos/PipelineDataRequestVO;Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getEventNameValidationRegex", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isEventAuthorized", "", "eventName", "websiteDomain", "filterParametersConfig", "eventNameValidationString", "process", "(Lcom/facebook/business/pipeline/api/vos/PipelineDataRequestVO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processEvent", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent;", "dataSourceId", "event", "filterConfig", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent;Lcom/meta/business/cloudbridge/dataplane/processors/FilterParametersConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.pipeline.processors.event-filter-processor.jar-java17"})
@SourceDebugExtension(value={"SMAP\nPipelineServiceEventFilterProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PipelineServiceEventFilterProcessor.kt\ncom/meta/business/cloudbridge/dataplane/processors/PipelineServiceEventFilterProcessor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,156:1\n774#2:157\n865#2,2:158\n1611#2,9:160\n1863#2:169\n1864#2:171\n1620#2:172\n1#3:170\n1#3:173\n*S KotlinDebug\n*F\n+ 1 PipelineServiceEventFilterProcessor.kt\ncom/meta/business/cloudbridge/dataplane/processors/PipelineServiceEventFilterProcessor\n*L\n44#1:157\n44#1:158,2\n50#1:160,9\n50#1:169\n50#1:171\n50#1:172\n50#1:170\n*E\n"})
public class PipelineServiceEventFilterProcessor
implements PipelineProcessor {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final Counters counters;
    @NotNull
    private final QueueService queueService;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);
    @NotNull
    private static final Set<String> BLOCKED_EVENTS;

    @Inject
    public PipelineServiceEventFilterProcessor(@NotNull Counters counters, @NotNull QueueService queueService) {
        Intrinsics.checkNotNullParameter((Object)counters, (String)"counters");
        Intrinsics.checkNotNullParameter((Object)queueService, (String)"queueService");
        this.counters = counters;
        this.queueService = queueService;
    }

    @Nullable
    public Object process(@NotNull PipelineDataRequestVO data, @NotNull Continuation<? super PipelineDataRequestVO> $completion) {
        return PipelineServiceEventFilterProcessor.process$suspendImpl(this, data, $completion);
    }

    /*
     * Unable to fully structure code
     */
    static /* synthetic */ Object process$suspendImpl(PipelineServiceEventFilterProcessor var0, PipelineDataRequestVO var1_1, Continuation<? super PipelineDataRequestVO> $completion) {
        if (!($completion instanceof process.1)) ** GOTO lbl-1000
        var21_3 = $completion;
        if ((var21_3.label & -2147483648) != 0) {
            var21_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(var0, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                /* synthetic */ Object result;
                final /* synthetic */ PipelineServiceEventFilterProcessor this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return PipelineServiceEventFilterProcessor.process$suspendImpl(this.this$0, null, (Continuation<? super PipelineDataRequestVO>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var22_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                if (Intrinsics.areEqual((Object)data.getTenantId(), (Object)"DefaultSystemTenant")) {
                    $this$filter$iv = data.getEventList();
                    $i$f$filter = false;
                    var6_10 = $this$filter$iv;
                    destination$iv$iv = new ArrayList<E>();
                    $i$f$filterTo = false;
                    for (T element$iv$iv : $this$filterTo$iv$iv) {
                        event = (ServerSideEvent)element$iv$iv;
                        $i$a$-filter-PipelineServiceEventFilterProcessor$process$filteredEvents$1 = false;
                        if (!(CollectionsKt.contains((Iterable)PipelineServiceEventFilterProcessor.BLOCKED_EVENTS, (Object)event.getEventName()) == false)) continue;
                        destination$iv$iv.add(element$iv$iv);
                    }
                    filteredEvents = (List)destination$iv$iv;
                    return PipelineDataRequestVO.copy$default((PipelineDataRequestVO)data, null, null, null, null, null, (List)filteredEvents, null, (long)0L, null, null, null, null, (int)4063, null);
                }
                $continuation.L$0 = $this;
                $continuation.L$1 = data;
                $continuation.label = 1;
                v0 = $this.buildFilterParameters(data, PipelineServiceEventFilterProcessor.BLOCKED_EVENTS, (Continuation<? super FilterParametersConfig>)$continuation);
                if (v0 == var22_5) {
                    return var22_5;
                }
                ** GOTO lbl39
            }
            case 1: {
                data = (PipelineDataRequestVO)$continuation.L$1;
                $this = (PipelineServiceEventFilterProcessor)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl39:
                // 2 sources

                filterConfig = (FilterParametersConfig)v0;
                $this$mapNotNull$iv = data.getEventList();
                $i$f$mapNotNull = false;
                destination$iv$iv = $this$mapNotNull$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$mapNotNullTo = false;
                $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
                $i$f$forEach = false;
                var12_23 = $this$forEach$iv$iv$iv.iterator();
lbl48:
                // 3 sources

                while (var12_23.hasNext()) {
                    element$iv$iv = element$iv$iv$iv = var12_23.next();
                    $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv = false;
                    event = (ServerSideEvent)element$iv$iv;
                    $i$a$-mapNotNull-PipelineServiceEventFilterProcessor$process$filteredEvents$2 = false;
                    $continuation.L$0 = $this;
                    $continuation.L$1 = data;
                    $continuation.L$2 = filterConfig;
                    $continuation.L$3 = destination$iv$iv;
                    $continuation.L$4 = var12_23;
                    $continuation.label = 2;
                    v1 = $this.processEvent(data.getSourceId(), event, filterConfig, (Continuation<? super ServerSideEvent>)$continuation);
                    if (v1 == var22_5) {
                        return var22_5;
                    }
                    ** GOTO lbl77
                }
                break;
            }
            case 2: {
                $i$f$mapNotNull = false;
                $i$f$mapNotNullTo = false;
                $i$f$forEach = false;
                $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv = false;
                $i$a$-mapNotNull-PipelineServiceEventFilterProcessor$process$filteredEvents$2 = false;
                var12_23 = (Iterator<T>)$continuation.L$4;
                destination$iv$iv = (Collection)$continuation.L$3;
                filterConfig = (FilterParametersConfig)$continuation.L$2;
                data = (PipelineDataRequestVO)$continuation.L$1;
                $this = (PipelineServiceEventFilterProcessor)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl77:
                // 2 sources

                if ((ServerSideEvent)v1 == null) ** GOTO lbl48
                $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv = false;
                destination$iv$iv.add(it$iv$iv);
                ** GOTO lbl48
            }
        }
        filteredEvents = (List)destination$iv$iv;
        return PipelineDataRequestVO.copy$default((PipelineDataRequestVO)data, null, null, null, null, null, (List)filteredEvents, null, (long)0L, null, null, null, null, (int)4063, null);
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final Object processEvent(String var1_1, ServerSideEvent var2_2, FilterParametersConfig var3_3, Continuation<? super ServerSideEvent> $completion) {
        if (!($completion instanceof processEvent.1)) ** GOTO lbl-1000
        var15_5 = $completion;
        if ((var15_5.label & -2147483648) != 0) {
            var15_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                Object L$6;
                Object L$7;
                /* synthetic */ Object result;
                final /* synthetic */ PipelineServiceEventFilterProcessor this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return PipelineServiceEventFilterProcessor.access$processEvent(this.this$0, null, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var16_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                eventName = PipelineUtilsKt.getEventName((String)event.getEventName());
                websiteDomain = PipelineUtilsKt.getWebsiteDomain((String)event.getEventSourceUrl());
                this.counters.incEventReceived(dataSourceId, eventName);
                this.counters.incPixelDomainEventReceived(dataSourceId, websiteDomain);
                var12_10 = filterConfig;
                var11_11 = websiteDomain;
                var10_12 = event.getEventName();
                var9_13 = this;
                $continuation.L$0 = this;
                $continuation.L$1 = dataSourceId;
                $continuation.L$2 = event;
                $continuation.L$3 = eventName;
                $continuation.L$4 = var9_13;
                $continuation.L$5 = var10_12;
                $continuation.L$6 = var11_11;
                $continuation.L$7 = var12_10;
                $continuation.label = 1;
                v0 = this.getEventNameValidationRegex((Continuation<? super String>)$continuation);
                if (v0 == var16_7) {
                    return var16_7;
                }
                ** GOTO lbl44
            }
            case 1: {
                var12_10 = (FilterParametersConfig)$continuation.L$7;
                var11_11 = (String)$continuation.L$6;
                var10_12 = (String)$continuation.L$5;
                var9_13 = (PipelineServiceEventFilterProcessor)$continuation.L$4;
                eventName = (String)$continuation.L$3;
                event = (ServerSideEvent)$continuation.L$2;
                dataSourceId = (String)$continuation.L$1;
                this = (PipelineServiceEventFilterProcessor)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl44:
                // 2 sources

                if (var9_13.isEventAuthorized(var10_12, var11_11, var12_10, (String)(var13_14 = v0))) break;
                this.counters.incPixelEventPolicyDropped(dataSourceId, eventName);
                v1 /* !! */  = this.queueService;
                v2 /* !! */  = event.getEventMetaInfoData();
                if (v2 /* !! */  == null || (v2 /* !! */  = v2 /* !! */ .getQueueMessageId()) == null) ** GOTO lbl57
                it /* !! */  = v2 /* !! */ ;
                var9_13 = v1 /* !! */ ;
                $i$a$-let-PipelineServiceEventFilterProcessor$processEvent$2 = false;
                v3 = CollectionsKt.listOf((Object)it /* !! */ );
                v1 /* !! */  = var9_13;
                v2 /* !! */  = v3;
                if (v3 != null) ** GOTO lbl58
lbl57:
                // 2 sources

                v2 /* !! */  = CollectionsKt.emptyList();
lbl58:
                // 2 sources

                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.L$5 = null;
                $continuation.L$6 = null;
                $continuation.L$7 = null;
                $continuation.label = 2;
                v4 = v1 /* !! */ .batchAcknowledge((List)v2 /* !! */ , (Continuation)$continuation);
                if (v4 == var16_7) {
                    return var16_7;
                }
                ** GOTO lbl74
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl74:
                // 2 sources

                return null;
            }
        }
        return event;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final boolean isEventAuthorized(String eventName, String websiteDomain, FilterParametersConfig filterParametersConfig, String eventNameValidationString) {
        boolean isEventNameBlocked;
        if (!filterParametersConfig.isEnable()) {
            logger.debug((Function0)new Function0<Object>(filterParametersConfig){
                final /* synthetic */ FilterParametersConfig $filterParametersConfig;
                {
                    this.$filterParametersConfig = $filterParametersConfig;
                    super(0);
                }

                public final Object invoke() {
                    return "Dropping event - event bridge disabled (" + this.$filterParametersConfig.getIdStringForLogging() + ")";
                }
            });
            return false;
        }
        if (((CharSequence)eventNameValidationString).length() > 0) {
            Regex eventNameValidationRegex = new Regex(eventNameValidationString);
            String string = eventName;
            Intrinsics.checkNotNull((Object)string);
            if (!eventNameValidationRegex.matches((CharSequence)string)) {
                logger.debug((Function0)new Function0<Object>(eventName, eventNameValidationRegex){
                    final /* synthetic */ String $eventName;
                    final /* synthetic */ Regex $eventNameValidationRegex;
                    {
                        this.$eventName = $eventName;
                        this.$eventNameValidationRegex = $eventNameValidationRegex;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Dropping event - event name " + this.$eventName + " failing regex : " + this.$eventNameValidationRegex;
                    }
                });
                return false;
            }
        }
        if (isEventNameBlocked = CollectionsKt.contains((Iterable)filterParametersConfig.getBlockedEventTypes(), (Object)eventName)) {
            logger.debug((Function0)new Function0<Object>(eventName, filterParametersConfig){
                final /* synthetic */ String $eventName;
                final /* synthetic */ FilterParametersConfig $filterParametersConfig;
                {
                    this.$eventName = $eventName;
                    this.$filterParametersConfig = $filterParametersConfig;
                    super(0);
                }

                public final Object invoke() {
                    return "Dropping event - event name " + this.$eventName + " blocked (" + this.$filterParametersConfig.getIdStringForLogging() + ")";
                }
            });
            return false;
        }
        boolean isWebsiteBlocked = filterParametersConfig.getBlockedDomains().contains(websiteDomain);
        if (isWebsiteBlocked) {
            logger.debug((Function0)new Function0<Object>(websiteDomain, filterParametersConfig){
                final /* synthetic */ String $websiteDomain;
                final /* synthetic */ FilterParametersConfig $filterParametersConfig;
                {
                    this.$websiteDomain = $websiteDomain;
                    this.$filterParametersConfig = $filterParametersConfig;
                    super(0);
                }

                public final Object invoke() {
                    return "Dropping event - Website " + this.$websiteDomain + " blocked (" + this.$filterParametersConfig.getIdStringForLogging() + ")";
                }
            });
            return false;
        }
        return true;
    }

    static /* synthetic */ boolean isEventAuthorized$default(PipelineServiceEventFilterProcessor pipelineServiceEventFilterProcessor, String string, String string2, FilterParametersConfig filterParametersConfig, String string3, int n, Object object) {
        if (object != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: isEventAuthorized");
        }
        if ((n & 8) != 0) {
            string3 = "";
        }
        return pipelineServiceEventFilterProcessor.isEventAuthorized(string, string2, filterParametersConfig, string3);
    }

    @Nullable
    protected Object getEventNameValidationRegex(@NotNull Continuation<? super String> $completion) {
        return PipelineServiceEventFilterProcessor.getEventNameValidationRegex$suspendImpl(this, $completion);
    }

    static /* synthetic */ Object getEventNameValidationRegex$suspendImpl(PipelineServiceEventFilterProcessor $this, Continuation<? super String> $completion) {
        return "";
    }

    @Nullable
    protected Object buildFilterParameters(@NotNull PipelineDataRequestVO data, @NotNull Set<String> defaultBlockedEvents, @NotNull Continuation<? super FilterParametersConfig> $completion) {
        return PipelineServiceEventFilterProcessor.buildFilterParameters$suspendImpl(this, data, defaultBlockedEvents, $completion);
    }

    static /* synthetic */ Object buildFilterParameters$suspendImpl(PipelineServiceEventFilterProcessor $this, PipelineDataRequestVO data, Set<String> defaultBlockedEvents, Continuation<? super FilterParametersConfig> $completion) {
        List list;
        List blockedWebsites;
        Object v1;
        Object object;
        String pipelineId;
        block3: {
            PipelineConfig pipelineConfig;
            PipelineConfig pipelineConfig2 = pipelineConfig = data.getConfig();
            Intrinsics.checkNotNull((Object)pipelineConfig2);
            pipelineId = pipelineConfig2.getId();
            object = pipelineConfig.getProcessorConfig();
            Iterator iterator = object.iterator();
            while (iterator.hasNext()) {
                Object t = iterator.next();
                ProcessorConfig it = (ProcessorConfig)t;
                boolean bl = false;
                if (!Intrinsics.areEqual((Object)it.getName(), (Object)$this.getName())) continue;
                v1 = t;
                break block3;
            }
            v1 = null;
        }
        ProcessorConfig processorConfig = v1;
        List eventFilterConfig = processorConfig != null && (object = processorConfig.getCustomConfigs()) != null ? (EventFilterProcessorConfig)ConversionKt.readConfig((Map)object, (String)EventFilterProcessorConfig.Companion.getKey(), (KClass)Reflection.getOrCreateKotlinClass(EventFilterProcessorConfig.class)) : null;
        List list2 = eventFilterConfig;
        if (list2 == null || (list2 = list2.getBlockedDomains()) == null) {
            list2 = blockedWebsites = CollectionsKt.emptyList();
        }
        if ((list = eventFilterConfig) == null || (list = list.getBlockedEventTypes()) == null) {
            list = CollectionsKt.emptyList();
        }
        List blockedEventsInConfig = list;
        List blockedEventTypes = CollectionsKt.plus((Collection)blockedEventsInConfig, (Iterable)defaultBlockedEvents);
        return new FilterParametersConfig(blockedEventTypes, blockedWebsites, true, "pipelineId: " + pipelineId);
    }

    @NotNull
    public String getName() {
        return PipelineProcessor.DefaultImpls.getName((PipelineProcessor)this);
    }

    @Nullable
    public Object processWithConfig(@NotNull PipelineDataRequestVO data, @NotNull String config, @NotNull Continuation<? super PipelineDataRequestVO> $completion) {
        return PipelineProcessor.DefaultImpls.processWithConfig((PipelineProcessor)this, (PipelineDataRequestVO)data, (String)config, $completion);
    }

    @Nullable
    public Object stop(@NotNull Continuation<? super Unit> $completion) {
        return PipelineProcessor.DefaultImpls.stop((PipelineProcessor)this, $completion);
    }

    public static final /* synthetic */ Object access$processEvent(PipelineServiceEventFilterProcessor $this, String dataSourceId, ServerSideEvent event, FilterParametersConfig filterConfig, Continuation $completion) {
        return $this.processEvent(dataSourceId, event, filterConfig, (Continuation<? super ServerSideEvent>)$completion);
    }

    static {
        Object[] objectArray = new String[]{"Microdata", "SubscribedButtonClick", "InputData"};
        BLOCKED_EVENTS = SetsKt.setOf((Object[])objectArray);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b"}, d2={"Lcom/meta/business/cloudbridge/dataplane/processors/PipelineServiceEventFilterProcessor$Companion;", "", "()V", "BLOCKED_EVENTS", "", "", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.pipeline.processors.event-filter-processor.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

