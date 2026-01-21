/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.core.JsonParser
 *  com.fasterxml.jackson.databind.DeserializationContext
 *  com.fasterxml.jackson.databind.JsonDeserializer
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.service.eventbridge.data;

import com.facebook.business.cloudbridge.service.eventbridge.data.DataProcessingOptionsCountry;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/service/eventbridge/data/DataProcessingOptionsCountryDeserializer;", "Lcom/fasterxml/jackson/databind/JsonDeserializer;", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/DataProcessingOptionsCountry;", "()V", "deserialize", "p", "Lcom/fasterxml/jackson/core/JsonParser;", "ctxt", "Lcom/fasterxml/jackson/databind/DeserializationContext;", "signals.cloudbridge.v2.libs.databag.accessor.data-processing-options.jar-java17"})
@SourceDebugExtension(value={"SMAP\nDataProcessingOptionsCountry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataProcessingOptionsCountry.kt\ncom/facebook/business/cloudbridge/service/eventbridge/data/DataProcessingOptionsCountryDeserializer\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,23:1\n1137#2,2:24\n*S KotlinDebug\n*F\n+ 1 DataProcessingOptionsCountry.kt\ncom/facebook/business/cloudbridge/service/eventbridge/data/DataProcessingOptionsCountryDeserializer\n*L\n21#1:24,2\n*E\n"})
public final class DataProcessingOptionsCountryDeserializer
extends JsonDeserializer<DataProcessingOptionsCountry> {
    @NotNull
    public DataProcessingOptionsCountry deserialize(@NotNull JsonParser p, @NotNull DeserializationContext ctxt) {
        DataProcessingOptionsCountry element$iv;
        block2: {
            Intrinsics.checkNotNullParameter((Object)p, (String)"p");
            Intrinsics.checkNotNullParameter((Object)ctxt, (String)"ctxt");
            DataProcessingOptionsCountry[] $this$first$iv = DataProcessingOptionsCountry.values();
            boolean $i$f$first = false;
            int n = $this$first$iv.length;
            for (int i = 0; i < n; ++i) {
                DataProcessingOptionsCountry it = element$iv = $this$first$iv[i];
                boolean bl = false;
                if (!(it.getCountryCode() == p.getValueAsInt())) {
                    continue;
                }
                break block2;
            }
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        }
        return element$iv;
    }
}

