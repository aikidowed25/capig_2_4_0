/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.web.WebUtils
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CreationSourcePlatform
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.EventRuleCreationSourceType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.EventRuleGroups
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.EventRuleStatusType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.EventRuleType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.IWLRuleEventType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.MetaPixelConfig
 *  io.vertx.core.Future
 *  io.vertx.core.buffer.Buffer
 *  io.vertx.core.json.JsonArray
 *  io.vertx.core.json.JsonObject
 *  io.vertx.ext.web.client.HttpResponse
 *  io.vertx.ext.web.client.WebClient
 *  io.vertx.kotlin.coroutines.VertxCoroutineKt
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.pipeline.source.ahPixel;

import com.facebook.business.cloudbridge.commons.web.WebUtils;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.MetaPixelConfigClient;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CreationSourcePlatform;
import com.facebook.business.cloudbridge.storage.config.dataobjects.EventRuleCreationSourceType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.EventRuleGroups;
import com.facebook.business.cloudbridge.storage.config.dataobjects.EventRuleStatusType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.EventRuleType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.IWLRuleEventType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.MetaPixelConfig;
import io.vertx.core.Future;
import io.vertx.core.buffer.Buffer;
import io.vertx.core.json.JsonArray;
import io.vertx.core.json.JsonObject;
import io.vertx.ext.web.client.HttpResponse;
import io.vertx.ext.web.client.WebClient;
import io.vertx.kotlin.coroutines.VertxCoroutineKt;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J&\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\n2\u0006\u0010\f\u001a\u00020\u000bH\u0002J \u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000bH\u0002J\u0018\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u000e2\u0006\u0010\u000f\u001a\u00020\u000bH\u0002J\u001e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u000e2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0002J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000bH\u0002J\u0010\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000bH\u0002J*\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u000e0\u00172\u0006\u0010\f\u001a\u00020\u000bH\u0086@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\f\u001a\u00020\u000bH\u0086@\u00a2\u0006\u0002\u0010\u0019J\u001e\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0001\u0018\u00010\n2\u0006\u0010\u001d\u001a\u00020\u000bH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006\u001e"}, d2={"Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/MetaPixelConfigClient;", "", "webClient", "Lio/vertx/ext/web/client/WebClient;", "(Lio/vertx/ext/web/client/WebClient;)V", "logger", "Lmu/KLogger;", "createEventRuleGroup", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/EventRuleGroups;", "responseMap", "", "", "metaPixelId", "extractJsonArrayFromResponse", "", "responseBody", "startingKey", "getAamFields", "getESTRules", "getIsAAMEnabled", "", "getIsFirstPartyCookieEnabled", "loadEstRules", "Lkotlin/Result;", "loadEstRules-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadMetaPixelConfigs", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/MetaPixelConfig;", "parseResponse", "response", "signals.cloudbridge.v2.pipeline.sources.pipeline-sources-common.jar-java17"})
@SourceDebugExtension(value={"SMAP\nMetaPixelConfigClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MetaPixelConfigClient.kt\ncom/facebook/business/cloudbridge/pipeline/source/ahPixel/MetaPixelConfigClient\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,188:1\n1611#2,9:189\n1863#2:198\n1864#2:200\n1620#2:201\n1611#2,9:202\n1863#2:211\n1864#2:213\n1620#2:214\n1611#2,9:216\n1863#2:225\n1864#2:227\n1620#2:228\n1#3:199\n1#3:212\n1#3:215\n1#3:226\n*S KotlinDebug\n*F\n+ 1 MetaPixelConfigClient.kt\ncom/facebook/business/cloudbridge/pipeline/source/ahPixel/MetaPixelConfigClient\n*L\n79#1:189,9\n79#1:198\n79#1:200\n79#1:201\n115#1:202,9\n115#1:211\n115#1:213\n115#1:214\n181#1:216,9\n181#1:225\n181#1:227\n181#1:228\n79#1:199\n115#1:212\n181#1:226\n*E\n"})
public final class MetaPixelConfigClient {
    @NotNull
    private final WebClient webClient;
    @NotNull
    private final KLogger logger;

