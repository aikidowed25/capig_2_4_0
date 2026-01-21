/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.AdvancedMatchingDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.types.DataBagItem
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CookieSettings
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CookiesConfig
 *  io.vertx.core.buffer.Buffer
 *  io.vertx.core.json.JsonObject
 *  io.vertx.ext.web.RoutingContext
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.SetsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.dataplane.eventenrichment;

import com.facebook.business.cloudbridge.dataplane.databag.accessors.AdvancedMatchingDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.types.DataBagItem;
import com.facebook.business.cloudbridge.dataplane.eventenrichment.EventEnrichmentMiddleware;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CookieSettings;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CookiesConfig;
import com.facebook.business.cloudbridge.util.SignedCookieHandler;
import io.vertx.core.buffer.Buffer;
import io.vertx.core.json.JsonObject;
import io.vertx.ext.web.RoutingContext;
import java.util.Collection;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0002J\u0018\u0010\n\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0002J\u001a\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u001a\u0010\u0011\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u001a\u0010\u0013\u001a\u0004\u0018\u00010\b*\u00020\b2\n\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\u0015H\u0002\u00a8\u0006\u0017"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/eventenrichment/EventEnrichmentMiddleware;", "Lcom/facebook/business/cloudbridge/util/SignedCookieHandler;", "cookiesConfig", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CookiesConfig;", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CookiesConfig;)V", "checkCEEStrongPII", "", "cookie", "Lio/vertx/core/json/JsonObject;", "advancedMatchingData", "mergeJson", "readCookie", "", "cookieValue", "", "event", "Lio/vertx/ext/web/RoutingContext;", "readCookieInternal", "writeCookie", "get", "amd", "Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/types/DataBagItem;", "Companion", "signals.cloudbridge.v2.libs.browser-middleware.jar-java17"})
@SourceDebugExtension(value={"SMAP\nEventEnrichmentMiddleware.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventEnrichmentMiddleware.kt\ncom/facebook/business/cloudbridge/dataplane/eventenrichment/EventEnrichmentMiddleware\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,76:1\n1863#2,2:77\n1755#2,3:79\n1#3:82\n*S KotlinDebug\n*F\n+ 1 EventEnrichmentMiddleware.kt\ncom/facebook/business/cloudbridge/dataplane/eventenrichment/EventEnrichmentMiddleware\n*L\n53#1:77,2\n65#1:79,3\n*E\n"})
public final class EventEnrichmentMiddleware
extends SignedCookieHandler {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);
    @NotNull
    public static final String EVENT_ENRICHMENT_CONTEXT_KEY = "EVENT_ENRICHMENT";
    @NotNull
    public static final String CEE_STRONG_PII = "CEE_STRONG_PII";
    @NotNull
    private static final Set<String> enrichmentEnabledKeys;
    @NotNull
    private static final Set<String> strongPii;

    public EventEnrichmentMiddleware(@NotNull CookiesConfig cookiesConfig) {
        Intrinsics.checkNotNullParameter((Object)cookiesConfig, (String)"cookiesConfig");
        CookieSettings cookieSettings = (CookieSettings)cookiesConfig.getCookieSettings().get(EVENT_ENRICHMENT_CONTEXT_KEY);
        if (cookieSettings == null) {
            cookieSettings = new CookieSettings(null, false, null, null, null, false, null, null, 253, null);
        }
        super(cookieSettings, cookiesConfig.getSigningSecret());
    }

    @Override
    public void readCookie(@Nullable String cookieValue, @NotNull RoutingContext event) {
        Intrinsics.checkNotNullParameter((Object)event, (String)"event");
        try {
            this.readCookieInternal(cookieValue, event);
        }
        catch (Exception e) {
            logger.debug((Throwable)e, (Function0)new Function0<Object>(e){
                final /* synthetic */ Exception $e;
                {
                    this.$e = $e;
                    super(0);
                }

                public final Object invoke() {
                    return " Error while enriching event data " + this.$e.getMessage();
                }
            });
        }
    }

    private final void readCookieInternal(String cookieValue, RoutingContext event) {
        JsonObject cookieJson = cookieValue != null ? new JsonObject(Buffer.buffer((String)cookieValue)) : new JsonObject();
        JsonObject jsonObject = event.body().asJsonObject();
        Intrinsics.checkNotNullExpressionValue((Object)jsonObject, (String)"asJsonObject(...)");
        JsonObject jsonObject2 = this.get(jsonObject, (DataBagItem)AdvancedMatchingDataBagItem.INSTANCE);
        if (jsonObject2 == null) {
            jsonObject2 = new JsonObject();
        }
        JsonObject advancedMatchingData = jsonObject2;
        event.put(CEE_STRONG_PII, (Object)this.checkCEEStrongPII(cookieJson, advancedMatchingData));
        JsonObject mergedJson = this.mergeJson(cookieJson, advancedMatchingData);
        event.put(EVENT_ENRICHMENT_CONTEXT_KEY, (Object)mergedJson);
    }

    private final JsonObject mergeJson(JsonObject cookie, JsonObject advancedMatchingData) {
        Set set = advancedMatchingData.fieldNames();
        Intrinsics.checkNotNullExpressionValue((Object)set, (String)"fieldNames(...)");
        Iterable $this$forEach$iv = set;
        boolean $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            String key = (String)element$iv;
            boolean bl = false;
            if (!enrichmentEnabledKeys.contains(key)) continue;
            cookie.put(key, (Object)advancedMatchingData.getString(key));
        }
        return cookie;
    }

    private final boolean checkCEEStrongPII(JsonObject cookie, JsonObject advancedMatchingData) {
        boolean bl;
        block3: {
            Set cookieKeys = cookie.fieldNames();
            Set eventKeys = advancedMatchingData.fieldNames();
            Iterable $this$any$iv = strongPii;
            boolean $i$f$any = false;
            if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                bl = false;
            } else {
                for (Object element$iv : $this$any$iv) {
                    String key = (String)element$iv;
                    boolean bl2 = false;
                    if (!(cookieKeys.contains(key) && !eventKeys.contains(key))) continue;
                    bl = true;
                    break block3;
                }
                bl = false;
            }
        }
        return bl;
    }

    @Override
    @Nullable
    public String writeCookie(@NotNull RoutingContext event) {
        Intrinsics.checkNotNullParameter((Object)event, (String)"event");
        JsonObject jsonObject = (JsonObject)event.get(EVENT_ENRICHMENT_CONTEXT_KEY);
        return jsonObject != null ? jsonObject.encode() : null;
    }

    private final JsonObject get(JsonObject $this$get, DataBagItem<?> amd) {
        JsonObject jsonObject;
        block1: {
            for (String it : (Iterable)CollectionsKt.plus((Collection)CollectionsKt.listOf((Object)amd.getKey()), (Iterable)amd.getAlias())) {
                boolean bl = false;
                JsonObject jsonObject2 = $this$get.getJsonObject(it);
                if (jsonObject2 == null) continue;
                jsonObject = jsonObject2;
                break block1;
            }
            jsonObject = null;
        }
        return jsonObject;
    }

    static {
        Object[] objectArray = new String[]{"em", "ph", "ge", "db", "fn", "ln", "ct", "zp", "st", "country", "external_id"};
        enrichmentEnabledKeys = SetsKt.setOf((Object[])objectArray);
        objectArray = new String[]{"em", "ph"};
        strongPii = SetsKt.setOf((Object[])objectArray);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\t\u00a8\u0006\u000e"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/eventenrichment/EventEnrichmentMiddleware$Companion;", "", "()V", "CEE_STRONG_PII", "", "EVENT_ENRICHMENT_CONTEXT_KEY", "enrichmentEnabledKeys", "", "getEnrichmentEnabledKeys", "()Ljava/util/Set;", "logger", "Lmu/KLogger;", "strongPii", "getStrongPii", "signals.cloudbridge.v2.libs.browser-middleware.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final Set<String> getEnrichmentEnabledKeys() {
            return enrichmentEnabledKeys;
        }

        @NotNull
        public final Set<String> getStrongPii() {
            return strongPii;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

