/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.jinja.Jinja
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent
 *  com.fasterxml.jackson.core.JsonProcessingException
 *  com.fasterxml.jackson.core.type.TypeReference
 *  com.fasterxml.jackson.databind.Module
 *  com.fasterxml.jackson.databind.ObjectMapper
 *  com.fasterxml.jackson.module.kotlin.KotlinModule$Builder
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.dataplane.webhook.mapper;

import com.facebook.business.cloudbridge.dataplane.webhook.mapper.WebhookPayloadMapper;
import com.facebook.business.cloudbridge.jinja.Jinja;
import com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.Module;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.module.kotlin.KotlinModule;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u001e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bJ\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0002J\u0014\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0013"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/webhook/mapper/WebhookPayloadMapper;", "", "jinjaEngine", "Lcom/facebook/business/cloudbridge/jinja/Jinja;", "(Lcom/facebook/business/cloudbridge/jinja/Jinja;)V", "logger", "Lmu/KLogger;", "mapToServerSideEvents", "", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent;", "payload", "", "template", "parseServerSideEvents", "json", "validateEvents", "", "events", "Companion", "signals.cloudbridge.v2.pipeline.sources.webhook-event-source.jar-java17"})
@SourceDebugExtension(value={"SMAP\nWebhookPayloadMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebhookPayloadMapper.kt\ncom/facebook/business/cloudbridge/dataplane/webhook/mapper/WebhookPayloadMapper\n+ 2 Extensions.kt\ncom/fasterxml/jackson/module/kotlin/ExtensionsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,92:1\n50#2:93\n43#2:94\n50#2:95\n43#2:96\n774#3:97\n865#3,2:98\n*S KotlinDebug\n*F\n+ 1 WebhookPayloadMapper.kt\ncom/facebook/business/cloudbridge/dataplane/webhook/mapper/WebhookPayloadMapper\n*L\n38#1:93\n38#1:94\n63#1:95\n63#1:96\n83#1:97\n83#1:98,2\n*E\n"})
public final class WebhookPayloadMapper {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final Jinja jinjaEngine;
    @NotNull
    private final KLogger logger;
    private static final ObjectMapper objectMapper = new ObjectMapper().registerModule((Module)new KotlinModule.Builder().build());

    @Inject
    public WebhookPayloadMapper(@NotNull Jinja jinjaEngine) {
        Intrinsics.checkNotNullParameter((Object)jinjaEngine, (String)"jinjaEngine");
        this.jinjaEngine = jinjaEngine;
        this.logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);
    }

    @NotNull
    public final List<ServerSideEvent> mapToServerSideEvents(@NotNull String payload, @Nullable String template) {
        Intrinsics.checkNotNullParameter((Object)payload, (String)"payload");
        try {
            String string;
            if (template != null) {
                String string2;
                try {
                    ObjectMapper objectMapper = WebhookPayloadMapper.objectMapper;
                    Intrinsics.checkNotNullExpressionValue((Object)objectMapper, (String)"objectMapper");
                    ObjectMapper $this$readValue$iv = objectMapper;
                    boolean $i$f$readValue = false;
                    boolean $i$f$jacksonTypeRef = false;
                    Map payloadData = (Map)$this$readValue$iv.readValue(payload, (TypeReference)new TypeReference<Map<String, ? extends Object>>(){});
                    string2 = this.jinjaEngine.render(template, payloadData);
                }
                catch (Exception e) {
                    this.logger.error((Throwable)e, (Function0)new Function0<Object>(e){
                        final /* synthetic */ Exception $e;
                        {
                            this.$e = $e;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Failed to apply template to payload: " + this.$e.getMessage();
                        }
                    });
                    return CollectionsKt.emptyList();
                }
                string = string2;
            } else {
                string = payload;
            }
            String jsonToProcess2 = string;
            return this.parseServerSideEvents(jsonToProcess2);
        }
        catch (Exception e) {
            this.logger.error((Throwable)e, (Function0)new Function0<Object>(e){
                final /* synthetic */ Exception $e;
                {
                    this.$e = $e;
                    super(0);
                }

                public final Object invoke() {
                    return "Failed to map webhook payload: " + this.$e.getMessage();
                }
            });
            return CollectionsKt.emptyList();
        }
    }

    private final List<ServerSideEvent> parseServerSideEvents(String json) {
        List list;
        try {
            ObjectMapper objectMapper = WebhookPayloadMapper.objectMapper;
            Intrinsics.checkNotNullExpressionValue((Object)objectMapper, (String)"objectMapper");
            ObjectMapper $this$readValue$iv = objectMapper;
            boolean $i$f$readValue = false;
            boolean $i$f$jacksonTypeRef = false;
            ServerSideEvent singleEvent = (ServerSideEvent)$this$readValue$iv.readValue(json, (TypeReference)new TypeReference<ServerSideEvent>(){});
            list = CollectionsKt.listOf((Object)singleEvent);
        }
        catch (JsonProcessingException e) {
            this.logger.error((Throwable)e, (Function0)new Function0<Object>(e){
                final /* synthetic */ JsonProcessingException $e;
                {
                    this.$e = $e;
                    super(0);
                }

                public final Object invoke() {
                    return "Failed to parse ServerSideEvents: " + this.$e.getMessage();
                }
            });
            list = CollectionsKt.emptyList();
        }
        return list;
    }

    /*
     * WARNING - void declaration
     */
    public final boolean validateEvents(@NotNull List<ServerSideEvent> events) {
        void $this$filterTo$iv$iv;
        Intrinsics.checkNotNullParameter(events, (String)"events");
        if (events.isEmpty()) {
            this.logger.warn((Function0)validateEvents.1.INSTANCE);
            return false;
        }
        Iterable $this$filter$iv = events;
        boolean $i$f$filter = false;
        Iterable iterable = $this$filter$iv;
        Collection destination$iv$iv = new ArrayList();
        boolean $i$f$filterTo = false;
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            ServerSideEvent it = (ServerSideEvent)element$iv$iv;
            boolean bl = false;
            CharSequence charSequence = it.getEventName();
            boolean bl2 = charSequence == null || charSequence.length() == 0;
            if (!bl2) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        List invalidEvents = (List)destination$iv$iv;
        if (!((Collection)invalidEvents).isEmpty()) {
            this.logger.warn((Function0)new Function0<Object>((List<ServerSideEvent>)invalidEvents){
                final /* synthetic */ List<ServerSideEvent> $invalidEvents;
                {
                    this.$invalidEvents = $invalidEvents;
                    super(0);
                }

                public final Object invoke() {
                    return "Found " + this.$invalidEvents.size() + " events with missing event_name";
                }
            });
            return false;
        }
        return true;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/webhook/mapper/WebhookPayloadMapper$Companion;", "", "()V", "objectMapper", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "kotlin.jvm.PlatformType", "signals.cloudbridge.v2.pipeline.sources.webhook-event-source.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

