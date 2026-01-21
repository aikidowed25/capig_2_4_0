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
package com.facebook.business.cloudbridge.datamodel.tenant;

import com.facebook.business.cloudbridge.datamodel.tenant.TenantUsageByTraffic;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0086\b\u0018\u00002\u00020\u0001B_\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u00a2\u0006\u0002\u0010\u000fJ\t\u0010\u001b\u001a\u00020\u0003H\u00c6\u0003J\u0011\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u00c6\u0003J\t\u0010\u001d\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001e\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\nH\u00c6\u0003J\t\u0010 \u001a\u00020\u0003H\u00c6\u0003J\t\u0010!\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\"\u001a\u00020\u000eH\u00c6\u0003Jc\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u000eH\u00c6\u0001J\u0013\u0010$\u001a\u00020\u000e2\b\u0010%\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010&\u001a\u00020\u0003H\u00d6\u0001J\t\u0010'\u001a\u00020\u0006H\u00d6\u0001R\u0011\u0010\r\u001a\u00020\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0010R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\f\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016\u00a8\u0006("}, d2={"Lcom/facebook/business/cloudbridge/datamodel/tenant/TenantUsage;", "", "totalPixels", "", "pixelIds", "", "", "totalActivePixels", "totalInactivePixels", "tenantUsageByTraffic", "Lcom/facebook/business/cloudbridge/datamodel/tenant/TenantUsageByTraffic;", "totalActivePipelines", "totalPipelines", "isSubdomainSetup", "", "(ILjava/util/List;IILcom/facebook/business/cloudbridge/datamodel/tenant/TenantUsageByTraffic;IIZ)V", "()Z", "getPixelIds", "()Ljava/util/List;", "getTenantUsageByTraffic", "()Lcom/facebook/business/cloudbridge/datamodel/tenant/TenantUsageByTraffic;", "getTotalActivePipelines", "()I", "getTotalActivePixels", "getTotalInactivePixels", "getTotalPipelines", "getTotalPixels", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "signals.cloudbridge.v2.libs.hub-datamodels.jar-java17"})
public final class TenantUsage {
    private final int totalPixels;
    @Nullable
    private final List<String> pixelIds;
    private final int totalActivePixels;
    private final int totalInactivePixels;
    @Nullable
    private final TenantUsageByTraffic tenantUsageByTraffic;
    private final int totalActivePipelines;
    private final int totalPipelines;
    private final boolean isSubdomainSetup;

    public TenantUsage(int totalPixels, @Nullable List<String> pixelIds, int totalActivePixels, int totalInactivePixels, @Nullable TenantUsageByTraffic tenantUsageByTraffic, int totalActivePipelines, int totalPipelines, boolean isSubdomainSetup) {
        this.totalPixels = totalPixels;
        this.pixelIds = pixelIds;
        this.totalActivePixels = totalActivePixels;
        this.totalInactivePixels = totalInactivePixels;
        this.tenantUsageByTraffic = tenantUsageByTraffic;
        this.totalActivePipelines = totalActivePipelines;
        this.totalPipelines = totalPipelines;
        this.isSubdomainSetup = isSubdomainSetup;
    }

