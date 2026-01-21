/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.web.inframigration.common;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0005J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/inframigration/common/RemoteClientSessionAuthToken;", "", "webSessionCookie", "", "xsrfToken", "(Ljava/lang/String;Ljava/lang/String;)V", "cookie", "getCookie", "()Ljava/lang/String;", "getWebSessionCookie", "getXsrfToken", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class RemoteClientSessionAuthToken {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final String webSessionCookie;
    @Nullable
    private final String xsrfToken;
    @NotNull
    private final String cookie;
    @NotNull
    public static final String VERTX_WEB_SESSION_COOKIE_NAME = "vertx-web.session";
    @NotNull
    public static final String XSRF_TOKEN = "XSRF-TOKEN";

    public RemoteClientSessionAuthToken(@NotNull String webSessionCookie, @Nullable String xsrfToken) {
        Intrinsics.checkNotNullParameter((Object)webSessionCookie, (String)"webSessionCookie");
        this.webSessionCookie = webSessionCookie;
        this.xsrfToken = xsrfToken;
        CharSequence charSequence = this.xsrfToken;
        this.cookie = charSequence == null || charSequence.length() == 0 ? this.webSessionCookie : "XSRF-TOKEN=" + this.xsrfToken + ";" + this.webSessionCookie;
    }

    @NotNull
    public final String getWebSessionCookie() {
        return this.webSessionCookie;
    }

    @Nullable
    public final String getXsrfToken() {
        return this.xsrfToken;
    }

    @NotNull
    public final String getCookie() {
        return this.cookie;
    }

    @NotNull
    public final String component1() {
        return this.webSessionCookie;
    }

    @Nullable
    public final String component2() {
        return this.xsrfToken;
    }

    @NotNull
    public final RemoteClientSessionAuthToken copy(@NotNull String webSessionCookie, @Nullable String xsrfToken) {
        Intrinsics.checkNotNullParameter((Object)webSessionCookie, (String)"webSessionCookie");
        return new RemoteClientSessionAuthToken(webSessionCookie, xsrfToken);
    }

    public static /* synthetic */ RemoteClientSessionAuthToken copy$default(RemoteClientSessionAuthToken remoteClientSessionAuthToken, String string, String string2, int n, Object object) {
        if ((n & 1) != 0) {
            string = remoteClientSessionAuthToken.webSessionCookie;
        }
        if ((n & 2) != 0) {
            string2 = remoteClientSessionAuthToken.xsrfToken;
        }
        return remoteClientSessionAuthToken.copy(string, string2);
    }

    @NotNull
    public String toString() {
        return "RemoteClientSessionAuthToken(webSessionCookie=" + this.webSessionCookie + ", xsrfToken=" + this.xsrfToken + ")";
    }

    public int hashCode() {
        int result2 = this.webSessionCookie.hashCode();
        result2 = result2 * 31 + (this.xsrfToken == null ? 0 : this.xsrfToken.hashCode());
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RemoteClientSessionAuthToken)) {
            return false;
        }
        RemoteClientSessionAuthToken remoteClientSessionAuthToken = (RemoteClientSessionAuthToken)other;
        if (!Intrinsics.areEqual((Object)this.webSessionCookie, (Object)remoteClientSessionAuthToken.webSessionCookie)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.xsrfToken, (Object)remoteClientSessionAuthToken.xsrfToken);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/inframigration/common/RemoteClientSessionAuthToken$Companion;", "", "()V", "VERTX_WEB_SESSION_COOKIE_NAME", "", "XSRF_TOKEN", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

