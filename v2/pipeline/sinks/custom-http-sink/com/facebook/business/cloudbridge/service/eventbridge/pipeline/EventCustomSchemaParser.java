/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.web.error.IllegalArgumentSGException
 *  com.facebook.business.cloudbridge.jinja.Jinja
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ActionSource
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent$AppData
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CustomSchema$TemplateEngine
 *  io.vertx.core.json.JsonObject
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.MatchResult
 *  kotlin.text.Regex
 *  kotlin.text.RegexOption
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.service.eventbridge.pipeline;

import com.facebook.business.cloudbridge.commons.web.error.IllegalArgumentSGException;
import com.facebook.business.cloudbridge.jinja.Jinja;
import com.facebook.business.cloudbridge.service.eventbridge.data.ActionSource;
import com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent;
import com.facebook.business.cloudbridge.service.eventbridge.pipeline.EventCustomSchemaParser;
import com.facebook.business.cloudbridge.service.eventbridge.pipeline.EventCustomSchemaParserInterface;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CustomSchema;
import io.vertx.core.json.JsonObject;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0002J\u0018\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rH\u0002J\u001e\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u0011H\u0002J\u001e\u0010\u0012\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u0011H\u0002J(\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u0011H\u0016J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\bH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0019"}, d2={"Lcom/facebook/business/cloudbridge/service/eventbridge/pipeline/EventCustomSchemaParser;", "Lcom/facebook/business/cloudbridge/service/eventbridge/pipeline/EventCustomSchemaParserInterface;", "jinja", "Lcom/facebook/business/cloudbridge/jinja/Jinja;", "(Lcom/facebook/business/cloudbridge/jinja/Jinja;)V", "eventPattern", "Lkotlin/text/Regex;", "formatJsonException", "", "jsonException", "processPlaceholders", "template", "event", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent;", "processPlaceholdersCustomEngine", "schema", "events", "", "processPlaceholdersJinjaEngine", "traverseAndReplace", "Lio/vertx/core/json/JsonObject;", "schemaEngine", "validateSchemaSyntax", "", "templateString", "signals.cloudbridge.v2.pipeline.sinks.custom-http-sink.jar-java17"})
public final class EventCustomSchemaParser
implements EventCustomSchemaParserInterface {
    @NotNull
    private final Jinja jinja;
    @NotNull
    private final Regex eventPattern;

    @Inject
    public EventCustomSchemaParser(@NotNull Jinja jinja) {
        Intrinsics.checkNotNullParameter((Object)jinja, (String)"jinja");
        this.jinja = jinja;
        this.eventPattern = new Regex("\\{\\% for event in events \\%}(.*?)\\{\\% endfor \\%}", RegexOption.DOT_MATCHES_ALL);
    }

    @Override
    @NotNull
    public JsonObject traverseAndReplace(@NotNull String schema, @Nullable String schemaEngine, @NotNull List<ServerSideEvent> events) {
        Intrinsics.checkNotNullParameter((Object)schema, (String)"schema");
        Intrinsics.checkNotNullParameter(events, (String)"events");
        try {
            this.validateSchemaSyntax(schema);
            String renderedTemplate = null;
            renderedTemplate = StringsKt.equals$default((String)schemaEngine, (String)CustomSchema.TemplateEngine.JINJA.toString(), (boolean)false, (int)2, null) ? this.processPlaceholdersJinjaEngine(schema, events) : this.processPlaceholdersCustomEngine(schema, events);
            return new JsonObject(renderedTemplate);
        }
        catch (Exception e) {
            throw new IllegalArgumentSGException(this.formatJsonException("Invalid payload schema: " + e.getMessage()), null, 2, null);
        }
    }

    private final void validateSchemaSyntax(String templateString) {
        int squareBracketCount = 0;
        int curlyBracketCount = 0;
        int n = templateString.length();
        for (int i = 0; i < n; ++i) {
            char c = templateString.charAt(i);
            switch (c) {
                case '{': {
                    ++curlyBracketCount;
                    break;
                }
                case '}': {
                    --curlyBracketCount;
                    break;
                }
                case '[': {
                    ++squareBracketCount;
                    break;
                }
                case ']': {
                    --squareBracketCount;
                }
            }
            if (curlyBracketCount < 0) {
                throw new IllegalArgumentSGException("Unmatched closing curly bracket found.", null, 2, null);
            }
            if (squareBracketCount >= 0) continue;
            throw new IllegalArgumentSGException("Unmatched closing square bracket found.", null, 2, null);
        }
        if (curlyBracketCount != 0) {
            throw new IllegalArgumentSGException("Unmatched opening curly bracket found.", null, 2, null);
        }
        if (squareBracketCount != 0) {
            throw new IllegalArgumentSGException("Unmatched opening square bracket found.", null, 2, null);
        }
        if (!this.eventPattern.containsMatchIn((CharSequence)templateString)) {
            throw new IllegalArgumentSGException("Missing or incorrect loop syntax for event blocks.", null, 2, null);
        }
    }

    private final String processPlaceholders(String template, ServerSideEvent event) {
        ActionSource actionSource = event.getActionSource();
        String string = StringsKt.replace$default((String)template, (String)"{{event.action_source}}", (String)("\"" + (actionSource != null ? actionSource.getActionSource() : null) + "\""), (boolean)false, (int)4, null);
        String string2 = event.getEventName();
        if (string2 == null) {
            string2 = "";
        }
        String string3 = StringsKt.replace$default((String)string, (String)"{{event.event_name}}", (String)("\"" + string2 + "\""), (boolean)false, (int)4, null);
        String string4 = event.getEventTime();
        if (string4 == null) {
            string4 = "";
        }
        String string5 = StringsKt.replace$default((String)string3, (String)"{{event.event_time}}", (String)("\"" + string4 + "\""), (boolean)false, (int)4, null);
        String string6 = event.getEventId();
        if (string6 == null) {
            string6 = "";
        }
        String string7 = StringsKt.replace$default((String)string5, (String)"{{event.event_id}}", (String)("\"" + string6 + "\""), (boolean)false, (int)4, null);
        String string8 = event.getEventSourceUrl();
        if (string8 == null) {
            string8 = "";
        }
        String string9 = StringsKt.replace$default((String)string7, (String)"{{event.event_source_url}}", (String)("\"" + string8 + "\""), (boolean)false, (int)4, null);
        Object object = event.getUserData();
        if (object == null || (object = object.getMadId()) == null || (object = CollectionsKt.joinToString$default((Iterable)((Iterable)object), (CharSequence)", ", (CharSequence)"[", (CharSequence)"]", (int)0, null, (Function1)processPlaceholders.1.INSTANCE, (int)24, null)) == null) {
            object = "[]";
        }
        String string10 = StringsKt.replace$default((String)string9, (String)"{{event.mobile_advertiser_id}}", (String)object, (boolean)false, (int)4, null);
        Object object2 = event.getUserData();
        if (object2 == null || (object2 = object2.getClientIpAddress()) == null) {
            object2 = "";
        }
        String string11 = StringsKt.replace$default((String)string10, (String)"{{event.client_ip_address}}", (String)("\"" + (String)object2 + "\""), (boolean)false, (int)4, null);
        Object object3 = event.getCustomData();
        if (object3 == null || (object3 = object3.getCurrency()) == null) {
            object3 = "";
        }
        String string12 = StringsKt.replace$default((String)string11, (String)"{{event.currency}}", (String)("\"" + (String)object3 + "\""), (boolean)false, (int)4, null);
        Object object4 = event.getCustomData();
        if (object4 == null || (object4 = object4.getValue()) == null) {
            object4 = "";
        }
        String string13 = StringsKt.replace$default((String)string12, (String)"{{event.value}}", (String)("\"" + (String)object4 + "\""), (boolean)false, (int)4, null);
        Object object5 = event.getCustomData();
        if (object5 == null || (object5 = object5.getNumItems()) == null) {
            object5 = "";
        }
        ServerSideEvent.AppData appData = event.getAppData();
        ServerSideEvent.AppData appData2 = event.getAppData();
        return StringsKt.replace$default((String)StringsKt.replace$default((String)StringsKt.replace$default((String)string13, (String)"{{event.num_items}}", (String)("\"" + (String)object5 + "\""), (boolean)false, (int)4, null), (String)"{{event.advertiser_tracking_enabled}}", (String)String.valueOf(appData != null ? appData.getAdvertiserTrackingEnabled() : null), (boolean)false, (int)4, null), (String)"{{event.application_tracking_enabled}}", (String)String.valueOf(appData2 != null ? appData2.getApplicationTrackingEnabled() : null), (boolean)false, (int)4, null);
    }

    private final String processPlaceholdersCustomEngine(String schema, List<ServerSideEvent> events) {
        String result2 = this.eventPattern.replace((CharSequence)schema, (Function1)new Function1<MatchResult, CharSequence>(events, this){
            final /* synthetic */ List<ServerSideEvent> $events;
            final /* synthetic */ EventCustomSchemaParser this$0;
            {
                this.$events = $events;
                this.this$0 = $receiver;
                super(1);
            }

            public final CharSequence invoke(MatchResult match) {
                Intrinsics.checkNotNullParameter((Object)match, (String)"match");
                String eventTemplate = (String)match.getGroupValues().get(1);
                return CollectionsKt.joinToString$default((Iterable)this.$events, (CharSequence)", ", null, null, (int)0, null, (Function1)((Function1)new Function1<ServerSideEvent, CharSequence>(this.this$0, eventTemplate){
                    final /* synthetic */ EventCustomSchemaParser this$0;
                    final /* synthetic */ String $eventTemplate;
                    {
                        this.this$0 = $receiver;
                        this.$eventTemplate = $eventTemplate;
                        super(1);
                    }

                    public final CharSequence invoke(ServerSideEvent event) {
                        Intrinsics.checkNotNullParameter((Object)event, (String)"event");
                        return EventCustomSchemaParser.access$processPlaceholders(this.this$0, this.$eventTemplate, event);
                    }
                }), (int)30, null);
            }
        });
        return result2;
    }

    private final String processPlaceholdersJinjaEngine(String schema, List<ServerSideEvent> events) {
        List mappedEvents = new ArrayList();
        for (ServerSideEvent event : events) {
            mappedEvents.add(event.toMap());
        }
        Object[] objectArray = new Pair[]{new Pair((Object)"events", (Object)mappedEvents)};
        String renderedTemplate = this.jinja.render(schema, CollectionsKt.mutableListOf((Object[])objectArray));
        return renderedTemplate;
    }

    private final String formatJsonException(String jsonException) {
        int atCharIndex = StringsKt.indexOf$default((CharSequence)jsonException, (String)"at [", (int)0, (boolean)false, (int)6, null);
        int lineIndex = StringsKt.indexOf$default((CharSequence)jsonException, (String)"line: ", (int)0, (boolean)false, (int)6, null);
        if (atCharIndex == -1 || lineIndex == -1) {
            return jsonException;
        }
        String string = jsonException.substring(0, atCharIndex - 2);
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"substring(...)");
        Object formattedException = string;
        formattedException = (String)formattedException + " in line: ";
        System.out.println(formattedException);
        int n = jsonException.length();
        for (int i = lineIndex + 6; i < n && jsonException.charAt(i) != ','; ++i) {
            formattedException = (String)formattedException + jsonException.charAt(i);
        }
        formattedException = (String)formattedException + ".";
        return formattedException;
    }

    public static final /* synthetic */ String access$processPlaceholders(EventCustomSchemaParser $this, String template, ServerSideEvent event) {
        return $this.processPlaceholders(template, event);
    }
}

