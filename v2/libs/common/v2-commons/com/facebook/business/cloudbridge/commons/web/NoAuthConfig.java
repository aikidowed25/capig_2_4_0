/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.commons.web;

import com.facebook.business.cloudbridge.commons.web.AuthConfig;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2={"Lcom/facebook/business/cloudbridge/commons/web/NoAuthConfig;", "Lcom/facebook/business/cloudbridge/commons/web/AuthConfig;", "()V", "signals.cloudbridge.v2.libs.common.v2-commons.jar-java17"})
public final class NoAuthConfig
implements AuthConfig {
    @NotNull
    public static final NoAuthConfig INSTANCE = new NoAuthConfig();

    private NoAuthConfig() {
    }
}

