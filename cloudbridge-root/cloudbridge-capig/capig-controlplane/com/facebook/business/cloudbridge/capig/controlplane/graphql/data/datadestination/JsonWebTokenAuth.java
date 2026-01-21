/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.AuthMethod;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u00d6\u0003J\t\u0010\u0010\u001a\u00020\u0011H\u00d6\u0001J\t\u0010\u0012\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0013"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/JsonWebTokenAuth;", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/AuthMethod;", "serviceUserAccount", "", "privateKey", "(Ljava/lang/String;Ljava/lang/String;)V", "getPrivateKey", "()Ljava/lang/String;", "getServiceUserAccount", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class JsonWebTokenAuth
implements AuthMethod {
    @NotNull
    private final String serviceUserAccount;
    @NotNull
    private final String privateKey;

    public JsonWebTokenAuth(@NotNull String serviceUserAccount, @NotNull String privateKey) {
        Intrinsics.checkNotNullParameter((Object)serviceUserAccount, (String)"serviceUserAccount");
        Intrinsics.checkNotNullParameter((Object)privateKey, (String)"privateKey");
        this.serviceUserAccount = serviceUserAccount;
        this.privateKey = privateKey;
    }

    @NotNull
    public final String getServiceUserAccount() {
        return this.serviceUserAccount;
    }

    @NotNull
    public final String getPrivateKey() {
        return this.privateKey;
    }

    @NotNull
    public final String component1() {
        return this.serviceUserAccount;
    }

    @NotNull
    public final String component2() {
        return this.privateKey;
    }

    @NotNull
    public final JsonWebTokenAuth copy(@NotNull String serviceUserAccount, @NotNull String privateKey) {
        Intrinsics.checkNotNullParameter((Object)serviceUserAccount, (String)"serviceUserAccount");
        Intrinsics.checkNotNullParameter((Object)privateKey, (String)"privateKey");
        return new JsonWebTokenAuth(serviceUserAccount, privateKey);
    }

    public static /* synthetic */ JsonWebTokenAuth copy$default(JsonWebTokenAuth jsonWebTokenAuth, String string, String string2, int n, Object object) {
        if ((n & 1) != 0) {
            string = jsonWebTokenAuth.serviceUserAccount;
        }
        if ((n & 2) != 0) {
            string2 = jsonWebTokenAuth.privateKey;
        }
        return jsonWebTokenAuth.copy(string, string2);
    }

    @NotNull
    public String toString() {
        return "JsonWebTokenAuth(serviceUserAccount=" + this.serviceUserAccount + ", privateKey=" + this.privateKey + ")";
    }

    public int hashCode() {
        int result = this.serviceUserAccount.hashCode();
        result = result * 31 + this.privateKey.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JsonWebTokenAuth)) {
            return false;
        }
        JsonWebTokenAuth jsonWebTokenAuth = (JsonWebTokenAuth)other;
        if (!Intrinsics.areEqual((Object)this.serviceUserAccount, (Object)jsonWebTokenAuth.serviceUserAccount)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.privateKey, (Object)jsonWebTokenAuth.privateKey);
    }
}

