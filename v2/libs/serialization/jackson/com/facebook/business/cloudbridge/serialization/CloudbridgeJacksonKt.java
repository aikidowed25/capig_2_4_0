/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.databind.Module
 *  com.fasterxml.jackson.databind.ObjectMapper
 *  com.fasterxml.jackson.module.kotlin.KotlinFeature
 *  com.fasterxml.jackson.module.kotlin.KotlinModule$Builder
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.serialization;

import com.fasterxml.jackson.databind.Module;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.module.kotlin.KotlinFeature;
import com.fasterxml.jackson.module.kotlin.KotlinModule;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0001\u00a8\u0006\u0002"}, d2={"setupCloudbridgeModules", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "signals.cloudbridge.v2.libs.serialization.jackson.jar-java17"})
public final class CloudbridgeJacksonKt {
    @NotNull
    public static final ObjectMapper setupCloudbridgeModules(@NotNull ObjectMapper $this$setupCloudbridgeModules) {
        Intrinsics.checkNotNullParameter((Object)$this$setupCloudbridgeModules, (String)"<this>");
        ObjectMapper objectMapper = $this$setupCloudbridgeModules.registerModule((Module)new KotlinModule.Builder().configure(KotlinFeature.NullIsSameAsDefault, true).build());
        Intrinsics.checkNotNullExpressionValue((Object)objectMapper, (String)"registerModule(...)");
        return objectMapper;
    }
}

