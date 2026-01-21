/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\f\u001a\u00020\rH\u00d6\u0001J\t\u0010\u000e\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u000f"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/model/FallbackOriginProperties;", "", "origin", "", "(Ljava/lang/String;)V", "getOrigin", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class FallbackOriginProperties {
    @NotNull
    private final String origin;

    public FallbackOriginProperties(@JsonProperty(value="origin") @NotNull String origin) {
        Intrinsics.checkNotNullParameter((Object)origin, (String)"origin");
        this.origin = origin;
    }

    public /* synthetic */ FallbackOriginProperties(String string, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            string = "";
        }
        this(string);
    }

    @NotNull
    public final String getOrigin() {
        return this.origin;
    }

    @NotNull
    public final String component1() {
        return this.origin;
    }

    @NotNull
    public final FallbackOriginProperties copy(@JsonProperty(value="origin") @NotNull String origin) {
        Intrinsics.checkNotNullParameter((Object)origin, (String)"origin");
        return new FallbackOriginProperties(origin);
    }

    public static /* synthetic */ FallbackOriginProperties copy$default(FallbackOriginProperties fallbackOriginProperties, String string, int n, Object object) {
        if ((n & 1) != 0) {
            string = fallbackOriginProperties.origin;
        }
        return fallbackOriginProperties.copy(string);
    }

    @NotNull
    public String toString() {
        return "FallbackOriginProperties(origin=" + this.origin + ")";
    }

    public int hashCode() {
        return this.origin.hashCode();
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FallbackOriginProperties)) {
            return false;
        }
        FallbackOriginProperties fallbackOriginProperties = (FallbackOriginProperties)other;
        return Intrinsics.areEqual((Object)this.origin, (Object)fallbackOriginProperties.origin);
    }

    public FallbackOriginProperties() {
        this(null, 1, null);
    }
}

