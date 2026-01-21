/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.web.WebUtils
 *  io.vertx.ext.web.RoutingContext
 *  io.vertx.ext.web.handler.SessionHandler
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.controlplane.account.handler;

import com.facebook.business.cloudbridge.commons.web.WebUtils;
import com.facebook.business.cloudbridge.controlplane.account.handler.CloudbridgeAuthHandler;
import io.vertx.ext.web.RoutingContext;
import io.vertx.ext.web.handler.SessionHandler;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b&\u0018\u0000 \r2\u00020\u0001:\u0001\rB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\f\u0010\u0005\u001a\u00020\u0006*\u00020\u0007H\u0004J\f\u0010\b\u001a\u00020\t*\u00020\u0007H\u0004J\u0018\u0010\n\u001a\u00020\u0006*\u00020\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0004R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/handler/CloudbridgeUserAuthHandler;", "Lcom/facebook/business/cloudbridge/controlplane/account/handler/CloudbridgeAuthHandler;", "sessionHandler", "Lio/vertx/ext/web/handler/SessionHandler;", "(Lio/vertx/ext/web/handler/SessionHandler;)V", "clearSessionCookie", "", "Lio/vertx/ext/web/RoutingContext;", "hasUser", "", "sendRedirect", "overrideUrl", "", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
public abstract class CloudbridgeUserAuthHandler
extends CloudbridgeAuthHandler {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final SessionHandler sessionHandler;
    @NotNull
    public static final String LOGIN_URL = "/login";

    public CloudbridgeUserAuthHandler(@NotNull SessionHandler sessionHandler) {
        Intrinsics.checkNotNullParameter((Object)sessionHandler, (String)"sessionHandler");
        this.sessionHandler = sessionHandler;
    }

    protected final boolean hasUser(@NotNull RoutingContext $this$hasUser) {
        Intrinsics.checkNotNullParameter((Object)$this$hasUser, (String)"<this>");
        return $this$hasUser.user() != null;
    }

    protected final void clearSessionCookie(@NotNull RoutingContext $this$clearSessionCookie) {
        Intrinsics.checkNotNullParameter((Object)$this$clearSessionCookie, (String)"<this>");
        this.sessionHandler.newSession($this$clearSessionCookie);
    }

    protected final void sendRedirect(@NotNull RoutingContext $this$sendRedirect, @Nullable String overrideUrl) {
        Intrinsics.checkNotNullParameter((Object)$this$sendRedirect, (String)"<this>");
        String string = overrideUrl;
        if (string == null) {
            string = $this$sendRedirect.request().uri();
        }
        String redirectUri = string;
        String redirectTarget = URLEncoder.encode(redirectUri, StandardCharsets.UTF_8.toString());
        WebUtils.redirectTo$default((WebUtils)WebUtils.INSTANCE, (RoutingContext)$this$sendRedirect, (String)("/auth/login/?redirect_uri=" + redirectTarget), null, (int)0, (int)12, null);
    }

    public static /* synthetic */ void sendRedirect$default(CloudbridgeUserAuthHandler cloudbridgeUserAuthHandler, RoutingContext routingContext, String string, int n, Object object) {
        if (object != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendRedirect");
        }
        if ((n & 1) != 0) {
            string = null;
        }
        cloudbridgeUserAuthHandler.sendRedirect(routingContext, string);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/handler/CloudbridgeUserAuthHandler$Companion;", "", "()V", "LOGIN_URL", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

