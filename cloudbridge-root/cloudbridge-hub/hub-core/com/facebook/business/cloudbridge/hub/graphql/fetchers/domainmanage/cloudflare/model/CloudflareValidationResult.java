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

import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.model.CloudflareValidationStatus;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/model/CloudflareValidationResult;", "", "status", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/model/CloudflareValidationStatus;", "message", "", "(Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/model/CloudflareValidationStatus;Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "getStatus", "()Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/model/CloudflareValidationStatus;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class CloudflareValidationResult {
    @NotNull
    private final CloudflareValidationStatus status;
    @NotNull
    private final String message;

    public CloudflareValidationResult(@NotNull CloudflareValidationStatus status2, @NotNull String message) {
        Intrinsics.checkNotNullParameter((Object)((Object)status2), (String)"status");
        Intrinsics.checkNotNullParameter((Object)message, (String)"message");
        this.status = status2;
        this.message = message;
    }

    public /* synthetic */ CloudflareValidationResult(CloudflareValidationStatus cloudflareValidationStatus, String string, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            cloudflareValidationStatus = CloudflareValidationStatus.SUCCESS;
        }
        if ((n & 2) != 0) {
            string = "";
        }
        this(cloudflareValidationStatus, string);
    }

    @NotNull
    public final CloudflareValidationStatus getStatus() {
        return this.status;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    public final CloudflareValidationStatus component1() {
        return this.status;
    }

    @NotNull
    public final String component2() {
        return this.message;
    }

    @NotNull
    public final CloudflareValidationResult copy(@NotNull CloudflareValidationStatus status2, @NotNull String message) {
        Intrinsics.checkNotNullParameter((Object)((Object)status2), (String)"status");
        Intrinsics.checkNotNullParameter((Object)message, (String)"message");
        return new CloudflareValidationResult(status2, message);
    }

    public static /* synthetic */ CloudflareValidationResult copy$default(CloudflareValidationResult cloudflareValidationResult, CloudflareValidationStatus cloudflareValidationStatus, String string, int n, Object object) {
        if ((n & 1) != 0) {
            cloudflareValidationStatus = cloudflareValidationResult.status;
        }
        if ((n & 2) != 0) {
            string = cloudflareValidationResult.message;
        }
        return cloudflareValidationResult.copy(cloudflareValidationStatus, string);
    }

    @NotNull
    public String toString() {
        return "CloudflareValidationResult(status=" + this.status + ", message=" + this.message + ")";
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
        if (!(other instanceof CloudflareValidationResult)) {
            return false;
        }
        CloudflareValidationResult cloudflareValidationResult = (CloudflareValidationResult)other;
        if (this.status != cloudflareValidationResult.status) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.message, (Object)cloudflareValidationResult.message);
    }

    public CloudflareValidationResult() {
        this(null, null, 3, null);
    }
}

