/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.data.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000b\u001a\u00020\fH\u00d6\u0001J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u000f"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/model/CloudflareCustomHostnameResponse;", "", "success", "", "(Z)V", "getSuccess", "()Z", "component1", "copy", "equals", "other", "hashCode", "", "toString", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class CloudflareCustomHostnameResponse {
    private final boolean success;

    public CloudflareCustomHostnameResponse(boolean success) {
        this.success = success;
    }

    public /* synthetic */ CloudflareCustomHostnameResponse(boolean bl, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            bl = false;
        }
        this(bl);
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public final boolean component1() {
        return this.success;
    }

    @NotNull
    public final CloudflareCustomHostnameResponse copy(boolean success) {
        return new CloudflareCustomHostnameResponse(success);
    }

    public static /* synthetic */ CloudflareCustomHostnameResponse copy$default(CloudflareCustomHostnameResponse cloudflareCustomHostnameResponse, boolean bl, int n, Object object) {
        if ((n & 1) != 0) {
            bl = cloudflareCustomHostnameResponse.success;
        }
        return cloudflareCustomHostnameResponse.copy(bl);
    }

    @NotNull
    public String toString() {
        return "CloudflareCustomHostnameResponse(success=" + this.success + ")";
    }

    public int hashCode() {
        return Boolean.hashCode(this.success);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CloudflareCustomHostnameResponse)) {
            return false;
        }
        CloudflareCustomHostnameResponse cloudflareCustomHostnameResponse = (CloudflareCustomHostnameResponse)other;
        return this.success == cloudflareCustomHostnameResponse.success;
    }

    public CloudflareCustomHostnameResponse() {
        this(false, 1, null);
    }
}

