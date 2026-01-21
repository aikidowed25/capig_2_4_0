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
package com.facebook.business.cloudbridge.cdn;

import com.facebook.business.cloudbridge.cdn.CDNInvalidationStatus;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/cdn/CDNInvalidationResult;", "", "cdnInvalidationStatus", "Lcom/facebook/business/cloudbridge/cdn/CDNInvalidationStatus;", "errorMessage", "", "(Lcom/facebook/business/cloudbridge/cdn/CDNInvalidationStatus;Ljava/lang/String;)V", "getCdnInvalidationStatus", "()Lcom/facebook/business/cloudbridge/cdn/CDNInvalidationStatus;", "getErrorMessage", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.services.cb-cdn-api.jar-java17"})
public final class CDNInvalidationResult {
    @NotNull
    private final CDNInvalidationStatus cdnInvalidationStatus;
    @NotNull
    private final String errorMessage;

    public CDNInvalidationResult(@NotNull CDNInvalidationStatus cdnInvalidationStatus, @NotNull String errorMessage) {
        Intrinsics.checkNotNullParameter((Object)((Object)cdnInvalidationStatus), (String)"cdnInvalidationStatus");
        Intrinsics.checkNotNullParameter((Object)errorMessage, (String)"errorMessage");
        this.cdnInvalidationStatus = cdnInvalidationStatus;
        this.errorMessage = errorMessage;
    }

    public /* synthetic */ CDNInvalidationResult(CDNInvalidationStatus cDNInvalidationStatus, String string, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 2) != 0) {
            string = "";
        }
        this(cDNInvalidationStatus, string);
    }

    @NotNull
    public final CDNInvalidationStatus getCdnInvalidationStatus() {
        return this.cdnInvalidationStatus;
    }

    @NotNull
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    @NotNull
    public final CDNInvalidationStatus component1() {
        return this.cdnInvalidationStatus;
    }

    @NotNull
    public final String component2() {
        return this.errorMessage;
    }

    @NotNull
    public final CDNInvalidationResult copy(@NotNull CDNInvalidationStatus cdnInvalidationStatus, @NotNull String errorMessage) {
        Intrinsics.checkNotNullParameter((Object)((Object)cdnInvalidationStatus), (String)"cdnInvalidationStatus");
        Intrinsics.checkNotNullParameter((Object)errorMessage, (String)"errorMessage");
        return new CDNInvalidationResult(cdnInvalidationStatus, errorMessage);
    }

    public static /* synthetic */ CDNInvalidationResult copy$default(CDNInvalidationResult cDNInvalidationResult, CDNInvalidationStatus cDNInvalidationStatus, String string, int n, Object object) {
        if ((n & 1) != 0) {
            cDNInvalidationStatus = cDNInvalidationResult.cdnInvalidationStatus;
        }
        if ((n & 2) != 0) {
            string = cDNInvalidationResult.errorMessage;
        }
        return cDNInvalidationResult.copy(cDNInvalidationStatus, string);
    }

    @NotNull
    public String toString() {
        return "CDNInvalidationResult(cdnInvalidationStatus=" + this.cdnInvalidationStatus + ", errorMessage=" + this.errorMessage + ")";
    }

    public int hashCode() {
        int result = this.cdnInvalidationStatus.hashCode();
        result = result * 31 + this.errorMessage.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CDNInvalidationResult)) {
            return false;
        }
        CDNInvalidationResult cDNInvalidationResult = (CDNInvalidationResult)other;
        if (this.cdnInvalidationStatus != cDNInvalidationResult.cdnInvalidationStatus) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.errorMessage, (Object)cDNInvalidationResult.errorMessage);
    }
}

