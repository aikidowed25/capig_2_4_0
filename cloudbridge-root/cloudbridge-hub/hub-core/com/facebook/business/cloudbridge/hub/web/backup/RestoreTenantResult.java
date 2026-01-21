/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.data.portability.RestorePixelResult
 *  com.facebook.business.capig.data.portability.RestoreStatus
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.web.backup;

import com.facebook.business.capig.data.portability.RestorePixelResult;
import com.facebook.business.capig.data.portability.RestoreStatus;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0006\u0012\u000e\b\u0001\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u00a2\u0006\u0002\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0006H\u00c6\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u00c6\u0003J7\u0010\u0016\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00062\u000e\b\u0003\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u00c6\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001a\u001a\u00020\u001bH\u00d6\u0001J\t\u0010\u001c\u001a\u00020\u0003H\u00d6\u0001R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010\u00a8\u0006\u001d"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/backup/RestoreTenantResult;", "", "tenantId", "", "tenantName", "restoreStatus", "Lcom/facebook/business/capig/data/portability/RestoreStatus;", "restorePixelResults", "", "Lcom/facebook/business/capig/data/portability/RestorePixelResult;", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/capig/data/portability/RestoreStatus;Ljava/util/List;)V", "getRestorePixelResults", "()Ljava/util/List;", "getRestoreStatus", "()Lcom/facebook/business/capig/data/portability/RestoreStatus;", "getTenantId", "()Ljava/lang/String;", "getTenantName", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class RestoreTenantResult {
    @NotNull
    private final String tenantId;
    @NotNull
    private final String tenantName;
    @NotNull
    private final RestoreStatus restoreStatus;
    @NotNull
    private final List<RestorePixelResult> restorePixelResults;

    public RestoreTenantResult(@JsonProperty(value="tenantId") @NotNull String tenantId, @JsonProperty(value="tenantName") @NotNull String tenantName, @JsonProperty(value="restoreStatus") @NotNull RestoreStatus restoreStatus, @JsonProperty(value="restorePixelResults") @NotNull List<RestorePixelResult> restorePixelResults) {
        Intrinsics.checkNotNullParameter((Object)tenantId, (String)"tenantId");
        Intrinsics.checkNotNullParameter((Object)tenantName, (String)"tenantName");
        Intrinsics.checkNotNullParameter((Object)restoreStatus, (String)"restoreStatus");
        Intrinsics.checkNotNullParameter(restorePixelResults, (String)"restorePixelResults");
        this.tenantId = tenantId;
        this.tenantName = tenantName;
        this.restoreStatus = restoreStatus;
        this.restorePixelResults = restorePixelResults;
    }

    @NotNull
    public final String getTenantId() {
        return this.tenantId;
    }

    @NotNull
    public final String getTenantName() {
        return this.tenantName;
    }

    @NotNull
    public final RestoreStatus getRestoreStatus() {
        return this.restoreStatus;
    }

    @NotNull
    public final List<RestorePixelResult> getRestorePixelResults() {
        return this.restorePixelResults;
    }

    @NotNull
    public final String component1() {
        return this.tenantId;
    }

    @NotNull
    public final String component2() {
        return this.tenantName;
    }

    @NotNull
    public final RestoreStatus component3() {
        return this.restoreStatus;
    }

    @NotNull
    public final List<RestorePixelResult> component4() {
        return this.restorePixelResults;
    }

    @NotNull
    public final RestoreTenantResult copy(@JsonProperty(value="tenantId") @NotNull String tenantId, @JsonProperty(value="tenantName") @NotNull String tenantName, @JsonProperty(value="restoreStatus") @NotNull RestoreStatus restoreStatus, @JsonProperty(value="restorePixelResults") @NotNull List<RestorePixelResult> restorePixelResults) {
        Intrinsics.checkNotNullParameter((Object)tenantId, (String)"tenantId");
        Intrinsics.checkNotNullParameter((Object)tenantName, (String)"tenantName");
        Intrinsics.checkNotNullParameter((Object)restoreStatus, (String)"restoreStatus");
        Intrinsics.checkNotNullParameter(restorePixelResults, (String)"restorePixelResults");
        return new RestoreTenantResult(tenantId, tenantName, restoreStatus, restorePixelResults);
    }

    public static /* synthetic */ RestoreTenantResult copy$default(RestoreTenantResult restoreTenantResult, String string, String string2, RestoreStatus restoreStatus, List list, int n, Object object) {
        if ((n & 1) != 0) {
            string = restoreTenantResult.tenantId;
        }
        if ((n & 2) != 0) {
            string2 = restoreTenantResult.tenantName;
        }
        if ((n & 4) != 0) {
            restoreStatus = restoreTenantResult.restoreStatus;
        }
        if ((n & 8) != 0) {
            list = restoreTenantResult.restorePixelResults;
        }
        return restoreTenantResult.copy(string, string2, restoreStatus, list);
    }

    @NotNull
    public String toString() {
        return "RestoreTenantResult(tenantId=" + this.tenantId + ", tenantName=" + this.tenantName + ", restoreStatus=" + this.restoreStatus + ", restorePixelResults=" + this.restorePixelResults + ")";
    }

    public int hashCode() {
        int result2 = this.tenantId.hashCode();
        result2 = result2 * 31 + this.tenantName.hashCode();
        result2 = result2 * 31 + this.restoreStatus.hashCode();
        result2 = result2 * 31 + ((Object)this.restorePixelResults).hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RestoreTenantResult)) {
            return false;
        }
        RestoreTenantResult restoreTenantResult = (RestoreTenantResult)other;
        if (!Intrinsics.areEqual((Object)this.tenantId, (Object)restoreTenantResult.tenantId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.tenantName, (Object)restoreTenantResult.tenantName)) {
            return false;
        }
        if (this.restoreStatus != restoreTenantResult.restoreStatus) {
            return false;
        }
        return Intrinsics.areEqual(this.restorePixelResults, restoreTenantResult.restorePixelResults);
    }
}

