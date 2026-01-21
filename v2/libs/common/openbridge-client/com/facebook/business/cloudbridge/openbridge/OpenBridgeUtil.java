/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.openbridge;

import kotlin.Metadata;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/openbridge/OpenBridgeUtil;", "", "()V", "formatDomain", "", "url", "formatURL", "signals.cloudbridge.v2.libs.common.openbridge-client.jar-java17"})
public final class OpenBridgeUtil {
    @NotNull
    public static final OpenBridgeUtil INSTANCE = new OpenBridgeUtil();

    private OpenBridgeUtil() {
    }

    @Nullable
    public final String formatURL(@Nullable String url) {
        if (url == null) {
            return null;
        }
        String domain = ((Object)StringsKt.trim((CharSequence)StringsKt.removePrefix((String)url, (CharSequence)"https://"))).toString();
        return ((CharSequence)domain).length() == 0 ? domain : "https://" + domain;
    }

    @Nullable
    public final String formatDomain(@Nullable String url) {
        if (url == null) {
            return null;
        }
        String domain = StringsKt.removeSuffix((String)StringsKt.removePrefix((String)url, (CharSequence)"https://"), (CharSequence)"/.open-bridge");
        return ((Object)StringsKt.trim((CharSequence)domain)).toString();
    }
}