    public /* synthetic */ TenantUsage(int n, List list, int n2, int n3, TenantUsageByTraffic tenantUsageByTraffic, int n4, int n5, boolean bl, int n6, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n6 & 1) != 0) {
            n = 0;
        }
        if ((n6 & 2) != 0) {
            list = null;
        }
        if ((n6 & 4) != 0) {
            n2 = 0;
        }
        if ((n6 & 8) != 0) {
            n3 = 0;
        }
        if ((n6 & 0x10) != 0) {
            tenantUsageByTraffic = null;
        }
        if ((n6 & 0x20) != 0) {
            n4 = 0;
        }
        if ((n6 & 0x40) != 0) {
            n5 = 0;
        }
        if ((n6 & 0x80) != 0) {
            bl = false;
        }
        this(n, list, n2, n3, tenantUsageByTraffic, n4, n5, bl);
    }

    public final int getTotalPixels() {
        return this.totalPixels;
    }

    @Nullable
    public final List<String> getPixelIds() {
        return this.pixelIds;
    }

    public final int getTotalActivePixels() {
        return this.totalActivePixels;
    }

    public final int getTotalInactivePixels() {
        return this.totalInactivePixels;
    }

    @Nullable
    public final TenantUsageByTraffic getTenantUsageByTraffic() {
        return this.tenantUsageByTraffic;
    }

    public final int getTotalActivePipelines() {
        return this.totalActivePipelines;
    }

    public final int getTotalPipelines() {
        return this.totalPipelines;
    }

    public final boolean isSubdomainSetup() {
        return this.isSubdomainSetup;
    }

    public final int component1() {
        return this.totalPixels;
    }

    @Nullable
    public final List<String> component2() {
        return this.pixelIds;
    }

    public final int component3() {
        return this.totalActivePixels;
    }

    public final int component4() {
        return this.totalInactivePixels;
    }

    @Nullable
    public final TenantUsageByTraffic component5() {
        return this.tenantUsageByTraffic;
    }

    public final int component6() {
        return this.totalActivePipelines;
    }

    public final int component7() {
        return this.totalPipelines;
    }

    public final boolean component8() {
        return this.isSubdomainSetup;
    }

    @NotNull
    public final TenantUsage copy(int totalPixels, @Nullable List<String> pixelIds, int totalActivePixels, int totalInactivePixels, @Nullable TenantUsageByTraffic tenantUsageByTraffic, int totalActivePipelines, int totalPipelines, boolean isSubdomainSetup) {
        return new TenantUsage(totalPixels, pixelIds, totalActivePixels, totalInactivePixels, tenantUsageByTraffic, totalActivePipelines, totalPipelines, isSubdomainSetup);
    }

    public static /* synthetic */ TenantUsage copy$default(TenantUsage tenantUsage, int n, List list, int n2, int n3, TenantUsageByTraffic tenantUsageByTraffic, int n4, int n5, boolean bl, int n6, Object object) {
        if ((n6 & 1) != 0) {
            n = tenantUsage.totalPixels;
        }
        if ((n6 & 2) != 0) {
            list = tenantUsage.pixelIds;
        }
        if ((n6 & 4) != 0) {
            n2 = tenantUsage.totalActivePixels;
        }
        if ((n6 & 8) != 0) {
            n3 = tenantUsage.totalInactivePixels;
        }
        if ((n6 & 0x10) != 0) {
            tenantUsageByTraffic = tenantUsage.tenantUsageByTraffic;
        }
        if ((n6 & 0x20) != 0) {
            n4 = tenantUsage.totalActivePipelines;
        }
        if ((n6 & 0x40) != 0) {
            n5 = tenantUsage.totalPipelines;
        }
        if ((n6 & 0x80) != 0) {
            bl = tenantUsage.isSubdomainSetup;
        }
        return tenantUsage.copy(n, list, n2, n3, tenantUsageByTraffic, n4, n5, bl);
    }

    @NotNull
    public String toString() {
        return "TenantUsage(totalPixels=" + this.totalPixels + ", pixelIds=" + this.pixelIds + ", totalActivePixels=" + this.totalActivePixels + ", totalInactivePixels=" + this.totalInactivePixels + ", tenantUsageByTraffic=" + this.tenantUsageByTraffic + ", totalActivePipelines=" + this.totalActivePipelines + ", totalPipelines=" + this.totalPipelines + ", isSubdomainSetup=" + this.isSubdomainSetup + ")";
    }

    public int hashCode() {
        int result = Integer.hashCode(this.totalPixels);
        result = result * 31 + (this.pixelIds == null ? 0 : ((Object)this.pixelIds).hashCode());
        result = result * 31 + Integer.hashCode(this.totalActivePixels);
        result = result * 31 + Integer.hashCode(this.totalInactivePixels);
        result = result * 31 + (this.tenantUsageByTraffic == null ? 0 : this.tenantUsageByTraffic.hashCode());
        result = result * 31 + Integer.hashCode(this.totalActivePipelines);
        result = result * 31 + Integer.hashCode(this.totalPipelines);
        result = result * 31 + Boolean.hashCode(this.isSubdomainSetup);
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TenantUsage)) {
            return false;
        }
        TenantUsage tenantUsage = (TenantUsage)other;
        if (this.totalPixels != tenantUsage.totalPixels) {
            return false;
        }
        if (!Intrinsics.areEqual(this.pixelIds, tenantUsage.pixelIds)) {
            return false;
        }
        if (this.totalActivePixels != tenantUsage.totalActivePixels) {
            return false;
        }
        if (this.totalInactivePixels != tenantUsage.totalInactivePixels) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.tenantUsageByTraffic, (Object)tenantUsage.tenantUsageByTraffic)) {
            return false;
        }
        if (this.totalActivePipelines != tenantUsage.totalActivePipelines) {
            return false;
        }
        if (this.totalPipelines != tenantUsage.totalPipelines) {
            return false;
        }
        return this.isSubdomainSetup == tenantUsage.isSubdomainSetup;
    }

    public TenantUsage() {
        this(0, null, 0, 0, null, 0, 0, false, 255, null);
    }
}

