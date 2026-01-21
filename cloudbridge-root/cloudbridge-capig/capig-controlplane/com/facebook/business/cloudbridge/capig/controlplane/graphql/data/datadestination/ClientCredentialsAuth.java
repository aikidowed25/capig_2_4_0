/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.HttpMethod
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.AuthMethod;
import com.facebook.business.cloudbridge.storage.config.dataobjects.HttpMethod;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J1\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u00d6\u0003J\t\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001J\t\u0010\u001a\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u001b"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/ClientCredentialsAuth;", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/AuthMethod;", "authEndpoint", "", "httpMethod", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/HttpMethod;", "clientId", "clientSecret", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/HttpMethod;Ljava/lang/String;Ljava/lang/String;)V", "getAuthEndpoint", "()Ljava/lang/String;", "getClientId", "getClientSecret", "getHttpMethod", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/HttpMethod;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class ClientCredentialsAuth
implements AuthMethod {
    @NotNull
    private final String authEndpoint;
    @NotNull
    private final HttpMethod httpMethod;
    @NotNull
    private final String clientId;
    @NotNull
    private final String clientSecret;

    public ClientCredentialsAuth(@NotNull String authEndpoint, @NotNull HttpMethod httpMethod, @NotNull String clientId, @NotNull String clientSecret) {
        Intrinsics.checkNotNullParameter((Object)authEndpoint, (String)"authEndpoint");
        Intrinsics.checkNotNullParameter((Object)httpMethod, (String)"httpMethod");
        Intrinsics.checkNotNullParameter((Object)clientId, (String)"clientId");
        Intrinsics.checkNotNullParameter((Object)clientSecret, (String)"clientSecret");
        this.authEndpoint = authEndpoint;
        this.httpMethod = httpMethod;
        this.clientId = clientId;
        this.clientSecret = clientSecret;
    }

    @NotNull
    public final String getAuthEndpoint() {
        return this.authEndpoint;
    }

    @NotNull
    public final HttpMethod getHttpMethod() {
        return this.httpMethod;
    }

    @NotNull
    public final String getClientId() {
        return this.clientId;
    }

    @NotNull
    public final String getClientSecret() {
        return this.clientSecret;
    }

    @NotNull
    public final String component1() {
        return this.authEndpoint;
    }

    @NotNull
    public final HttpMethod component2() {
        return this.httpMethod;
    }

    @NotNull
    public final String component3() {
        return this.clientId;
    }

    @NotNull
    public final String component4() {
        return this.clientSecret;
    }

    @NotNull
    public final ClientCredentialsAuth copy(@NotNull String authEndpoint, @NotNull HttpMethod httpMethod, @NotNull String clientId, @NotNull String clientSecret) {
        Intrinsics.checkNotNullParameter((Object)authEndpoint, (String)"authEndpoint");
        Intrinsics.checkNotNullParameter((Object)httpMethod, (String)"httpMethod");
        Intrinsics.checkNotNullParameter((Object)clientId, (String)"clientId");
        Intrinsics.checkNotNullParameter((Object)clientSecret, (String)"clientSecret");
        return new ClientCredentialsAuth(authEndpoint, httpMethod, clientId, clientSecret);
    }

    public static /* synthetic */ ClientCredentialsAuth copy$default(ClientCredentialsAuth clientCredentialsAuth, String string, HttpMethod httpMethod, String string2, String string3, int n, Object object) {
        if ((n & 1) != 0) {
            string = clientCredentialsAuth.authEndpoint;
        }
        if ((n & 2) != 0) {
            httpMethod = clientCredentialsAuth.httpMethod;
        }
        if ((n & 4) != 0) {
            string2 = clientCredentialsAuth.clientId;
        }
        if ((n & 8) != 0) {
            string3 = clientCredentialsAuth.clientSecret;
        }
        return clientCredentialsAuth.copy(string, httpMethod, string2, string3);
    }

    @NotNull
    public String toString() {
        return "ClientCredentialsAuth(authEndpoint=" + this.authEndpoint + ", httpMethod=" + this.httpMethod + ", clientId=" + this.clientId + ", clientSecret=" + this.clientSecret + ")";
    }

    public int hashCode() {
        int result = this.authEndpoint.hashCode();
        result = result * 31 + this.httpMethod.hashCode();
        result = result * 31 + this.clientId.hashCode();
        result = result * 31 + this.clientSecret.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClientCredentialsAuth)) {
            return false;
        }
        ClientCredentialsAuth clientCredentialsAuth = (ClientCredentialsAuth)other;
        if (!Intrinsics.areEqual((Object)this.authEndpoint, (Object)clientCredentialsAuth.authEndpoint)) {
            return false;
        }
        if (this.httpMethod != clientCredentialsAuth.httpMethod) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.clientId, (Object)clientCredentialsAuth.clientId)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.clientSecret, (Object)clientCredentialsAuth.clientSecret);
    }
}

