/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.serialization.CloudbridgeJacksonKt
 *  com.fasterxml.jackson.databind.ObjectMapper
 *  io.vertx.core.json.jackson.DatabindCodec
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 */
package com.facebook.business.cloudbridge.serialization;

import com.facebook.business.cloudbridge.serialization.CloudbridgeJacksonKt;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.vertx.core.json.jackson.DatabindCodec;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u001a\u0006\u0010\u0000\u001a\u00020\u0001\u00a8\u0006\u0002"}, d2={"initJson", "", "signals.cloudbridge.v2.libs.serialization.vertx.jar-java17"})
public final class InitJsonKt {
    public static final void initJson() {
        ObjectMapper objectMapper = DatabindCodec.mapper();
        Intrinsics.checkNotNullExpressionValue((Object)objectMapper, (String)"mapper(...)");
        CloudbridgeJacksonKt.setupCloudbridgeModules((ObjectMapper)objectMapper);
    }
}

