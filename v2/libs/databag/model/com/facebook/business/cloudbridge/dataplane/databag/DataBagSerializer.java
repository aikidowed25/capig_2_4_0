/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.core.JsonGenerator
 *  com.fasterxml.jackson.core.TreeNode
 *  com.fasterxml.jackson.databind.JsonNode
 *  com.fasterxml.jackson.databind.JsonSerializer
 *  com.fasterxml.jackson.databind.SerializerProvider
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.dataplane.databag;

import com.facebook.business.cloudbridge.dataplane.databag.DataBag;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.TreeNode;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/databag/DataBagSerializer;", "Lcom/fasterxml/jackson/databind/JsonSerializer;", "Lcom/facebook/business/cloudbridge/dataplane/databag/DataBag;", "()V", "serialize", "", "value", "gen", "Lcom/fasterxml/jackson/core/JsonGenerator;", "serializers", "Lcom/fasterxml/jackson/databind/SerializerProvider;", "signals.cloudbridge.v2.libs.databag.model.jar-java17"})
@SourceDebugExtension(value={"SMAP\nDataBagSerializer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataBagSerializer.kt\ncom/facebook/business/cloudbridge/dataplane/databag/DataBagSerializer\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,20:1\n1863#2,2:21\n*S KotlinDebug\n*F\n+ 1 DataBagSerializer.kt\ncom/facebook/business/cloudbridge/dataplane/databag/DataBagSerializer\n*L\n11#1:21,2\n*E\n"})
public final class DataBagSerializer
extends JsonSerializer<DataBag> {
    public void serialize(@NotNull DataBag value, @NotNull JsonGenerator gen, @NotNull SerializerProvider serializers) {
        Intrinsics.checkNotNullParameter((Object)value, (String)"value");
        Intrinsics.checkNotNullParameter((Object)gen, (String)"gen");
        Intrinsics.checkNotNullParameter((Object)serializers, (String)"serializers");
        gen.writeStartObject();
        Iterable $this$forEach$iv = value.getRawEntries();
        boolean $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            Pair pair = (Pair)element$iv;
            boolean bl = false;
            String key = (String)pair.component1();
            JsonNode value2 = (JsonNode)pair.component2();
            gen.writeFieldName(key);
            gen.getCodec().writeTree(gen, (TreeNode)value2);
        }
        gen.writeEndObject();
        gen.close();
    }
}

