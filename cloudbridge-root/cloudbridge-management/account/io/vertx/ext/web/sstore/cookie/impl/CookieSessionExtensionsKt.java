/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.vertx.ext.web.sstore.cookie.impl.CookieSession
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package io.vertx.ext.web.sstore.cookie.impl;

import io.vertx.ext.web.sstore.cookie.impl.CookieSession;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000\u0014\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\u0012\u0010\u0003\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0005\u00a8\u0006\u0006"}, d2={"oldVersionHackily", "", "Lio/vertx/ext/web/sstore/cookie/impl/CookieSession;", "setValueHackily", "payload", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
public final class CookieSessionExtensionsKt {
    @NotNull
    public static final CookieSession setValueHackily(@NotNull CookieSession $this$setValueHackily, @NotNull String payload) {
        Intrinsics.checkNotNullParameter((Object)$this$setValueHackily, (String)"<this>");
        Intrinsics.checkNotNullParameter((Object)payload, (String)"payload");
        CookieSession cookieSession = $this$setValueHackily.setValue(payload);
        Intrinsics.checkNotNullExpressionValue((Object)cookieSession, (String)"setValue(...)");
        return cookieSession;
    }

    public static final int oldVersionHackily(@NotNull CookieSession $this$oldVersionHackily) {
        Intrinsics.checkNotNullParameter((Object)$this$oldVersionHackily, (String)"<this>");
        return $this$oldVersionHackily.oldVersion();
    }
}

