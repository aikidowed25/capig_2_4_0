/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.CustomConversionsInfo
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.EventMetaInfoData
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics$DefaultImpls
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTracker
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ProcessableEvent
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent$CustomData
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceType
 *  com.facebook.business.pipeline.api.PipelineSinkProcessor
 *  com.facebook.business.pipeline.api.PipelineSinkProcessor$DefaultImpls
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
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.dataplane.processors;

import com.facebook.business.cloudbridge.dataplane.databag.accessors.CustomConversionsInfo;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.EventMetaInfoData;
import com.facebook.business.cloudbridge.dataplane.processors.AhintegrityProcessorUtil;
import com.facebook.business.cloudbridge.dataplane.processors.CCRuleEvaluateProcessor;
import com.facebook.business.cloudbridge.dataplane.processors.entities.CCWCARuleConfig;
import com.facebook.business.cloudbridge.dataplane.processors.entities.RuleCondition;
import com.facebook.business.cloudbridge.dataplane.processors.entities.RuleDefinition;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTracker;
import com.facebook.business.cloudbridge.service.eventbridge.data.ProcessableEvent;
import com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceType;
import com.facebook.business.pipeline.api.PipelineSinkProcessor;
import java.net.URI;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u001c\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\u000bH\u0096@\u00a2\u0006\u0002\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/processors/CCRuleEvaluateProcessor;", "Lcom/facebook/business/pipeline/api/PipelineSinkProcessor;", "ahIntegrityHelper", "Lcom/facebook/business/cloudbridge/dataplane/processors/AhintegrityProcessorUtil;", "metrics", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;", "(Lcom/facebook/business/cloudbridge/dataplane/processors/AhintegrityProcessorUtil;Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;)V", "ccTracker", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker;", "process", "", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ProcessableEvent;", "event", "(Lcom/facebook/business/cloudbridge/service/eventbridge/data/ProcessableEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.pipeline.processors.ah-integrity-processor.jar-java17"})
@SourceDebugExtension(value={"SMAP\nCCRuleEvaluateProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CCRuleEvaluateProcessor.kt\ncom/facebook/business/cloudbridge/dataplane/processors/CCRuleEvaluateProcessor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,218:1\n1863#2:219\n1734#2,3:220\n1864#2:223\n1863#2:224\n1734#2,3:225\n1864#2:228\n1#3:229\n*S KotlinDebug\n*F\n+ 1 CCRuleEvaluateProcessor.kt\ncom/facebook/business/cloudbridge/dataplane/processors/CCRuleEvaluateProcessor\n*L\n148#1:219\n151#1:220,3\n148#1:223\n164#1:224\n185#1:225,3\n164#1:228\n*E\n"})
public final class CCRuleEvaluateProcessor
implements PipelineSinkProcessor {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final AhintegrityProcessorUtil ahIntegrityHelper;
    @NotNull
    private final CloudbridgeMetricsTracker ccTracker;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);
    @NotNull
    public static final String domainString = "domain";
    @NotNull
    public static final String pathString = "path";
    @NotNull
    public static final String urlString = "url";

    @Inject
    public CCRuleEvaluateProcessor(@NotNull AhintegrityProcessorUtil ahIntegrityHelper, @NotNull CloudbridgeMetrics metrics) {
        Intrinsics.checkNotNullParameter((Object)ahIntegrityHelper, (String)"ahIntegrityHelper");
        Intrinsics.checkNotNullParameter((Object)metrics, (String)"metrics");
        this.ahIntegrityHelper = ahIntegrityHelper;
        this.ccTracker = CloudbridgeMetrics.DefaultImpls.tracker$default((CloudbridgeMetrics)metrics, (String)"cc_processor_matching", (boolean)false, (int)2, null);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object process(@NotNull ProcessableEvent var1_1, @NotNull Continuation<? super List<ProcessableEvent>> $completion) {
        if (!($completion instanceof process.1)) ** GOTO lbl-1000
        var44_3 = $completion;
        if ((var44_3.label & -2147483648) != 0) {
            var44_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ CCRuleEvaluateProcessor this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.process(null, (Continuation<? super List<ProcessableEvent>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var69_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = event;
                $continuation.label = 1;
                v0 = this.ahIntegrityHelper.getPixelId(event, (Continuation<? super String>)$continuation);
                if (v0 == var69_5) {
                    return var69_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                event = (ProcessableEvent)$continuation.L$1;
                this = (CCRuleEvaluateProcessor)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                metaDestinationDataSourceId = (String)v0;
                dataSourceType = event.getSourceType();
                if (dataSourceType != DataSourceType.ADVERTISER_HOSTED_PIXEL) ** GOTO lbl190
                $continuation.L$0 = this;
                $continuation.L$1 = event;
                $continuation.label = 2;
                v1 = AhintegrityProcessorUtil.getCachedPixelIntegrityResponse$default(this.ahIntegrityHelper, metaDestinationDataSourceId, null, (Continuation)$continuation, 2, null);
                ** if (v1 != var69_5) goto lbl35
lbl34:
                // 1 sources

                return var69_5;
lbl35:
                // 1 sources

                ** GOTO lbl43
            }
            case 2: {
                event = (ProcessableEvent)$continuation.L$1;
                this = (CCRuleEvaluateProcessor)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl43:
                    // 2 sources

                    responseBody = (String)v1;
                    ruleConfig = this.ahIntegrityHelper.getCCWCAConfig(responseBody);
                    ccRules = ruleConfig.getCcRules();
                    wcaRules = ruleConfig.getWcaRules();
                    eventMap = CCRuleEvaluateProcessor.Companion.ccInputCustomDataTransformer(event.getServerSideEvent());
                    matchedCCRules = new ArrayList<E>();
                    matchedWCARules = new ArrayList<E>();
                    v2 = ccRules;
                    if (v2 == null) ** GOTO lbl76
                    $this$forEach$iv = v2;
                    $i$f$forEach = false;
                    for (T element$iv : $this$forEach$iv) {
                        rule = (RuleDefinition)element$iv;
                        $i$a$-forEach-CCRuleEvaluateProcessor$process$2 = false;
                        $this$all$iv = rule.getRule().getAnd();
                        $i$f$all = false;
                        if (!($this$all$iv instanceof Collection) || !((Collection)$this$all$iv).isEmpty()) ** GOTO lbl62
                        v3 = true;
                        ** GOTO lbl71
lbl62:
                        // 2 sources

                        for (T element$iv : $this$all$iv) {
                            ruleCondition = (RuleCondition)element$iv;
                            $i$a$-all-CCRuleEvaluateProcessor$process$2$matched$1 = false;
                            fieldName = ruleCondition.getFieldName();
                            eventVal = eventMap.get(fieldName);
                            if (eventVal != null ? CCWCARuleConfig.Companion.matchAnyValue(eventVal, ruleCondition) : false) continue;
                            v3 = false;
                            ** GOTO lbl71
                        }
                        v3 = true;
lbl71:
                        // 3 sources

                        if (!(matched = v3)) continue;
                        matchedCCRules.add(rule.getId());
                    }
lbl76:
                    // 2 sources

                    v4 = wcaRules;
                    if (v4 == null) ** GOTO lbl127
                    $this$forEach$iv = v4;
                    $i$f$forEach = false;
                    for (T element$iv : $this$forEach$iv) {
                        wcaRule = (RuleDefinition)element$iv;
                        $i$a$-forEach-CCRuleEvaluateProcessor$process$3 = false;
                        v5 = event.getServerSideEvent().getReferrerUrl();
                        if (v5 == null) {
                            v5 = "";
                        }
                        if (!(($i$f$all = (CharSequence)(referrerLink = v5)) == null || $i$f$all.length() == 0)) {
                            v6 = URLDecoder.decode(referrerLink, "UTF-8");
                            Intrinsics.checkNotNullExpressionValue((Object)v6, (String)"decode(...)");
                            referrerLink = v6;
                            resolvedUrl = event.getServerSideEvent().getEventSourceUrl();
                            urls = new ArrayList<E>();
                            domains = new ArrayList<E>();
                            paths = new ArrayList<E>();
                            $i$a$-all-CCRuleEvaluateProcessor$process$2$matched$1 = resolvedUrl;
                            if (!($i$a$-all-CCRuleEvaluateProcessor$process$2$matched$1 == null || $i$a$-all-CCRuleEvaluateProcessor$process$2$matched$1.length() == 0)) {
                                urls.add(resolvedUrl);
                                com.facebook.business.cloudbridge.dataplane.processors.CCRuleEvaluateProcessor$Companion.access$extractFromUrl(CCRuleEvaluateProcessor.Companion, resolvedUrl, domains, paths);
                            }
                            urls.add(referrerLink);
                            com.facebook.business.cloudbridge.dataplane.processors.CCRuleEvaluateProcessor$Companion.access$extractFromUrl(CCRuleEvaluateProcessor.Companion, referrerLink, domains, paths);
                            eventMap.put("url", urls);
                            eventMap.put("domain", domains);
                            eventMap.put("path", paths);
                        }
                        $this$all$iv = wcaRule.getRule().getAnd();
                        $i$f$all = false;
                        if (!($this$all$iv instanceof Collection) || !((Collection)$this$all$iv).isEmpty()) ** GOTO lbl113
                        v7 = true;
                        ** GOTO lbl122
lbl113:
                        // 2 sources

                        for (T element$iv : $this$all$iv) {
                            ruleCondition = (RuleCondition)element$iv;
                            $i$a$-all-CCRuleEvaluateProcessor$process$3$matched$1 = false;
                            fieldName = ruleCondition.getFieldName();
                            eventVal = eventMap.get(fieldName);
                            if (eventVal != null ? CCWCARuleConfig.Companion.matchAnyValue(eventVal, ruleCondition) : false) continue;
                            v7 = false;
                            ** GOTO lbl122
                        }
                        v7 = true;
lbl122:
                        // 3 sources

                        if (!(matched = v7)) continue;
                        matchedWCARules.add(wcaRule.getId());
                    }
lbl127:
                    // 2 sources

                    if (((Collection)matchedCCRules).isEmpty() == false || ((Collection)matchedWCARules).isEmpty() == false) {
                        it = var13_22 = matchedCCRules;
                        var40_44 = null;
                        var39_45 = null;
                        var38_46 = null;
                        var37_47 = null;
                        var36_48 = null;
                        var35_49 = null;
                        var34_50 = null;
                        var33_51 = null;
                        var32_52 = null;
                        var31_53 = null;
                        var30_54 = null;
                        var29_55 = null;
                        var28_56 = event.getServerSideEvent();
                        $i$a$-takeIf-CCRuleEvaluateProcessor$process$4 = false;
                        var41_57 = !((Collection)it).isEmpty();
                        v8 = var41_57 != false ? var13_22 : null;
                        v9 = v8 != null ? CollectionsKt.joinToString$default((Iterable)v8, (CharSequence)",", null, null, (int)0, null, null, (int)62, null) : null;
                        it = var13_22 = matchedWCARules;
                        var41_58 = v9;
                        $i$a$-takeIf-CCRuleEvaluateProcessor$process$5 = false;
                        var42_59 = !((Collection)it).isEmpty();
                        v10 = var42_59 != false ? var13_22 : null;
                        var45_60 = null;
                        var46_61 = 4;
                        var47_62 = null;
                        var48_63 = v10 != null ? CollectionsKt.joinToString$default((Iterable)v10, (CharSequence)",", null, null, (int)0, null, null, (int)62, null) : null;
                        var49_64 = var41_58;
                        var50_65 = null;
                        var51_66 = 126975;
                        var52_67 = null;
                        var53_68 = null;
                        var54_69 = null;
                        var55_70 = null;
                        var56_71 = new CustomConversionsInfo(var49_64, var48_63, var47_62, var46_61, var45_60);
                        var57_72 = var40_44;
                        var58_73 = var39_45;
                        var59_74 = var38_46;
                        var60_75 = var37_47;
                        var61_76 = var36_48;
                        var62_77 = var35_49;
                        var63_78 = var34_50;
                        var64_79 = var33_51;
                        var65_80 = var32_52;
                        var66_81 = var31_53;
                        var67_82 = var30_54;
                        var68_83 = var29_55;
                        var28_56.setEventMetaInfoData(new EventMetaInfoData(var68_83, var67_82, var66_81, var65_80, var64_79, var63_78, var62_77, var61_76, var60_75, var59_74, var58_73, var57_72, var56_71, var55_70, var54_69, var53_68, var52_67, var51_66, var50_65));
                        this.ccTracker.getMeters().usageCounter().increment();
                    }
                }
                catch (Exception e) {
                    CCRuleEvaluateProcessor.logger.error((Throwable)e, (Function0)new Function0<Object>(event){
                        final /* synthetic */ ProcessableEvent $event;
                        {
                            this.$event = $event;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Unable to match CC & WCA data for id: " + this.$event.getSourceId();
                        }
                    });
                    try {
                        $i$a$-runCatching-CCRuleEvaluateProcessor$process$7 = false;
                        this.ccTracker.getMeters().errorCounter().increment();
                        var6_12 = Result.constructor-impl((Object)Unit.INSTANCE);
                    }
                    catch (Throwable var7_15) {
                        var6_13 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var7_15));
                    }
                }
lbl190:
                // 4 sources

                return CollectionsKt.listOf((Object)event);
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

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u001c\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\n2\u0006\u0010\u000b\u001a\u00020\fJ,\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00042\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0011H\u0002J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u000f\u001a\u00020\u0004H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/processors/CCRuleEvaluateProcessor$Companion;", "", "()V", "domainString", "", "logger", "Lmu/KLogger;", "pathString", "urlString", "ccInputCustomDataTransformer", "", "serverSideEvent", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent;", "extractFromUrl", "", "url", "domains", "", "paths", "getURI", "Ljava/net/URI;", "signals.cloudbridge.v2.pipeline.processors.ah-integrity-processor.jar-java17"})
    @SourceDebugExtension(value={"SMAP\nCCRuleEvaluateProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CCRuleEvaluateProcessor.kt\ncom/facebook/business/cloudbridge/dataplane/processors/CCRuleEvaluateProcessor$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,218:1\n1#2:219\n1863#3,2:220\n*S KotlinDebug\n*F\n+ 1 CCRuleEvaluateProcessor.kt\ncom/facebook/business/cloudbridge/dataplane/processors/CCRuleEvaluateProcessor$Companion\n*L\n67#1:220,2\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        private final URI getURI(String url) {
            Object object;
            Object $this$getURI_u24lambda_u240;
            Object object2 = this;
            try {
                $this$getURI_u24lambda_u240 = object2;
                boolean bl = false;
                $this$getURI_u24lambda_u240 = Result.constructor-impl((Object)URI.create(url));
            }
            catch (Throwable bl) {
                $this$getURI_u24lambda_u240 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)bl));
            }
            object2 = $this$getURI_u24lambda_u240;
            Throwable throwable = Result.exceptionOrNull-impl((Object)object2);
            if (throwable == null) {
                object = object2;
            } else {
                Throwable it = throwable;
                boolean bl = false;
                object = null;
            }
            return (URI)object;
        }

        private final void extractFromUrl(String url, List<String> domains, List<String> paths) {
            URI uri = this.getURI(url);
            if (uri != null) {
                CharSequence charSequence = uri.getHost();
                if (!(charSequence == null || charSequence.length() == 0)) {
                    String string = uri.getHost();
                    Intrinsics.checkNotNullExpressionValue((Object)string, (String)"getHost(...)");
                    domains.add(string);
                }
                if (!((charSequence = (CharSequence)uri.getPath()) == null || charSequence.length() == 0)) {
                    String string = uri.getPath();
                    Intrinsics.checkNotNullExpressionValue((Object)string, (String)"getPath(...)");
                    paths.add(string);
                }
            }
        }

        @NotNull
        public final Map<String, Object> ccInputCustomDataTransformer(@NotNull ServerSideEvent serverSideEvent) {
            Map result;
            block28: {
                String url;
                Object it;
                Object params;
                Object refURI;
                Intrinsics.checkNotNullParameter((Object)serverSideEvent, (String)"serverSideEvent");
                result = new LinkedHashMap();
                ServerSideEvent.CustomData customData = serverSideEvent.getCustomData();
                if (customData == null) {
                    return new LinkedHashMap();
                }
                ServerSideEvent.CustomData customData2 = customData;
                String refLink = serverSideEvent.getReferrerUrl();
                CharSequence charSequence = refLink;
                if (!(charSequence == null || charSequence.length() == 0)) {
                    Object $this$forEach$iv;
                    refURI = this.getURI(refLink);
                    if (refURI != null) {
                        String[] stringArray;
                        params = ((URI)refURI).getQuery();
                        Object object = params;
                        if (object != null && (object = StringsKt.split$default((CharSequence)((CharSequence)object), (String[])(stringArray = new String[]{"&"}), (boolean)false, (int)0, (int)6, null)) != null) {
                            $this$forEach$iv = (Iterable)object;
                            boolean $i$f$forEach = false;
                            Iterator iterator = $this$forEach$iv.iterator();
                            while (iterator.hasNext()) {
                                Object element$iv = iterator.next();
                                String p = (String)element$iv;
                                boolean bl = false;
                                String[] stringArray2 = new String[]{"="};
                                List list = StringsKt.split$default((CharSequence)p, (String[])stringArray2, (boolean)false, (int)0, (int)6, null);
                                String key = (String)list.get(0);
                                String value = (String)list.get(1);
                                result.put(key, URLDecoder.decode(value, "UTF-8"));
                            }
                        }
                    }
                    params = result;
                    String string = "referrer_domain";
                    URI uRI = refURI;
                    String string2 = uRI != null ? uRI.getHost() : null;
                    if (string2 == null) {
                        string2 = "";
                    }
                    $this$forEach$iv = string2;
                    params.put(string, $this$forEach$iv);
                }
                String string = customData2.getValue();
                if (string != null) {
                    it = string;
                    boolean bl = false;
                    result.put("value", it);
                }
                String string3 = customData2.getCurrency();
                if (string3 != null) {
                    it = string3;
                    boolean bl = false;
                    result.put("currency", it);
                }
                String string4 = customData2.getContentName();
                if (string4 != null) {
                    it = string4;
                    boolean bl = false;
                    result.put("content_name", it);
                }
                String string5 = customData2.getContentCategory();
                if (string5 != null) {
                    it = string5;
                    boolean bl = false;
                    result.put("content_category", it);
                }
                List list = customData2.getContentIds();
                if (list != null) {
                    it = list;
                    boolean bl = false;
                    result.put("content_ids", it);
                }
                List list2 = customData2.getContents();
                if (list2 != null) {
                    it = list2;
                    boolean bl = false;
                    result.put("contents", it);
                }
                String string6 = customData2.getContentType();
                if (string6 != null) {
                    it = string6;
                    boolean bl = false;
                    result.put("content_type", it);
                }
                String string7 = customData2.getOrderId();
                if (string7 != null) {
                    it = string7;
                    boolean bl = false;
                    result.put("order_id", it);
                }
                String string8 = customData2.getPredictedLtv();
                if (string8 != null) {
                    it = string8;
                    boolean bl = false;
                    result.put("predicted_ltv", it);
                }
                String string9 = customData2.getNumItems();
                if (string9 != null) {
                    it = string9;
                    boolean bl = false;
                    result.put("num_items", it);
                }
                String string10 = customData2.getStatus();
                if (string10 != null) {
                    it = string10;
                    boolean bl = false;
                    result.put("status", it);
                }
                String string11 = customData2.getSearchString();
                if (string11 != null) {
                    it = string11;
                    boolean bl = false;
                    result.put("search_string", it);
                }
                String string12 = customData2.getItemNumber();
                if (string12 != null) {
                    it = string12;
                    boolean bl = false;
                    result.put("item_number", it);
                }
                String string13 = customData2.getDeliveryCategory();
                if (string13 != null) {
                    it = string13;
                    boolean bl = false;
                    result.put("delivery_category", it);
                }
                String string14 = customData2.getLeadEventSource();
                if (string14 != null) {
                    it = string14;
                    boolean bl = false;
                    result.put("lead_event_source", it);
                }
                String string15 = customData2.getEventSource();
                if (string15 != null) {
                    it = string15;
                    boolean bl = false;
                    result.put("event_source", it);
                }
                String string16 = customData2.getSgwEntityId();
                if (string16 != null) {
                    it = string16;
                    boolean bl = false;
                    result.put("sgw_entity_id", it);
                }
                HashMap hashMap = customData2.getCustomProperties();
                if (hashMap != null) {
                    it = hashMap;
                    boolean bl = false;
                    result.putAll((Map)it);
                }
                refURI = serverSideEvent.getEventName();
                if (!(refURI == null || refURI.length() == 0)) {
                    String string17 = serverSideEvent.getEventName();
                    Intrinsics.checkNotNull((Object)string17);
                    result.put("event", string17);
                }
                if ((params = (CharSequence)(url = serverSideEvent.getEventSourceUrl())) == null || params.length() == 0) break block28;
                result.put(CCRuleEvaluateProcessor.urlString, url);
                URI uri = this.getURI(url);
                if (uri != null) {
                    String string18 = uri.getHost();
                    if (string18 != null) {
                        String it2 = string18;
                        boolean bl = false;
                        result.put(CCRuleEvaluateProcessor.domainString, it2);
                    }
                    String string19 = uri.getPath();
                    if (string19 != null) {
                        String it3 = string19;
                        boolean bl = false;
                        result.put(CCRuleEvaluateProcessor.pathString, it3);
                    }
                }
            }
            return result;
        }

        public static final /* synthetic */ void access$extractFromUrl(Companion $this, String url, List domains, List paths) {
            $this.extractFromUrl(url, domains, paths);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

