/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ApiKeyAuth$AddAuthTo
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.AuthMethod;
import com.facebook.business.cloudbridge.storage.config.dataobjects.ApiKeyAuth;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0006H\u00c6\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u00d6\u0003J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001J\t\u0010\u0017\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b\u00a8\u0006\u0018"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/ApiKeyAuth;", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/AuthMethod;", "name", "", "value", "addTo", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ApiKeyAuth$AddAuthTo;", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ApiKeyAuth$AddAuthTo;)V", "getAddTo", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ApiKeyAuth$AddAuthTo;", "getName", "()Ljava/lang/String;", "getValue", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class ApiKeyAuth
implements AuthMethod {
    @NotNull
    private final String name;
    @NotNull
    private final String value;
    @NotNull
    private final ApiKeyAuth.AddAuthTo addTo;

    public ApiKeyAuth(@NotNull String name, @NotNull String value, @NotNull ApiKeyAuth.AddAuthTo addTo) {
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)value, (String)"value");
        Intrinsics.checkNotNullParameter((Object)addTo, (String)"addTo");
        this.name = name;
        this.value = value;
        this.addTo = addTo;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    @NotNull
    public final ApiKeyAuth.AddAuthTo getAddTo() {
        return this.addTo;
    }

    @NotNull
    public final String component1() {
        return this.name;
    }

    @NotNull
    public final String component2() {
        return this.value;
    }

    @NotNull
    public final ApiKeyAuth.AddAuthTo component3() {
        return this.addTo;
    }

    @NotNull
    public final ApiKeyAuth copy(@NotNull String name, @NotNull String value, @NotNull ApiKeyAuth.AddAuthTo addTo) {
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)value, (String)"value");
        Intrinsics.checkNotNullParameter((Object)addTo, (String)"addTo");
        return new ApiKeyAuth(name, value, addTo);
    }

    public static /* synthetic */ ApiKeyAuth copy$default(ApiKeyAuth apiKeyAuth, String string, String string2, ApiKeyAuth.AddAuthTo addAuthTo, int n, Object object) {
        if ((n & 1) != 0) {
            string = apiKeyAuth.name;
        }
        if ((n & 2) != 0) {
            string2 = apiKeyAuth.value;
        }
        if ((n & 4) != 0) {
            addAuthTo = apiKeyAuth.addTo;
        }
        return apiKeyAuth.copy(string, string2, addAuthTo);
    }

    @NotNull
    public String toString() {
        return "ApiKeyAuth(name=" + this.name + ", value=" + this.value + ", addTo=" + this.addTo + ")";
    }

    public int hashCode() {
        int result = this.name.hashCode();
        result = result * 31 + this.value.hashCode();
        result = result * 31 + this.addTo.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApiKeyAuth)) {
            return false;
        }
        ApiKeyAuth apiKeyAuth = (ApiKeyAuth)other;
        if (!Intrinsics.areEqual((Object)this.name, (Object)apiKeyAuth.name)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.value, (Object)apiKeyAuth.value)) {
            return false;
        }
        return this.addTo == apiKeyAuth.addTo;
    }
}

