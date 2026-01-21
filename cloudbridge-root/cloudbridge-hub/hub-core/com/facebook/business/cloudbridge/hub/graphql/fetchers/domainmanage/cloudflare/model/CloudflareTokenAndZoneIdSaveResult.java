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
package com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/model/CloudflareTokenAndZoneIdSaveResult;", "", "status", "", "message", "(Ljava/lang/String;Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "getStatus", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class CloudflareTokenAndZoneIdSaveResult {
    @NotNull
    private final String status;
    @NotNull
    private final String message;

    public CloudflareTokenAndZoneIdSaveResult(@NotNull String status2, @NotNull String message) {
        Intrinsics.checkNotNullParameter((Object)status2, (String)"status");
        Intrinsics.checkNotNullParameter((Object)message, (String)"message");
        this.status = status2;
        this.message = message;
    }

    public /* synthetic */ CloudflareTokenAndZoneIdSaveResult(String string, String string2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            string = "";
        }
        if ((n & 2) != 0) {
            string2 = "";
        }
        this(string, string2);
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    public final String component1() {
        return this.status;
    }

    @NotNull
    public final String component2() {
        return this.message;
    }

    @NotNull
    public final CloudflareTokenAndZoneIdSaveResult copy(@NotNull String status2, @NotNull String message) {
        Intrinsics.checkNotNullParameter((Object)status2, (String)"status");
        Intrinsics.checkNotNullParameter((Object)message, (String)"message");
        return new CloudflareTokenAndZoneIdSaveResult(status2, message);
    }

    public static /* synthetic */ CloudflareTokenAndZoneIdSaveResult copy$default(CloudflareTokenAndZoneIdSaveResult cloudflareTokenAndZoneIdSaveResult, String string, String string2, int n, Object object) {
        if ((n & 1) != 0) {
            string = cloudflareTokenAndZoneIdSaveResult.status;
        }
        if ((n & 2) != 0) {
            string2 = cloudflareTokenAndZoneIdSaveResult.message;
        }
        return cloudflareTokenAndZoneIdSaveResult.copy(string, string2);
    }

    @NotNull
    public String toString() {
        return "CloudflareTokenAndZoneIdSaveResult(status=" + this.status + ", message=" + this.message + ")";
    }

    public int hashCode() {
        int result2 = this.status.hashCode();
        result2 = result2 * 31 + this.message.hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CloudflareTokenAndZoneIdSaveResult)) {
            return false;
        }
        CloudflareTokenAndZoneIdSaveResult cloudflareTokenAndZoneIdSaveResult = (CloudflareTokenAndZoneIdSaveResult)other;
        if (!Intrinsics.areEqual((Object)this.status, (Object)cloudflareTokenAndZoneIdSaveResult.status)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.message, (Object)cloudflareTokenAndZoneIdSaveResult.message);
    }

    public CloudflareTokenAndZoneIdSaveResult() {
        this(null, null, 3, null);
    }
}

