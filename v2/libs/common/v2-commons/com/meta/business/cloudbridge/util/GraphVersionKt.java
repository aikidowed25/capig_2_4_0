/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.meta.business.cloudbridge.util;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u0012\u0010\u0000\u001a\u00020\u00012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u00a8\u0006\u0003"}, d2={"getSupportedGraphVersion", "", "apiVersion", "signals.cloudbridge.v2.libs.common.v2-commons.jar-java17"})
public final class GraphVersionKt {
    @NotNull
    public static final String getSupportedGraphVersion(@Nullable String apiVersion) {
        String version;
        String string = apiVersion;
        if (string == null) {
            string = "v21.0";
        }
        return (version = string).compareTo("v21.0") < 0 ? "v21.0" : version;
    }

    public static /* synthetic */ String getSupportedGraphVersion$default(String string, int n, Object object) {
        if ((n & 1) != 0) {
            string = null;
        }
        return GraphVersionKt.getSupportedGraphVersion(string);
    }
}

