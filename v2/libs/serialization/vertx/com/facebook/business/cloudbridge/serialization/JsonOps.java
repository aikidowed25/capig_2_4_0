/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.core.JsonProcessingException
 *  com.fasterxml.jackson.databind.JsonMappingException
 *  com.fasterxml.jackson.databind.JsonNode
 *  com.fasterxml.jackson.databind.ObjectMapper
 *  io.vertx.core.json.DecodeException
 *  io.vertx.core.json.Json
 *  io.vertx.core.json.JsonObject
 *  io.vertx.core.json.pointer.JsonPointer
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.serialization;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.vertx.core.json.DecodeException;
import io.vertx.core.json.Json;
import io.vertx.core.json.JsonObject;
import io.vertx.core.json.pointer.JsonPointer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J(\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f\u00a8\u0006\r"}, d2={"Lcom/facebook/business/cloudbridge/serialization/JsonOps;", "", "()V", "updateInPlace", "", "targetObject", "Lio/vertx/core/json/JsonObject;", "jsonPointer", "Lio/vertx/core/json/pointer/JsonPointer;", "newValue", "", "allowNewNodes", "", "signals.cloudbridge.v2.libs.serialization.vertx.jar-java17"})
public final class JsonOps {
    @NotNull
    public static final JsonOps INSTANCE = new JsonOps();

    private JsonOps() {
    }

    public final void updateInPlace(@NotNull JsonObject targetObject, @NotNull JsonPointer jsonPointer, @NotNull String newValue, boolean allowNewNodes) {
        JsonNode jsonNode;
        Intrinsics.checkNotNullParameter((Object)targetObject, (String)"targetObject");
        Intrinsics.checkNotNullParameter((Object)jsonPointer, (String)"jsonPointer");
        Intrinsics.checkNotNullParameter((Object)newValue, (String)"newValue");
        ObjectMapper objMapper = new ObjectMapper();
        JsonNode jsonNode2 = objMapper.readTree(targetObject.toString());
        Intrinsics.checkNotNullExpressionValue((Object)jsonNode2, (String)"readTree(...)");
        JsonNode rootNode = jsonNode2;
        JsonNode jsonNode3 = rootNode.at(jsonPointer.toString());
        Intrinsics.checkNotNullExpressionValue((Object)jsonNode3, (String)"at(...)");
        JsonNode nodeToUpdate = jsonNode3;
        if (!allowNewNodes && nodeToUpdate.isMissingNode()) {
            throw new DecodeException("Unknown field " + jsonPointer + ", unable to update");
        }
        Object newJsonValue = nodeToUpdate.isTextual() ? "\"" + newValue + "\"" : newValue;
        try {
            JsonNode jsonNode4;
            try {
                jsonNode4 = objMapper.readTree((String)newJsonValue);
            }
            catch (JsonProcessingException e) {
                if (!nodeToUpdate.isNull() && !nodeToUpdate.isMissingNode()) {
                    throw e;
                }
                newJsonValue = "\"" + (String)newJsonValue + "\"";
                jsonNode4 = objMapper.readTree((String)newJsonValue);
            }
            jsonNode = jsonNode4;
            Intrinsics.checkNotNull((Object)jsonNode);
        }
        catch (JsonMappingException e) {
            throw new DecodeException("Unable to map new value (expected type is " + nodeToUpdate.getNodeType() + ") with error: " + e.getMessage(), (Throwable)e);
        }
        catch (JsonProcessingException e) {
            throw new DecodeException("Unable to process new value (expected type is " + nodeToUpdate.getNodeType() + ") with error: " + e.getMessage(), (Throwable)e);
        }
        JsonNode newNode = jsonNode;
        if (!nodeToUpdate.isNull() && !nodeToUpdate.isMissingNode() && nodeToUpdate.getNodeType() != newNode.getNodeType()) {
            throw new DecodeException("Invalid type provided for update, expected " + nodeToUpdate.getNodeType() + " but got " + newNode.getNodeType());
        }
        Object newJson = Json.decodeValue((String)newJsonValue);
        jsonPointer.writeJson((Object)targetObject, newJson, true);
    }

    public static /* synthetic */ void updateInPlace$default(JsonOps jsonOps, JsonObject jsonObject, JsonPointer jsonPointer, String string, boolean bl, int n, Object object) {
        if ((n & 8) != 0) {
            bl = false;
        }
        jsonOps.updateInPlace(jsonObject, jsonPointer, string, bl);
    }
}

