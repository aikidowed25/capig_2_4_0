/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent
 *  com.facebook.business.cloudbridge.storage.config.ConfigAccessor
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.OneTrustConfig
 *  com.facebook.business.pipeline.api.PipelineProcessor
 *  com.facebook.business.pipeline.api.PipelineProcessor$DefaultImpls
 *  com.facebook.business.pipeline.api.vos.PipelineDataRequestVO
 *  io.vertx.core.Vertx
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.Pair
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.dataplane.processors;

import com.facebook.business.cloudbridge.dataplane.processors.OneTrustPipelineProcessor;
import com.facebook.business.cloudbridge.plugin.onetrust.ConsentOptState;
import com.facebook.business.cloudbridge.plugin.onetrust.OneTrustClient;
import com.facebook.business.cloudbridge.plugin.onetrust.OneTrustCookieParser;
import com.facebook.business.cloudbridge.plugin.onetrust.OneTrustPurpose;
import com.facebook.business.cloudbridge.plugin.onetrust.OneTrustPurposeResult;
import com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent;
import com.facebook.business.cloudbridge.storage.config.ConfigAccessor;
import com.facebook.business.cloudbridge.storage.config.dataobjects.OneTrustConfig;
import com.facebook.business.pipeline.api.PipelineProcessor;
import com.facebook.business.pipeline.api.vos.PipelineDataRequestVO;
import io.vertx.core.Vertx;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 )2\u00020\u0001:\u0001)B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ.\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u00142\u0006\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J*\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u00142\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u001a\u0010\u001e\u001a\u00020\u00162\b\u0010\u001f\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J6\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u00142\b\u0010!\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u001f\u001a\u0004\u0018\u00010\u0015H\u0082@\u00a2\u0006\u0002\u0010\"J\u0016\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020$H\u0096@\u00a2\u0006\u0002\u0010&J\u0018\u0010'\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0017\u001a\u00020\u0012H\u0082@\u00a2\u0006\u0002\u0010(R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010\u00a8\u0006*"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/processors/OneTrustPipelineProcessor;", "Lcom/facebook/business/pipeline/api/PipelineProcessor;", "vertx", "Lio/vertx/core/Vertx;", "configAccessor", "Lcom/facebook/business/cloudbridge/storage/config/ConfigAccessor;", "oneTrustClient", "Lcom/facebook/business/cloudbridge/plugin/onetrust/OneTrustClient;", "(Lio/vertx/core/Vertx;Lcom/facebook/business/cloudbridge/storage/config/ConfigAccessor;Lcom/facebook/business/cloudbridge/plugin/onetrust/OneTrustClient;)V", "getConfigAccessor", "()Lcom/facebook/business/cloudbridge/storage/config/ConfigAccessor;", "cookieParser", "Lcom/facebook/business/cloudbridge/plugin/onetrust/OneTrustCookieParser;", "logger", "Lmu/KLogger;", "getVertx", "()Lio/vertx/core/Vertx;", "applyConsentRules", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent;", "consentStates", "", "", "Lcom/facebook/business/cloudbridge/plugin/onetrust/ConsentOptState;", "event", "config", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/OneTrustConfig;", "evaluateConsentStates", "purposes", "", "Lcom/facebook/business/cloudbridge/plugin/onetrust/OneTrustPurpose;", "fallbackWithCookieConsent", "cookie", "getConsentStates", "identifier", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/OneTrustConfig;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "process", "Lcom/facebook/business/pipeline/api/vos/PipelineDataRequestVO;", "data", "(Lcom/facebook/business/pipeline/api/vos/PipelineDataRequestVO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processEvent", "(Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.pipeline.processors.one-trust-processor.jar-java17"})
@SourceDebugExtension(value={"SMAP\nOneTrustPipelineProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OneTrustPipelineProcessor.kt\ncom/facebook/business/cloudbridge/dataplane/processors/OneTrustPipelineProcessor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,112:1\n1611#2,9:113\n1863#2:122\n1864#2:124\n1620#2:125\n1246#2,2:128\n1249#2:131\n1#3:123\n1#3:130\n462#4:126\n412#4:127\n*S KotlinDebug\n*F\n+ 1 OneTrustPipelineProcessor.kt\ncom/facebook/business/cloudbridge/dataplane/processors/OneTrustPipelineProcessor\n*L\n35#1:113,9\n35#1:122\n35#1:124\n35#1:125\n92#1:128,2\n92#1:131\n35#1:123\n92#1:126\n92#1:127\n*E\n"})
public final class OneTrustPipelineProcessor
implements PipelineProcessor {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final Vertx vertx;
    @NotNull
    private final ConfigAccessor configAccessor;
    @NotNull
    private final OneTrustClient oneTrustClient;
    @NotNull
    private final KLogger logger;
    @NotNull
    private final OneTrustCookieParser cookieParser;
    @NotNull
    public static final String DEFAULT_APP_NAME = "CAPIG";
    @NotNull
    public static final String ACTIVE_CONSENT = "ACTIVE";

    @Inject
    public OneTrustPipelineProcessor(@NotNull Vertx vertx, @NotNull ConfigAccessor configAccessor, @NotNull OneTrustClient oneTrustClient) {
        Intrinsics.checkNotNullParameter((Object)vertx, (String)"vertx");
        Intrinsics.checkNotNullParameter((Object)configAccessor, (String)"configAccessor");
        Intrinsics.checkNotNullParameter((Object)oneTrustClient, (String)"oneTrustClient");
        this.vertx = vertx;
        this.configAccessor = configAccessor;
        this.oneTrustClient = oneTrustClient;
        this.logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);
        this.cookieParser = new OneTrustCookieParser();
    }

    @NotNull
    public final Vertx getVertx() {
        return this.vertx;
    }

    @NotNull
    public final ConfigAccessor getConfigAccessor() {
        return this.configAccessor;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object process(@NotNull PipelineDataRequestVO var1_1, @NotNull Continuation<? super PipelineDataRequestVO> $completion) {
        if (!($completion instanceof process.1)) ** GOTO lbl-1000
        var20_3 = $completion;
        if ((var20_3.label & -2147483648) != 0) {
            var20_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                /* synthetic */ Object result;
                final /* synthetic */ OneTrustPipelineProcessor this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.process(null, (Continuation<? super PipelineDataRequestVO>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var21_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $this$mapNotNull$iv = data.getEventList();
                $i$f$mapNotNull = false;
                var6_8 = $this$mapNotNull$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$mapNotNullTo = false;
                $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
                $i$f$forEach = false;
                var11_13 = $this$forEach$iv$iv$iv.iterator();
lbl20:
                // 3 sources

                while (var11_13.hasNext()) {
                    element$iv$iv = element$iv$iv$iv = var11_13.next();
                    $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv = false;
                    it = (ServerSideEvent)element$iv$iv;
                    $i$a$-mapNotNull-OneTrustPipelineProcessor$process$processedEvents$1 = false;
                    $continuation.L$0 = this;
                    $continuation.L$1 = data;
                    $continuation.L$2 = destination$iv$iv;
                    $continuation.L$3 = var11_13;
                    $continuation.label = 1;
                    v0 = this.processEvent(it, (Continuation<? super ServerSideEvent>)$continuation);
                    if (v0 == var21_5) {
                        return var21_5;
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
                $i$a$-mapNotNull-OneTrustPipelineProcessor$process$processedEvents$1 = false;
                var11_13 = (Iterator<T>)$continuation.L$3;
                destination$iv$iv = (Collection)$continuation.L$2;
                data = (PipelineDataRequestVO)$continuation.L$1;
                this = (OneTrustPipelineProcessor)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl47:
                // 2 sources

                if ((ServerSideEvent)v0 == null) ** GOTO lbl20
                $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv = false;
                destination$iv$iv.add(it$iv$iv);
                ** GOTO lbl20
            }
        }
        processedEvents = (List)destination$iv$iv;
        return PipelineDataRequestVO.copy$default((PipelineDataRequestVO)data, null, null, null, null, null, (List)processedEvents, null, (long)0L, null, null, null, null, (int)4063, null);
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object processEvent(ServerSideEvent var1_1, Continuation<? super ServerSideEvent> $completion) {
        if (!($completion instanceof processEvent.1)) ** GOTO lbl-1000
        var7_3 = $completion;
        if ((var7_3.label & -2147483648) != 0) {
            var7_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ OneTrustPipelineProcessor this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return OneTrustPipelineProcessor.access$processEvent(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var8_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = event;
                $continuation.label = 1;
                v0 = this.configAccessor.readConfigFast(Reflection.getOrCreateKotlinClass(OneTrustConfig.class), (Continuation)$continuation);
                if (v0 == var8_5) {
                    return var8_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                event = (ServerSideEvent)$continuation.L$1;
                this = (OneTrustPipelineProcessor)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                if (!(config = (OneTrustConfig)v0).getEnabled()) {
                    return event;
                }
                v1 = event.getEventMetaInfoData();
                if (v1 == null) {
                    return event;
                }
                metaInfo = v1;
                $continuation.L$0 = this;
                $continuation.L$1 = event;
                $continuation.L$2 = config;
                $continuation.label = 2;
                v2 = this.getConsentStates(metaInfo.getOneTrustId(), config, metaInfo.getOneTrustCookie(), (Continuation<? super Map<String, ? extends ConsentOptState>>)$continuation);
                if (v2 == var8_5) {
                    return var8_5;
                }
                ** GOTO lbl44
            }
            case 2: {
                config = (OneTrustConfig)$continuation.L$2;
                event = (ServerSideEvent)$continuation.L$1;
                this = (OneTrustPipelineProcessor)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl44:
                // 2 sources

                consentStates = (Map)v2;
                return this.applyConsentRules(consentStates, event, config);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final ServerSideEvent applyConsentRules(Map<String, ? extends ConsentOptState> consentStates, ServerSideEvent event, OneTrustConfig config) {
        ConsentOptState consentState = consentStates.getOrDefault(DEFAULT_APP_NAME, ConsentOptState.NO_MATCH);
        this.logger.debug((Function0)new Function0<Object>(consentState){
            final /* synthetic */ ConsentOptState $consentState;
            {
                this.$consentState = $consentState;
                super(0);
            }

            public final Object invoke() {
                return "Processing CAPIG event with consent state: " + this.$consentState;
            }
        });
        return switch (WhenMappings.$EnumSwitchMapping$0[consentState.ordinal()]) {
            case 1 -> event;
            case 2 -> null;
            case 3 -> {
                if (config.getDropIfNoMatch()) {
                    yield null;
                }
                yield event;
            }
            default -> throw new NoWhenBranchMatchedException();
        };
    }

    /*
     * Unable to fully structure code
     */
    private final Object getConsentStates(String var1_1, OneTrustConfig var2_2, String var3_3, Continuation<? super Map<String, ? extends ConsentOptState>> $completion) {
        if (!($completion instanceof getConsentStates.1)) ** GOTO lbl-1000
        var7_5 = $completion;
        if ((var7_5.label & -2147483648) != 0) {
            var7_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                /* synthetic */ Object result;
                final /* synthetic */ OneTrustPipelineProcessor this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return OneTrustPipelineProcessor.access$getConsentStates(this.this$0, null, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var8_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = identifier;
                $continuation.L$2 = config;
                $continuation.L$3 = cookie;
                $continuation.label = 1;
                v0 = this.oneTrustClient.getDataSubjectPurposes(identifier, (Continuation<? super OneTrustPurposeResult>)$continuation);
                if (v0 == var8_7) {
                    return var8_7;
                }
                ** GOTO lbl28
            }
            case 1: {
                cookie = (String)$continuation.L$3;
                config = (OneTrustConfig)$continuation.L$2;
                identifier = (String)$continuation.L$1;
                this = (OneTrustPipelineProcessor)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl28:
                // 2 sources

                if (!(result = (OneTrustPurposeResult)v0).isUserInfoFound()) {
                    this.logger.debug((Function0)new Function0<Object>(identifier){
                        final /* synthetic */ String $identifier;
                        {
                            this.$identifier = $identifier;
                            super(0);
                        }

                        public final Object invoke() {
                            return "No user info found for identifier: " + this.$identifier + ". Falling back to cookie consent.";
                        }
                    });
                    v1 = MapsKt.mapOf((Pair)TuplesKt.to((Object)"CAPIG", (Object)this.fallbackWithCookieConsent(cookie, config)));
                } else {
                    v1 = this.evaluateConsentStates(result.getPurposes(), config);
                }
                return v1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Map<String, ConsentOptState> evaluateConsentStates(List<OneTrustPurpose> purposes, OneTrustConfig config) {
        $this$mapValues$iv = config.getAppPurposeConfig();
        $i$f$mapValues = false;
        var5_5 = $this$mapValues$iv;
        destination$iv$iv = new LinkedHashMap<K, V>(MapsKt.mapCapacity((int)$this$mapValues$iv.size()));
        $i$f$mapValuesTo = false;
        $this$associateByTo$iv$iv$iv = $this$mapValuesTo$iv$iv.entrySet();
        $i$f$associateByTo = false;
        for (T element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
            block4: {
                var12_12 = (Map.Entry)element$iv$iv$iv;
                var13_13 = destination$iv$iv;
                $i$a$-associateByTo-MapsKt__MapsKt$mapValuesTo$1$iv$iv = false;
                var15_15 = (Map.Entry)element$iv$iv$iv;
                var26_27 = it$iv$iv.getKey();
                var25_26 = var13_13;
                $i$a$-mapValues-OneTrustPipelineProcessor$evaluateConsentStates$1 = false;
                purposeId = (String)var15_15.getValue();
                var18_18 = purposes;
                for (T var20_20 : var18_18) {
                    it = (OneTrustPurpose)var20_20;
                    $i$a$-find-OneTrustPipelineProcessor$evaluateConsentStates$1$1 = false;
                    if (!(Intrinsics.areEqual((Object)it.getId(), (Object)purposeId) != false && StringsKt.equals((String)it.getStatus(), (String)"ACTIVE", (boolean)true) != false)) continue;
                    v0 = var20_20;
                    break block4;
                }
                v0 = null;
            }
            var23_24 = v0;
            if (var23_24 == null) ** GOTO lbl-1000
            it = var23_24;
            $i$a$-let-OneTrustPipelineProcessor$evaluateConsentStates$1$2 = false;
            var24_25 = ConsentOptState.OPT_IN;
            if (var24_25 != null) {
                v1 = var24_25;
            } else lbl-1000:
            // 2 sources

            {
                v1 = ConsentOptState.OPT_OUT;
            }
            var27_28 = v1;
            var25_26.put(var26_27, var27_28);
        }
        return destination$iv$iv;
    }

    private final ConsentOptState fallbackWithCookieConsent(String cookie, OneTrustConfig config) {
        ConsentOptState consentOptState;
        Map<String, Boolean> categoryConsents = this.cookieParser.parseGroupsCookie(cookie);
        this.logger.debug((Function0)new Function0<Object>(config, categoryConsents){
            final /* synthetic */ OneTrustConfig $config;
            final /* synthetic */ Map<String, Boolean> $categoryConsents;
            {
                this.$config = $config;
                this.$categoryConsents = $categoryConsents;
                super(0);
            }

            public final Object invoke() {
                return "Fallback with cookie consents, category id to check:[" + this.$config.getCookieConsentCategoryId() + "], with consents : " + this.$categoryConsents;
            }
        });
        Boolean bl = categoryConsents.get(config.getCookieConsentCategoryId());
        if (Intrinsics.areEqual((Object)bl, (Object)true)) {
            consentOptState = ConsentOptState.OPT_IN;
        } else if (Intrinsics.areEqual((Object)bl, (Object)false)) {
            consentOptState = ConsentOptState.OPT_OUT;
        } else if (bl == null) {
            consentOptState = ConsentOptState.NO_MATCH;
        } else {
            throw new NoWhenBranchMatchedException();
        }
        return consentOptState;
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

    public static final /* synthetic */ Object access$processEvent(OneTrustPipelineProcessor $this, ServerSideEvent event, Continuation $completion) {
        return $this.processEvent(event, (Continuation<? super ServerSideEvent>)$completion);
    }

    public static final /* synthetic */ Object access$getConsentStates(OneTrustPipelineProcessor $this, String identifier, OneTrustConfig config, String cookie, Continuation $completion) {
        return $this.getConsentStates(identifier, config, cookie, (Continuation<? super Map<String, ? extends ConsentOptState>>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/processors/OneTrustPipelineProcessor$Companion;", "", "()V", "ACTIVE_CONSENT", "", "DEFAULT_APP_NAME", "signals.cloudbridge.v2.pipeline.processors.one-trust-processor.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[ConsentOptState.values().length];
            try {
                nArray[ConsentOptState.OPT_IN.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[ConsentOptState.OPT_OUT.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[ConsentOptState.NO_MATCH.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

