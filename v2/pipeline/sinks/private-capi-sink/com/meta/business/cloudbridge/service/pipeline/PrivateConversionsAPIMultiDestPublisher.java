/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.extension.service.meters.MetersTimer
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics$DefaultImpls
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTracker
 *  com.facebook.business.cloudbridge.metrics.UsageTracker
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ProcessableEvent
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent$AppData
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent$UserData
 *  com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors.TextHasher
 *  com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors.UserDataFieldProcessor
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DestinationConfig
 *  com.facebook.business.pipeline.api.vos.PipelineDataRequestVO
 *  com.meta.business.cloudbridge.service.pipeline.PrivateDestPublisher
 *  com.meta.business.cloudbridge.service.pipeline.PrivatePipelineServicePublisherFactory
 *  com.meta.business.cloudbridge.service.pipeline.SinkDataMapper
 *  io.micrometer.core.instrument.Timer$Sample
 *  javax.inject.Inject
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
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.meta.business.cloudbridge.service.pipeline;

import com.facebook.business.capig.extension.service.meters.MetersTimer;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTracker;
import com.facebook.business.cloudbridge.metrics.UsageTracker;
import com.facebook.business.cloudbridge.service.eventbridge.data.ProcessableEvent;
import com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent;
import com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors.TextHasher;
import com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors.UserDataFieldProcessor;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DestinationConfig;
import com.facebook.business.pipeline.api.vos.PipelineDataRequestVO;
import com.meta.business.cloudbridge.service.pipeline.PrivateConversionsAPIMultiDestPublisher;
import com.meta.business.cloudbridge.service.pipeline.PrivateConversionsAPIMultiDestPublisherKt;
import com.meta.business.cloudbridge.service.pipeline.PrivateDestPublisher;
import com.meta.business.cloudbridge.service.pipeline.PrivatePipelineServiceCAPIPublisherFactory;
import com.meta.business.cloudbridge.service.pipeline.PrivatePipelineServicePublisherFactory;
import com.meta.business.cloudbridge.service.pipeline.SinkDataMapper;
import io.micrometer.core.instrument.Timer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u0000 #2\u00020\u0001:\u0001#B9\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u00a2\u0006\u0002\u0010\u000eJ\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0096@\u00a2\u0006\u0002\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002J\u0010\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u001c\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010\u0017\u001a\u00020\u0018H\u0096@\u00a2\u0006\u0002\u0010\u0019J\u0016\u0010!\u001a\u00020\"2\u0006\u0010\u0017\u001a\u00020\u0018H\u0096@\u00a2\u0006\u0002\u0010\u0019R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\u00020\u0012X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006$"}, d2={"Lcom/meta/business/cloudbridge/service/pipeline/PrivateConversionsAPIMultiDestPublisher;", "Lcom/meta/business/cloudbridge/service/pipeline/PrivateDestPublisher;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "factory", "Lcom/meta/business/cloudbridge/service/pipeline/PrivatePipelineServiceCAPIPublisherFactory;", "cbMetrics", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;", "userDataFieldProcessor", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/textprocessors/UserDataFieldProcessor;", "textHasher", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/textprocessors/TextHasher;", "sinkDataMapper", "Lcom/meta/business/cloudbridge/service/pipeline/SinkDataMapper;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/meta/business/cloudbridge/service/pipeline/PrivatePipelineServiceCAPIPublisherFactory;Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;Lcom/facebook/business/cloudbridge/service/eventbridge/data/textprocessors/UserDataFieldProcessor;Lcom/facebook/business/cloudbridge/service/eventbridge/data/textprocessors/TextHasher;Lcom/meta/business/cloudbridge/service/pipeline/SinkDataMapper;)V", "destinationProcessorTracker", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker;", "destinationType", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataDestinationType;", "getDestinationType", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataDestinationType;", "consume", "", "data", "Lcom/facebook/business/pipeline/api/vos/PipelineDataRequestVO;", "(Lcom/facebook/business/pipeline/api/vos/PipelineDataRequestVO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hashContactDataForEvent", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent;", "event", "hashContactDataToRequest", "process", "", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ProcessableEvent;", "shouldPublish", "", "Companion", "signals.cloudbridge.v2.pipeline.sinks.private-capi-sink.jar-java17"})
@SourceDebugExtension(value={"SMAP\nPrivateConversionsAPIMultiDestPublisher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PrivateConversionsAPIMultiDestPublisher.kt\ncom/meta/business/cloudbridge/service/pipeline/PrivateConversionsAPIMultiDestPublisher\n+ 2 CloudbridgeMetricsTracker.kt\ncom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker\n+ 3 MetersTimer.kt\ncom/facebook/business/capig/extension/service/meters/MetersTimer\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,78:1\n59#2,2:79\n61#2:84\n62#2,2:86\n66#2:89\n55#3,3:81\n59#3:88\n1#4:85\n1#4:97\n1755#5,3:90\n1557#5:93\n1628#5,3:94\n1246#5,4:100\n462#6:98\n412#6:99\n*S KotlinDebug\n*F\n+ 1 PrivateConversionsAPIMultiDestPublisher.kt\ncom/meta/business/cloudbridge/service/pipeline/PrivateConversionsAPIMultiDestPublisher\n*L\n46#1:79,2\n46#1:84\n46#1:86,2\n46#1:89\n46#1:81,3\n46#1:88\n46#1:85\n57#1:90,3\n65#1:93\n65#1:94,3\n73#1:100,4\n73#1:98\n73#1:99\n*E\n"})
public final class PrivateConversionsAPIMultiDestPublisher
extends PrivateDestPublisher {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final UserDataFieldProcessor userDataFieldProcessor;
    @NotNull
    private final TextHasher textHasher;
    @NotNull
    private final SinkDataMapper sinkDataMapper;
    @NotNull
    private final DataDestinationType destinationType;
    @NotNull
    private final CloudbridgeMetricsTracker destinationProcessorTracker;
    public static final int MAX_BATCH_SIZE = 1000;
    public static final long BATCH_PUBLISH_PERIOD = 1000L;

    @Inject
    public PrivateConversionsAPIMultiDestPublisher(@NotNull CloudBridgeScopes scopes, @NotNull PrivatePipelineServiceCAPIPublisherFactory factory, @NotNull CloudbridgeMetrics cbMetrics, @NotNull UserDataFieldProcessor userDataFieldProcessor, @NotNull TextHasher textHasher, @NotNull SinkDataMapper sinkDataMapper) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)factory, (String)"factory");
        Intrinsics.checkNotNullParameter((Object)cbMetrics, (String)"cbMetrics");
        Intrinsics.checkNotNullParameter((Object)userDataFieldProcessor, (String)"userDataFieldProcessor");
        Intrinsics.checkNotNullParameter((Object)textHasher, (String)"textHasher");
        Intrinsics.checkNotNullParameter((Object)sinkDataMapper, (String)"sinkDataMapper");
        super(scopes, cbMetrics, (PrivatePipelineServicePublisherFactory)factory, true, 1000L, 1000);
        this.userDataFieldProcessor = userDataFieldProcessor;
        this.textHasher = textHasher;
        this.sinkDataMapper = sinkDataMapper;
        this.destinationType = DataDestinationType.PRIVATE_META_CONVERSIONS_API;
        this.destinationProcessorTracker = CloudbridgeMetrics.DefaultImpls.tracker$default((CloudbridgeMetrics)cbMetrics, (String)"private_pipeline_dest_processor", (boolean)false, (int)2, null);
    }

    public /* synthetic */ PrivateConversionsAPIMultiDestPublisher(CloudBridgeScopes cloudBridgeScopes, PrivatePipelineServiceCAPIPublisherFactory privatePipelineServiceCAPIPublisherFactory, CloudbridgeMetrics cloudbridgeMetrics, UserDataFieldProcessor userDataFieldProcessor, TextHasher textHasher, SinkDataMapper sinkDataMapper, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 0x20) != 0) {
            sinkDataMapper = new SinkDataMapper();
        }
        this(cloudBridgeScopes, privatePipelineServiceCAPIPublisherFactory, cloudbridgeMetrics, userDataFieldProcessor, textHasher, sinkDataMapper);
    }

    @NotNull
    public DataDestinationType getDestinationType() {
        return this.destinationType;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object consume(@NotNull PipelineDataRequestVO var1_1, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof consume.1)) ** GOTO lbl-1000
        var5_3 = $completion;
        if ((var5_3.label & -2147483648) != 0) {
            var5_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ PrivateConversionsAPIMultiDestPublisher this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.consume(null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var6_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = data;
                $continuation.label = 1;
                v0 = this.shouldPublish(data, (Continuation<? super Boolean>)$continuation);
                if (v0 == var6_5) {
                    return var6_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                data = (PipelineDataRequestVO)$continuation.L$1;
                this = (PrivateConversionsAPIMultiDestPublisher)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                if (!((Boolean)v0).booleanValue()) break;
                $continuation.L$0 = this;
                $continuation.L$1 = null;
                $continuation.label = 2;
                v1 = this.process(data, (Continuation<? super List<ProcessableEvent>>)$continuation);
                if (v1 == var6_5) {
                    return var6_5;
                }
                ** GOTO lbl36
            }
            case 2: {
                this = (PrivateConversionsAPIMultiDestPublisher)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl36:
                // 2 sources

                processed = (List)v1;
                $continuation.L$0 = null;
                $continuation.label = 3;
                v2 = this.publish(processed, (Continuation)$continuation);
                if (v2 == var6_5) {
                    return var6_5;
                }
                ** GOTO lbl46
            }
            case 3: {
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl46:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Nullable
    public Object process(@NotNull PipelineDataRequestVO data, @NotNull Continuation<? super List<ProcessableEvent>> $completion) {
        List list;
        CloudbridgeMetricsTracker this_$iv = this.destinationProcessorTracker;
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
                    CloudbridgeMetricsTracker it = UsageTracker.constructor-impl((CloudbridgeMetricsTracker)$this$track_u24lambda_u242_u24lambda_u240$iv);
                    boolean bl3 = false;
                    PipelineDataRequestVO hashedData = this.hashContactDataToRequest(data);
                    object = Result.constructor-impl((Object)this.sinkDataMapper.toListProcessableEvent(hashedData, data.getSourceId()));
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
                list = object3;
            }
            finally {
                this_$iv$iv.stop(sample$iv$iv);
            }
        }
        CloudbridgeMetricsTracker it = CloudbridgeMetricsTracker.Companion.getNULL_USAGE-0FyfaWo();
        boolean bl = false;
        PipelineDataRequestVO hashedData = this.hashContactDataToRequest(data);
        list = this.sinkDataMapper.toListProcessableEvent(hashedData, data.getSourceId());
        List events = list;
        PrivateConversionsAPIMultiDestPublisherKt.access$getLogger$p().debug((Function0)new Function0<Object>((List<ProcessableEvent>)events){
            final /* synthetic */ List<ProcessableEvent> $events;
            {
                this.$events = $events;
                super(0);
            }

            public final Object invoke() {
                return "Publishing " + this.$events.size() + " events to PRIVATE_META_CONVERSIONS_API";
            }
        });
        return events;
    }

    @Nullable
    public Object shouldPublish(@NotNull PipelineDataRequestVO data, @NotNull Continuation<? super Boolean> $completion) {
        boolean bl;
        block5: {
            Object object = data.getConfig();
            if (object != null && (object = object.getDestinationConfig()) != null) {
                Iterable $this$any$iv = (Iterable)object;
                boolean $i$f$any = false;
                if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                    bl = false;
                } else {
                    for (Object element$iv : $this$any$iv) {
                        DestinationConfig it = (DestinationConfig)element$iv;
                        boolean bl2 = false;
                        if (!Intrinsics.areEqual((Object)it.getType(), (Object)"PRIVATE_META_CONVERSIONS_API")) continue;
                        bl = true;
                        break block5;
                    }
                    bl = false;
                }
            } else {
                bl = false;
            }
        }
        return Boxing.boxBoolean((boolean)bl);
    }

    /*
     * WARNING - void declaration
     */
    private final PipelineDataRequestVO hashContactDataToRequest(PipelineDataRequestVO data) {
        void $this$mapTo$iv$iv;
        Iterable $this$map$iv = data.getEventList();
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void it;
            ServerSideEvent serverSideEvent = (ServerSideEvent)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add(this.hashContactDataForEvent((ServerSideEvent)it));
        }
        List hashedEvents = (List)destination$iv$iv;
        return PipelineDataRequestVO.copy$default((PipelineDataRequestVO)data, null, null, null, null, null, (List)hashedEvents, null, (long)0L, null, null, null, null, (int)4063, null);
    }

    /*
     * WARNING - void declaration
     */
    private final ServerSideEvent hashContactDataForEvent(ServerSideEvent event) {
        ServerSideEvent.AppData appData;
        ServerSideEvent.AppData appData2;
        ServerSideEvent.UserData hashedUserData;
        ServerSideEvent.UserData userData = event.getUserData();
        if (userData != null) {
            ServerSideEvent.UserData it = userData;
            boolean bl = false;
            v1 = this.userDataFieldProcessor.applyHashing(it);
        } else {
            v1 = hashedUserData = null;
        }
        if ((appData2 = event.getAppData()) != null) {
            Map map;
            Boolean bl = null;
            Boolean bl2 = null;
            Boolean bl3 = null;
            Boolean bl4 = null;
            Boolean bl5 = null;
            String string = null;
            String string2 = null;
            String string3 = null;
            List list = null;
            List list2 = null;
            String string4 = null;
            Object object = event.getAppData();
            if (object != null && (object = object.getAamKeys()) != null) {
                Map map2;
                void $this$mapValuesTo$iv$iv;
                void $this$mapValues$iv;
                Object object2 = object;
                String string5 = string4;
                List list3 = list2;
                List list4 = list;
                String string6 = string3;
                String string7 = string2;
                String string8 = string;
                Boolean bl6 = bl5;
                Boolean bl7 = bl4;
                Boolean bl8 = bl3;
                Boolean bl9 = bl2;
                Boolean bl10 = bl;
                ServerSideEvent.AppData appData3 = appData2;
                boolean $i$f$mapValues = false;
                void var8_19 = $this$mapValues$iv;
                Map destination$iv$iv = new LinkedHashMap(MapsKt.mapCapacity((int)$this$mapValues$iv.size()));
                boolean $i$f$mapValuesTo = false;
                Iterable $this$associateByTo$iv$iv$iv = $this$mapValuesTo$iv$iv.entrySet();
                boolean $i$f$associateByTo = false;
                for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
                    void it$iv$iv;
                    Map.Entry entry = (Map.Entry)element$iv$iv$iv;
                    Map map3 = destination$iv$iv;
                    boolean bl11 = false;
                    Map.Entry entry2 = (Map.Entry)element$iv$iv$iv;
                    Object k = it$iv$iv.getKey();
                    map2 = map3;
                    boolean bl12 = false;
                    String v = (String)entry2.getValue();
                    String string9 = this.textHasher.hashIfNotHashed(v);
                    map2.put(k, string9);
                }
                map2 = destination$iv$iv;
                appData2 = appData3;
                bl = bl10;
                bl2 = bl9;
                bl3 = bl8;
                bl4 = bl7;
                bl5 = bl6;
                string = string8;
                string2 = string7;
                string3 = string6;
                list = list4;
                list2 = list3;
                string4 = string5;
                map = map2;
            } else {
                map = null;
            }
            appData = ServerSideEvent.AppData.copy$default((ServerSideEvent.AppData)appData2, bl, bl2, bl3, bl4, bl5, string, string2, string3, list, list2, string4, map, null, null, (int)14335, null);
        } else {
            appData = null;
        }
        ServerSideEvent.AppData hashedAppData = appData;
        return ServerSideEvent.copy$default((ServerSideEvent)event, null, (ServerSideEvent.UserData)hashedUserData, null, null, null, null, null, null, null, null, null, (ServerSideEvent.AppData)hashedAppData, null, null, null, null, null, null, null, null, null, null, (boolean)false, null, (int)0xFFF7FD, null);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2={"Lcom/meta/business/cloudbridge/service/pipeline/PrivateConversionsAPIMultiDestPublisher$Companion;", "", "()V", "BATCH_PUBLISH_PERIOD", "", "MAX_BATCH_SIZE", "", "signals.cloudbridge.v2.pipeline.sinks.private-capi-sink.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

