/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.databind.ObjectMapper
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.cloudflare.cloudflareclient;

import com.facebook.business.cloudbridge.cloudflare.models.CloudflareResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000\u0018\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a+\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00010\u0006\u00a2\u0006\u0002\u0010\u0007\u00a8\u0006\b"}, d2={"toClass", "T", "Lcom/facebook/business/cloudbridge/cloudflare/models/CloudflareResponse;", "objectMapper", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "valueType", "Ljava/lang/Class;", "(Lcom/facebook/business/cloudbridge/cloudflare/models/CloudflareResponse;Lcom/fasterxml/jackson/databind/ObjectMapper;Ljava/lang/Class;)Ljava/lang/Object;", "signals.cloudbridge.v2.libs.cb-cloudflare.jar-java17"})
public final class ConversionKt {
    public static final <T> T toClass(@NotNull CloudflareResponse $this$toClass, @NotNull ObjectMapper objectMapper, @NotNull Class<T> valueType) {
        Intrinsics.checkNotNullParameter((Object)$this$toClass, (String)"<this>");
        Intrinsics.checkNotNullParameter((Object)objectMapper, (String)"objectMapper");
        Intrinsics.checkNotNullParameter(valueType, (String)"valueType");
        String string = $this$toClass.getBody();
        if (string == null) {
            throw new IllegalStateException("Response body is null");
        }
        String bodyString = string;
        return (T)objectMapper.readValue(bodyString, valueType);
    }
}