    @Inject
    public MetaPixelConfigClient(@NotNull WebClient webClient) {
        Intrinsics.checkNotNullParameter((Object)webClient, (String)"webClient");
        this.webClient = webClient;
        this.logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Nullable
    public final Object loadMetaPixelConfigs(@NotNull String var1_1, @NotNull Continuation<? super MetaPixelConfig> $completion) {
        if (!($completion instanceof loadMetaPixelConfigs.1)) ** GOTO lbl-1000
        var10_3 = $completion;
        if ((var10_3.label & -2147483648) != 0) {
            var10_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ MetaPixelConfigClient this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.loadMetaPixelConfigs(null, (Continuation<? super MetaPixelConfig>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var11_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var4_6 = this.webClient.getAbs("https://connect.facebook.net/signals/config/" + (String)metaPixelId + "?settings_only").send();
                Intrinsics.checkNotNullExpressionValue((Object)var4_6, (String)"send(...)");
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = VertxCoroutineKt.coAwait((Future)var4_6, (Continuation)$continuation);
                ** if (v0 != var11_5) goto lbl21
lbl20:
                // 1 sources

                return var11_5;
lbl21:
                // 1 sources

                ** GOTO lbl28
            }
            case 1: {
                this = (MetaPixelConfigClient)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl28:
                    // 2 sources

                    if (WebUtils.INSTANCE.isSuccessResponse((response = (HttpResponse)v0).statusCode())) {
                        v1 /* !! */  = (Buffer)response.body();
                        if (v1 /* !! */  == null || (v1 /* !! */  = v1 /* !! */ .toString()) == null) {
                            return null;
                        }
                        responseBody /* !! */  = v1 /* !! */ ;
                        isFirstPartyCookieEnabled = this.getIsFirstPartyCookieEnabled((String)responseBody /* !! */ );
                        isAAMEnabled = this.getIsAAMEnabled((String)responseBody /* !! */ );
                        aamFields = isAAMEnabled != false ? this.getAamFields((String)responseBody /* !! */ ) : CollectionsKt.emptyList();
                        pixelConfig = new MetaPixelConfig(isFirstPartyCookieEnabled != false, isAAMEnabled != false, aamFields);
                        return pixelConfig;
                    }
                    return null;
                }
                catch (Exception var3_8) {
                    return null;
                }
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final boolean getIsFirstPartyCookieEnabled(String responseBody) {
        String cookieConfigString = "fbq.loadPlugin(\"cookie\");";
        String firstPartyCookieString = "\"FirstPartyCookies\", true);";
        return StringsKt.contains$default((CharSequence)responseBody, (CharSequence)cookieConfigString, (boolean)false, (int)2, null) && StringsKt.contains$default((CharSequence)responseBody, (CharSequence)firstPartyCookieString, (boolean)false, (int)2, null);
    }

    private final boolean getIsAAMEnabled(String responseBody) {
        String aamConfigString = "\"AutomaticMatching\", true);";
        return StringsKt.contains$default((CharSequence)responseBody, (CharSequence)aamConfigString, (boolean)false, (int)2, null);
    }

    /*
     * WARNING - void declaration
     */
    private final List<String> getAamFields(String responseBody) {
        void $this$mapNotNullTo$iv$iv;
        String startString = "\"selectedMatchKeys\":";
        String endString = "]});";
        int startIndex = StringsKt.indexOf$default((CharSequence)responseBody, (String)startString, (int)0, (boolean)false, (int)6, null) + 20;
        int endIndex = StringsKt.indexOf$default((CharSequence)responseBody, (String)endString, (int)0, (boolean)false, (int)6, null) + 1;
        String string = responseBody.substring(startIndex, endIndex);
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"substring(...)");
        String substring = string;
        List fieldsArray = CollectionsKt.toList((Iterable)((Iterable)new JsonArray(substring)));
        List fields = new ArrayList();
        Iterable $this$mapNotNull$iv = fieldsArray;
        boolean $i$f$mapNotNull = false;
        Iterable iterable = $this$mapNotNull$iv;
        Collection destination$iv$iv = new ArrayList();
        boolean $i$f$mapNotNullTo = false;
        void $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
        boolean $i$f$forEach = false;
        Iterator iterator = $this$forEach$iv$iv$iv.iterator();
        while (iterator.hasNext()) {
            Object element$iv$iv$iv;
            Object element$iv$iv = element$iv$iv$iv = iterator.next();
            boolean bl = false;
            Object field = element$iv$iv;
            boolean bl2 = false;
            Boolean it$iv$iv = fields.add(field.toString());
            boolean bl3 = false;
            destination$iv$iv.add(it$iv$iv);
        }
        List cfr_ignored_0 = (List)destination$iv$iv;
        return fields;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Nullable
    public final Object loadEstRules-gIAlu-s(@NotNull String var1_1, @NotNull Continuation<? super Result<? extends List<EventRuleGroups>>> $completion) {
        if (!($completion instanceof loadEstRules.1)) ** GOTO lbl-1000
        var6_3 = $completion;
        if ((var6_3.label & -2147483648) != 0) {
            var6_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ MetaPixelConfigClient this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    Object object = this.this$0.loadEstRules-gIAlu-s(null, (Continuation<? super Result<? extends List<EventRuleGroups>>>)((Continuation)this));
                    if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return object;
                    }
                    return Result.box-impl((Object)object);
                }
            };
        }
        $result = $continuation.result;
        var7_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = this.webClient.getAbs("https://connect.facebook.net/signals/config/" + metaPixelId + "?settings_only").send();
                Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"send(...)");
                $continuation.L$0 = this;
                $continuation.L$1 = metaPixelId;
                $continuation.label = 1;
                v1 = VertxCoroutineKt.coAwait((Future)v0, (Continuation)$continuation);
                ** if (v1 != var7_5) goto lbl22
lbl21:
                // 1 sources

                return var7_5;
lbl22:
                // 1 sources

                ** GOTO lbl30
            }
            case 1: {
                metaPixelId = (String)$continuation.L$1;
                this = (MetaPixelConfigClient)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl30:
                    // 2 sources

                    if (WebUtils.INSTANCE.isSuccessResponse((response = (HttpResponse)v1).statusCode())) {
                        v2 /* !! */  = (Buffer)response.body();
                        if (v2 /* !! */  == null || (v2 /* !! */  = v2 /* !! */ .toString()) == null) {
                            return Result.constructor-impl((Object)ResultKt.createFailure((Throwable)new RuntimeException("Response body is null")));
                        }
                        responseBody /* !! */  = v2 /* !! */ ;
                        return Result.constructor-impl(this.getESTRules((String)responseBody /* !! */ , metaPixelId));
                    }
                    var3_6 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)new RuntimeException("Failed to query fbevents for " + metaPixelId + " with response code " + response.statusCode() + " and message " + response.statusMessage() + " response details " + response.body())));
                }
                catch (Exception e) {
                    var3_6 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)e));
                }
                return var3_6;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - void declaration
     */
    private final List<EventRuleGroups> getESTRules(String responseBody, String metaPixelId) {
        void $this$mapNotNullTo$iv$iv;
        String estRuleStarting = "\"estRules\", \"" + metaPixelId + "\", ";
        List<Object> list = this.extractJsonArrayFromResponse(responseBody, estRuleStarting);
        if (list == null) {
            return CollectionsKt.emptyList();
        }
        List<Object> responseList = list;
        Set uniqueMetaRuleIds = new LinkedHashSet();
        Iterable $this$mapNotNull$iv = responseList;
        boolean $i$f$mapNotNull = false;
        Iterable iterable = $this$mapNotNull$iv;
        Collection destination$iv$iv = new ArrayList();
        boolean $i$f$mapNotNullTo = false;
        void $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
        boolean $i$f$forEach = false;
        Iterator iterator = $this$forEach$iv$iv$iv.iterator();
        while (iterator.hasNext()) {
            EventRuleGroups eventRuleGroups;
            Object element$iv$iv$iv;
            Object element$iv$iv = element$iv$iv$iv = iterator.next();
            boolean bl = false;
            Object response = element$iv$iv;
            boolean bl2 = false;
            if (this.parseResponse(response.toString()) == null) {
                eventRuleGroups = null;
            } else {
                String metaRuleId;
                Map<String, Object> responseMap;
                Object object = responseMap.get("rule_id");
                String string = metaRuleId = object instanceof String ? (String)object : null;
                if (metaRuleId == null || !uniqueMetaRuleIds.add(metaRuleId)) {
                    this.logger.debug((Function0)new Function0<Object>(metaRuleId){
                        final /* synthetic */ String $metaRuleId;
                        {
                            this.$metaRuleId = $metaRuleId;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Duplicate or invalid metaRuleId: " + this.$metaRuleId;
                        }
                    });
                    eventRuleGroups = null;
                } else {
                    eventRuleGroups = this.createEventRuleGroup(responseMap, metaPixelId);
                }
            }
            if (eventRuleGroups == null) continue;
            EventRuleGroups it$iv$iv = eventRuleGroups;
            boolean bl3 = false;
            destination$iv$iv.add(it$iv$iv);
        }
        return (List)destination$iv$iv;
    }

    private final List<Object> extractJsonArrayFromResponse(String responseBody, String startingKey) {
        if (!StringsKt.contains$default((CharSequence)responseBody, (CharSequence)startingKey, (boolean)false, (int)2, null)) {
            return null;
        }
        int startingIndex = StringsKt.indexOf$default((CharSequence)responseBody, (String)startingKey, (int)0, (boolean)false, (int)6, null);
        String string = responseBody.substring(startingIndex);
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"substring(...)");
        String subResponseString = string;
        int jsonStartIndex = StringsKt.indexOf$default((CharSequence)subResponseString, (String)"[", (int)0, (boolean)false, (int)6, null);
        int jsonEndIndex = StringsKt.indexOf$default((CharSequence)subResponseString, (String)");", (int)0, (boolean)false, (int)6, null);
        if (jsonStartIndex >= 0 && jsonEndIndex > 0 && jsonStartIndex < jsonEndIndex) {
            List list;
            String string2 = subResponseString.substring(jsonStartIndex, jsonEndIndex);
            Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"substring(...)");
            String ruleJsonString = string2;
            try {
                list = CollectionsKt.toList((Iterable)((Iterable)new JsonArray(ruleJsonString)));
            }
            catch (Exception e) {
                this.logger.debug((Function0)new Function0<Object>(ruleJsonString){
                    final /* synthetic */ String $ruleJsonString;
                    {
                        this.$ruleJsonString = $ruleJsonString;
                        super(0);
                    }

                    public final Object invoke() {
                        return "The plugin from meta pixel is not a valid Json map: " + this.$ruleJsonString;
                    }
                });
                list = null;
            }
            return list;
        }
        return null;
    }

    private final Map<String, Object> parseResponse(String response) {
        Map map;
        try {
            map = new JsonObject(response).getMap();
        }
        catch (Exception e) {
            this.logger.debug((Function0)new Function0<Object>(response){
                final /* synthetic */ String $response;
                {
                    this.$response = $response;
                    super(0);
                }

                public final Object invoke() {
                    return "The EST rules from meta pixel is not a valid Json map: " + this.$response;
                }
            });
            map = null;
        }
        return map;
    }

    /*
     * WARNING - void declaration
     */
    private final EventRuleGroups createEventRuleGroup(Map<String, ? extends Object> responseMap, String metaPixelId) {
        String string;
        List list;
        List list2;
        String string2;
        EventRuleType eventRuleType;
        EventRuleType eventRuleType2;
        EventRuleStatusType eventRuleStatusType;
        EventRuleStatusType eventRuleStatusType2;
        EventRuleCreationSourceType eventRuleCreationSourceType;
        EventRuleCreationSourceType eventRuleCreationSourceType2;
        IWLRuleEventType iWLRuleEventType;
        IWLRuleEventType iWLRuleEventType2;
        Object it;
        String string3;
        String string4;
        Object object = responseMap.get("rule_id");
        String string5 = object instanceof String ? (String)object : null;
        if (string5 == null) {
            return null;
        }
        String metaRuleId = string5;
        String string6 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue((Object)string6, (String)"toString(...)");
        String ahRuleGroupId = string6;
        long currentTime = Instant.now().toEpochMilli();
        String string7 = ahRuleGroupId;
        String string8 = metaPixelId;
        Object object2 = responseMap.get("derived_event_name");
        if (object2 != null) {
            Object object3 = object2;
            string4 = string8;
            string3 = string7;
            boolean bl = false;
            iWLRuleEventType2 = IWLRuleEventType.Companion.fromType(it.toString());
            string7 = string3;
            string8 = string4;
            iWLRuleEventType = iWLRuleEventType2;
        } else {
            iWLRuleEventType = null;
        }
        Object object4 = responseMap.get("creation_source");
        if (object4 != null) {
            it = object4;
            iWLRuleEventType2 = iWLRuleEventType;
            string4 = string8;
            string3 = string7;
            boolean bl = false;
            eventRuleCreationSourceType2 = EventRuleCreationSourceType.valueOf((String)it.toString());
            string7 = string3;
            string8 = string4;
            iWLRuleEventType = iWLRuleEventType2;
            eventRuleCreationSourceType = eventRuleCreationSourceType2;
        } else {
            eventRuleCreationSourceType = null;
        }
        Object object5 = responseMap.get("rule_status");
        if (object5 != null) {
            it = object5;
            eventRuleCreationSourceType2 = eventRuleCreationSourceType;
            iWLRuleEventType2 = iWLRuleEventType;
            string4 = string8;
            string3 = string7;
            boolean bl = false;
            eventRuleStatusType2 = EventRuleStatusType.valueOf((String)it.toString());
            string7 = string3;
            string8 = string4;
            iWLRuleEventType = iWLRuleEventType2;
            eventRuleCreationSourceType = eventRuleCreationSourceType2;
            eventRuleStatusType = eventRuleStatusType2;
        } else {
            eventRuleStatusType = null;
        }
        Object object6 = responseMap.get("rule_purpose");
        if (object6 != null) {
            it = object6;
            eventRuleStatusType2 = eventRuleStatusType;
            eventRuleCreationSourceType2 = eventRuleCreationSourceType;
            iWLRuleEventType2 = iWLRuleEventType;
            string4 = string8;
            string3 = string7;
            boolean bl = false;
            eventRuleType2 = EventRuleType.valueOf((String)it.toString());
            string7 = string3;
            string8 = string4;
            iWLRuleEventType = iWLRuleEventType2;
            eventRuleCreationSourceType = eventRuleCreationSourceType2;
            eventRuleStatusType = eventRuleStatusType2;
            eventRuleType = eventRuleType2;
        } else {
            eventRuleType = null;
        }
        String string9 = String.valueOf(currentTime);
        Object object7 = responseMap.get("transformations");
        List list3 = object7 instanceof List ? (List)object7 : null;
        if (list3 != null) {
            void $this$mapNotNullTo$iv$iv;
            void $this$mapNotNull$iv;
            object7 = list3;
            string2 = string9;
            eventRuleType2 = eventRuleType;
            eventRuleStatusType2 = eventRuleStatusType;
            eventRuleCreationSourceType2 = eventRuleCreationSourceType;
            iWLRuleEventType2 = iWLRuleEventType;
            string4 = string8;
            string3 = string7;
            boolean $i$f$mapNotNull = false;
            void bl = $this$mapNotNull$iv;
            Collection destination$iv$iv = new ArrayList();
            boolean $i$f$mapNotNullTo = false;
            void $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
            boolean $i$f$forEach = false;
            Iterator iterator = $this$forEach$iv$iv$iv.iterator();
            while (iterator.hasNext()) {
                Integer it$iv$iv;
                Object element$iv$iv$iv;
                Object element$iv$iv = element$iv$iv$iv = iterator.next();
                boolean bl2 = false;
                Object it2 = element$iv$iv;
                boolean bl3 = false;
                if ((it2 instanceof Integer ? (Integer)it2 : null) == null) continue;
                it$iv$iv = it$iv$iv;
                boolean bl4 = false;
                destination$iv$iv.add(it$iv$iv);
            }
            list2 = (List)destination$iv$iv;
            string7 = string3;
            string8 = string4;
            iWLRuleEventType = iWLRuleEventType2;
            eventRuleCreationSourceType = eventRuleCreationSourceType2;
            eventRuleStatusType = eventRuleStatusType2;
            eventRuleType = eventRuleType2;
            string9 = string2;
            list = list2;
        } else {
            list = null;
        }
        Object object8 = responseMap.get("condition");
        if (object8 != null) {
            void it3;
            Object $i$f$mapNotNull = object8;
            list2 = list;
            string2 = string9;
            eventRuleType2 = eventRuleType;
            eventRuleStatusType2 = eventRuleStatusType;
            eventRuleCreationSourceType2 = eventRuleCreationSourceType;
            iWLRuleEventType2 = iWLRuleEventType;
            string4 = string8;
            string3 = string7;
            boolean bl = false;
            String string10 = JsonObject.mapFrom((Object)it3).encode();
            string7 = string3;
            string8 = string4;
            iWLRuleEventType = iWLRuleEventType2;
            eventRuleCreationSourceType = eventRuleCreationSourceType2;
            eventRuleStatusType = eventRuleStatusType2;
            eventRuleType = eventRuleType2;
            string9 = string2;
            list = list2;
            string = string10;
        } else {
            string = null;
        }
        String string11 = metaRuleId;
        String string12 = CreationSourcePlatform.META_CREATION_SOURCE.getValue();
        String string13 = string;
        List list4 = list;
        String string14 = string9;
        EventRuleType eventRuleType3 = eventRuleType;
        EventRuleStatusType eventRuleStatusType3 = eventRuleStatusType;
        EventRuleCreationSourceType eventRuleCreationSourceType3 = eventRuleCreationSourceType;
        IWLRuleEventType iWLRuleEventType3 = iWLRuleEventType;
        String string15 = string8;
        String string16 = string7;
        return new EventRuleGroups(string16, string15, iWLRuleEventType3, eventRuleCreationSourceType3, eventRuleStatusType3, eventRuleType3, string14, list4, string13, string12, string11);
    }
}

