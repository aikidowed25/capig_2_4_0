/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.vertx.core.json.JsonObject
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.controlplane.account.headless;

import io.vertx.core.json.JsonObject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\u0006\u0010\u0016\u001a\u00020\u0017J\t\u0010\u0018\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t\u00a8\u0006\u001a"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/headless/ClientTokenResponse;", "", "accessToken", "", "expiresIn", "", "tokenType", "(Ljava/lang/String;JLjava/lang/String;)V", "getAccessToken", "()Ljava/lang/String;", "getExpiresIn", "()J", "getTokenType", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toJson", "Lio/vertx/core/json/JsonObject;", "toString", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
public final class ClientTokenResponse {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final String accessToken;
    private final long expiresIn;
    @NotNull
    private final String tokenType;
    @NotNull
    public static final String CONTENT_TYPE = "application/json";

    public ClientTokenResponse(@NotNull String accessToken, long expiresIn, @NotNull String tokenType) {
        Intrinsics.checkNotNullParameter((Object)accessToken, (String)"accessToken");
        Intrinsics.checkNotNullParameter((Object)tokenType, (String)"tokenType");
        this.accessToken = accessToken;
        this.expiresIn = expiresIn;
        this.tokenType = tokenType;
    }

    public /* synthetic */ ClientTokenResponse(String string, long l, String string2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 4) != 0) {
            string2 = "Bearer";
        }
        this(string, l, string2);
    }

    @NotNull
    public final String getAccessToken() {
        return this.accessToken;
    }

    public final long getExpiresIn() {
        return this.expiresIn;
    }

    @NotNull
    public final String getTokenType() {
        return this.tokenType;
    }

    @NotNull
    public final JsonObject toJson() {
        JsonObject jsonObject = JsonObject.of((String)"access_token", (Object)this.accessToken, (String)"expires_in", (Object)this.expiresIn, (String)"token_type", (Object)this.tokenType);
        Intrinsics.checkNotNullExpressionValue((Object)jsonObject, (String)"of(...)");
        return jsonObject;
    }

    @NotNull
    public final String component1() {
        return this.accessToken;
    }

    public final long component2() {
        return this.expiresIn;
    }

    @NotNull
    public final String component3() {
        return this.tokenType;
    }

    @NotNull
    public final ClientTokenResponse copy(@NotNull String accessToken, long expiresIn, @NotNull String tokenType) {
        Intrinsics.checkNotNullParameter((Object)accessToken, (String)"accessToken");
        Intrinsics.checkNotNullParameter((Object)tokenType, (String)"tokenType");
        return new ClientTokenResponse(accessToken, expiresIn, tokenType);
    }

    public static /* synthetic */ ClientTokenResponse copy$default(ClientTokenResponse clientTokenResponse, String string, long l, String string2, int n, Object object) {
        if ((n & 1) != 0) {
            string = clientTokenResponse.accessToken;
        }
        if ((n & 2) != 0) {
            l = clientTokenResponse.expiresIn;
        }
        if ((n & 4) != 0) {
            string2 = clientTokenResponse.tokenType;
        }
        return clientTokenResponse.copy(string, l, string2);
    }

    @NotNull
    public String toString() {
        return "ClientTokenResponse(accessToken=" + this.accessToken + ", expiresIn=" + this.expiresIn + ", tokenType=" + this.tokenType + ")";
    }

    public int hashCode() {
        int result = this.accessToken.hashCode();
        result = result * 31 + Long.hashCode(this.expiresIn);
        result = result * 31 + this.tokenType.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClientTokenResponse)) {
            return false;
        }
        ClientTokenResponse clientTokenResponse = (ClientTokenResponse)other;
        if (!Intrinsics.areEqual((Object)this.accessToken, (Object)clientTokenResponse.accessToken)) {
            return false;
        }
        if (this.expiresIn != clientTokenResponse.expiresIn) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.tokenType, (Object)clientTokenResponse.tokenType);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/headless/ClientTokenResponse$Companion;", "", "()V", "CONTENT_TYPE", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

