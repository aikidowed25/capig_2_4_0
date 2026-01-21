/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent
 *  io.vertx.core.json.JsonObject
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.service.eventbridge.pipeline;

import com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent;
import io.vertx.core.json.JsonObject;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH&\u00a8\u0006\n"}, d2={"Lcom/facebook/business/cloudbridge/service/eventbridge/pipeline/EventCustomSchemaParserInterface;", "", "traverseAndReplace", "Lio/vertx/core/json/JsonObject;", "schema", "", "schemaEngine", "events", "", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent;", "signals.cloudbridge.v2.pipeline.sinks.custom-http-sink.jar-java17"})
public interface EventCustomSchemaParserInterface {
    @NotNull
    public JsonObject traverseAndReplace(@NotNull String var1, @Nullable String var2, @NotNull List<ServerSideEvent> var3);
}

