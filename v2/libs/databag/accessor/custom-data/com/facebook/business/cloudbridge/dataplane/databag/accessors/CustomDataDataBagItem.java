/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.types.DataBagReader
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.types.DataBagWriter
 *  com.fasterxml.jackson.databind.JsonNode
 *  io.vertx.core.json.JsonObject
 *  io.vertx.core.json.jackson.DatabindCodec
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.dataplane.databag.accessors;

import com.facebook.business.cloudbridge.dataplane.databag.accessors.types.DataBagReader;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.types.DataBagWriter;
import com.fasterxml.jackson.databind.JsonNode;
import io.vertx.core.json.JsonObject;
import io.vertx.core.json.jackson.DatabindCodec;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004J\u0010\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0002H\u0016R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u0007X\u0096D\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0011"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/CustomDataDataBagItem;", "Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/types/DataBagReader;", "Lio/vertx/core/json/JsonObject;", "Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/types/DataBagWriter;", "()V", "alias", "", "", "getAlias", "()Ljava/util/List;", "key", "getKey", "()Ljava/lang/String;", "deserialize", "value", "Lcom/fasterxml/jackson/databind/JsonNode;", "serialize", "signals.cloudbridge.v2.libs.databag.accessor.custom-data.jar-java17"})
public final class CustomDataDataBagItem
implements DataBagReader<JsonObject>,
DataBagWriter<JsonObject> {
    @NotNull
    public static final CustomDataDataBagItem INSTANCE = new CustomDataDataBagItem();
    @NotNull
    private static final String key = "custom_data";
    @NotNull
    private static final List<String> alias = CollectionsKt.emptyList();

    private CustomDataDataBagItem() {
    }

    @NotNull
    public String getKey() {
        return key;
    }

    @NotNull
    public List<String> getAlias() {
        return alias;
    }

    @NotNull
    public JsonObject deserialize(@NotNull JsonNode value) {
        Intrinsics.checkNotNullParameter((Object)value, (String)"value");
        JsonObject jsonObject = JsonObject.mapFrom((Object)value);
        Intrinsics.checkNotNullExpressionValue((Object)jsonObject, (String)"mapFrom(...)");
        return jsonObject;
    }

    @NotNull
    public JsonNode serialize(@NotNull JsonObject value) {
        Intrinsics.checkNotNullParameter((Object)value, (String)"value");
        JsonNode jsonNode = DatabindCodec.mapper().readTree(value.toString());
        Intrinsics.checkNotNullExpressionValue((Object)jsonNode, (String)"readTree(...)");
        return jsonNode;
    }
}

