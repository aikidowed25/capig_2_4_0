/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.vertx.core.Handler
 *  io.vertx.ext.web.RoutingContext
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.commons.web;

import com.facebook.business.cloudbridge.commons.web.AuthConfig;
import io.vertx.core.Handler;
import io.vertx.ext.web.RoutingContext;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0012\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003\u00a2\u0006\u0002\u0010\u0006J\u0015\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H\u00c6\u0003J\u001f\u0010\n\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H\u00c6\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\u0013"}, d2={"Lcom/facebook/business/cloudbridge/commons/web/InternalApiAuthConfig;", "Lcom/facebook/business/cloudbridge/commons/web/AuthConfig;", "authHandlers", "", "Lio/vertx/core/Handler;", "Lio/vertx/ext/web/RoutingContext;", "(Ljava/util/List;)V", "getAuthHandlers", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "signals.cloudbridge.v2.libs.common.v2-commons.jar-java17"})
public final class InternalApiAuthConfig
implements AuthConfig {
    @NotNull
    private final List<Handler<RoutingContext>> authHandlers;

    public InternalApiAuthConfig(@NotNull List<? extends Handler<RoutingContext>> authHandlers) {
        Intrinsics.checkNotNullParameter(authHandlers, (String)"authHandlers");
        this.authHandlers = authHandlers;
    }

    @NotNull
    public final List<Handler<RoutingContext>> getAuthHandlers() {
        return this.authHandlers;
    }

    @NotNull
    public final List<Handler<RoutingContext>> component1() {
        return this.authHandlers;
    }

    @NotNull
    public final InternalApiAuthConfig copy(@NotNull List<? extends Handler<RoutingContext>> authHandlers) {
        Intrinsics.checkNotNullParameter(authHandlers, (String)"authHandlers");
        return new InternalApiAuthConfig(authHandlers);
    }

    public static /* synthetic */ InternalApiAuthConfig copy$default(InternalApiAuthConfig internalApiAuthConfig, List list, int n, Object object) {
        if ((n & 1) != 0) {
            list = internalApiAuthConfig.authHandlers;
        }
        return internalApiAuthConfig.copy(list);
    }

    @NotNull
    public String toString() {
        return "InternalApiAuthConfig(authHandlers=" + this.authHandlers + ")";
    }

    public int hashCode() {
        return ((Object)this.authHandlers).hashCode();
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InternalApiAuthConfig)) {
            return false;
        }
        InternalApiAuthConfig internalApiAuthConfig = (InternalApiAuthConfig)other;
        return Intrinsics.areEqual(this.authHandlers, internalApiAuthConfig.authHandlers);
    }
}

