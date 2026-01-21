/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.vertx.core.http.HttpServerRequest
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.capig.common.vertx;

import com.facebook.business.capig.common.vertx.IpAddressKt;
import io.vertx.core.http.HttpServerRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002\u00a8\u0006\u0003"}, d2={"extractIpAddress", "", "Lio/vertx/core/http/HttpServerRequest;", "signals.cloudbridge.v2.libs.common.v2-common-vertx.jar-java17"})
public final class ExtractIpAddressKt {
    @Nullable
    public static final String extractIpAddress(@NotNull HttpServerRequest $this$extractIpAddress) {
        Intrinsics.checkNotNullParameter((Object)$this$extractIpAddress, (String)"<this>");
        String string = IpAddressKt.getFirstValidIpAddress($this$extractIpAddress.getHeader("True-Client-IP"));
        if (string == null && (string = IpAddressKt.getFirstValidIpAddress($this$extractIpAddress.getHeader("CF-Connecting-IP"))) == null && (string = IpAddressKt.getFirstValidIpAddress($this$extractIpAddress.getHeader("X-Real-IP"))) == null && (string = IpAddressKt.getFirstValidIpAddress($this$extractIpAddress.getHeader("X-Forwarded-For"))) == null) {
            string = $this$extractIpAddress.remoteAddress().host();
        }
        return string;
    }
}

