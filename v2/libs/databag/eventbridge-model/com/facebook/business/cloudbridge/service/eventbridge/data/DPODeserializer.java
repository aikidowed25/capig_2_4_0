/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.core.JsonParser
 *  com.fasterxml.jackson.core.JsonToken
 *  com.fasterxml.jackson.databind.DeserializationContext
 *  com.fasterxml.jackson.databind.JavaType
 *  com.fasterxml.jackson.databind.deser.std.StdDeserializer
 *  com.fasterxml.jackson.databind.type.ArrayType
 *  kotlin.Metadata
 *  kotlin.collections.ArraysKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.service.eventbridge.data;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.deser.std.StdDeserializer;
import com.fasterxml.jackson.databind.type.ArrayType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0001:\u0001\nB\u0005\u00a2\u0006\u0002\u0010\u0004J \u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/service/eventbridge/data/DPODeserializer;", "Lcom/fasterxml/jackson/databind/deser/std/StdDeserializer;", "", "", "()V", "deserialize", "p", "Lcom/fasterxml/jackson/core/JsonParser;", "ctxt", "Lcom/fasterxml/jackson/databind/DeserializationContext;", "DPODeserializationException", "signals.cloudbridge.v2.libs.databag.eventbridge-model.jar-java17"})
@SourceDebugExtension(value={"SMAP\nDPODeserializer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DPODeserializer.kt\ncom/facebook/business/cloudbridge/service/eventbridge/data/DPODeserializer\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,31:1\n1557#2:32\n1628#2,3:33\n*S KotlinDebug\n*F\n+ 1 DPODeserializer.kt\ncom/facebook/business/cloudbridge/service/eventbridge/data/DPODeserializer\n*L\n21#1:32\n21#1:33,3\n*E\n"})
public final class DPODeserializer
extends StdDeserializer<List<? extends String>> {
    public DPODeserializer() {
        super(List.class);
    }

    /*
     * WARNING - void declaration
     */
    @Nullable
    public List<String> deserialize(@NotNull JsonParser p, @NotNull DeserializationContext ctxt) {
        List list;
        Intrinsics.checkNotNullParameter((Object)p, (String)"p");
        Intrinsics.checkNotNullParameter((Object)ctxt, (String)"ctxt");
        if (p.currentToken() == JsonToken.START_ARRAY) {
            ArrayType listStringType = ctxt.getTypeFactory().constructArrayType(String.class);
            Object[] result = (String[])ctxt.readValue(p, (JavaType)listStringType);
            Intrinsics.checkNotNull((Object)result);
            list = ArraysKt.toList((Object[])result);
        } else if (p.currentToken() == JsonToken.VALUE_STRING) {
            String value = (String)p.readValueAs(String.class);
            Intrinsics.checkNotNull((Object)value);
            if (((CharSequence)value).length() == 0) {
                list = CollectionsKt.emptyList();
            } else {
                void $this$mapTo$iv$iv;
                String[] result = new String[]{","};
                Iterable $this$map$iv = StringsKt.split$default((CharSequence)value, (String[])result, (boolean)false, (int)0, (int)6, null);
                boolean $i$f$map = false;
                Iterable iterable = $this$map$iv;
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                boolean $i$f$mapTo = false;
                for (Object item$iv$iv : $this$mapTo$iv$iv) {
                    void it;
                    String string = (String)item$iv$iv;
                    Collection collection = destination$iv$iv;
                    boolean bl = false;
                    collection.add(((Object)StringsKt.trim((CharSequence)((CharSequence)it))).toString());
                }
                list = CollectionsKt.toList((Iterable)((List)destination$iv$iv));
            }
        } else if (p.currentToken() == JsonToken.VALUE_NULL) {
            list = null;
        } else {
            throw new DPODeserializationException();
        }
        return list;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0005\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2={"Lcom/facebook/business/cloudbridge/service/eventbridge/data/DPODeserializer$DPODeserializationException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "()V", "signals.cloudbridge.v2.libs.databag.eventbridge-model.jar-java17"})
    private static final class DPODeserializationException
    extends Exception {
        public DPODeserializationException() {
            super("Could not deserialize Data Processing Options");
        }
    }
}

