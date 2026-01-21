/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.web.onboardMetaPixel;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/web/onboardMetaPixel/TenantIdAndAccessToken;", "", "tenantId", "", "accessToken", "(Ljava/lang/String;Ljava/lang/String;)V", "getAccessToken", "()Ljava/lang/String;", "getTenantId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class TenantIdAndAccessToken {
    @NotNull
    private final String tenantId;
    @NotNull
    private final String accessToken;

    public TenantIdAndAccessToken(@NotNull String tenantId, @NotNull String accessToken) {
        Intrinsics.checkNotNullParameter((Object)tenantId, (String)"tenantId");
        Intrinsics.checkNotNullParameter((Object)accessToken, (String)"accessToken");
        this.tenantId = tenantId;
        this.accessToken = accessToken;
    }

    @NotNull
    public final String getTenantId() {
        return this.tenantId;
    }

    @NotNull
    public final String getAccessToken() {
        return this.accessToken;
    }

    @NotNull
    public final String component1() {
        return this.tenantId;
    }

    @NotNull
    public final String component2() {
        return this.accessToken;
    }

    @NotNull
    public final TenantIdAndAccessToken copy(@NotNull String tenantId, @NotNull String accessToken) {
        Intrinsics.checkNotNullParameter((Object)tenantId, (String)"tenantId");
        Intrinsics.checkNotNullParameter((Object)accessToken, (String)"accessToken");
        return new TenantIdAndAccessToken(tenantId, accessToken);
    }

    public static /* synthetic */ TenantIdAndAccessToken copy$default(TenantIdAndAccessToken tenantIdAndAccessToken, String string, String string2, int n, Object object) {
        if ((n & 1) != 0) {
            string = tenantIdAndAccessToken.tenantId;
        }
        if ((n & 2) != 0) {
            string2 = tenantIdAndAccessToken.accessToken;
        }
        return tenantIdAndAccessToken.copy(string, string2);
    }

    @NotNull
    public String toString() {
        return "TenantIdAndAccessToken(tenantId=" + this.tenantId + ", accessToken=" + this.accessToken + ")";
    }

    public int hashCode() {
        int result = this.tenantId.hashCode();
        result = result * 31 + this.accessToken.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TenantIdAndAccessToken)) {
            return false;
        }
        TenantIdAndAccessToken tenantIdAndAccessToken = (TenantIdAndAccessToken)other;
        if (!Intrinsics.areEqual((Object)this.tenantId, (Object)tenantIdAndAccessToken.tenantId)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.accessToken, (Object)tenantIdAndAccessToken.accessToken);
    }
}

