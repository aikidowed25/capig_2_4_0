/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.core.JsonParser
 *  com.fasterxml.jackson.core.TreeNode
 *  com.fasterxml.jackson.databind.DeserializationContext
 *  com.fasterxml.jackson.databind.JsonDeserializer
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.dataplane.databag;

import com.facebook.business.cloudbridge.dataplane.databag.DataBag;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.TreeNode;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/databag/DataBagDeserializer;", "Lcom/fasterxml/jackson/databind/JsonDeserializer;", "Lcom/facebook/business/cloudbridge/dataplane/databag/DataBag;", "()V", "deserialize", "p", "Lcom/fasterxml/jackson/core/JsonParser;", "ctxt", "Lcom/fasterxml/jackson/databind/DeserializationContext;", "signals.cloudbridge.v2.libs.databag.model.jar-java17"})
public final class DataBagDeserializer
extends JsonDeserializer<DataBag> {
    @NotNull
    public DataBag deserialize(@NotNull JsonParser p, @NotNull DeserializationContext ctxt) {
        Intrinsics.checkNotNullParameter((Object)p, (String)"p");
        Intrinsics.checkNotNullParameter((Object)ctxt, (String)"ctxt");
        Map data = new LinkedHashMap();
        if (!p.isExpectedStartObjectToken()) {
            ctxt.handleUnexpectedToken(DataBag.class, ctxt.getParser());
        }
        while (p.nextFieldName() != null) {
            TreeNode treeNode;
            String key;
            p.nextToken();
            Map map = data;
            Intrinsics.checkNotNullExpressionValue((Object)p.getCodec().readTree(p), (String)"readTree(...)");
            map.put(key, treeNode);
            p.skipChildren();
        }
        return new DataBag(data, null, 2, null);
    }
}

