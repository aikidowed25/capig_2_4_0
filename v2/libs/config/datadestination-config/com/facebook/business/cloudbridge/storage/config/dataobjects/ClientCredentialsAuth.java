/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0019\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0013"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ClientCredentialsAuth;", "", "authEndpoint", "", "httpMethod", "(Ljava/lang/String;Ljava/lang/String;)V", "getAuthEndpoint", "()Ljava/lang/String;", "getHttpMethod", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "signals.cloudbridge.v2.libs.config.datadestination-config.jar-java17"})
public final class ClientCredentialsAuth {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final String authEndpoint;
    @NotNull
    private final String httpMethod;

    public ClientCredentialsAuth(@JsonProperty(value="AUTH_ENDPOINT") @NotNull String authEndpoint, @JsonProperty(value="HTTP_METHOD") @NotNull String httpMethod) {
        Intrinsics.checkNotNullParameter((Object)authEndpoint, (String)"authEndpoint");
        Intrinsics.checkNotNullParameter((Object)httpMethod, (String)"httpMethod");
        this.authEndpoint = authEndpoint;
        this.httpMethod = httpMethod;
    }

    @NotNull
    public final String getAuthEndpoint() {
        return this.authEndpoint;
    }

    @NotNull
    public final String getHttpMethod() {
        return this.httpMethod;
    }

    @NotNull
    public final String component1() {
        return this.authEndpoint;
    }

    @NotNull
    public final String component2() {
        return this.httpMethod;
    }

    @NotNull
    public final ClientCredentialsAuth copy(@JsonProperty(value="AUTH_ENDPOINT") @NotNull String authEndpoint, @JsonProperty(value="HTTP_METHOD") @NotNull String httpMethod) {
        Intrinsics.checkNotNullParameter((Object)authEndpoint, (String)"authEndpoint");
        Intrinsics.checkNotNullParameter((Object)httpMethod, (String)"httpMethod");
        return new ClientCredentialsAuth(authEndpoint, httpMethod);
    }

    public static /* synthetic */ ClientCredentialsAuth copy$default(ClientCredentialsAuth clientCredentialsAuth, String string, String string2, int n, Object object) {
        if ((n & 1) != 0) {
            string = clientCredentialsAuth.authEndpoint;
        }
        if ((n & 2) != 0) {
            string2 = clientCredentialsAuth.httpMethod;
        }
        return clientCredentialsAuth.copy(string, string2);
    }

    @NotNull
    public String toString() {
        return "ClientCredentialsAuth(authEndpoint=" + this.authEndpoint + ", httpMethod=" + this.httpMethod + ")";
    }

    public int hashCode() {
        int result = this.authEndpoint.hashCode();
        result = result * 31 + this.httpMethod.hashCode();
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
        return Intrinsics.areEqual((Object)this.httpMethod, (Object)clientCredentialsAuth.httpMethod);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ClientCredentialsAuth$Companion;", "", "()V", "getKey", "", "signals.cloudbridge.v2.libs.config.datadestination-config.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final String getKey() {
            return "CLIENT_CREDENTIALS_AUTH_CONFIG";
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

