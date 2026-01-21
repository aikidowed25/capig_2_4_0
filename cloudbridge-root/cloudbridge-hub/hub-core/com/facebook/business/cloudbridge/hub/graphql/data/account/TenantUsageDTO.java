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
package com.facebook.business.cloudbridge.hub.graphql.data.account;

import com.facebook.business.cloudbridge.hub.graphql.data.account.TenantUsageByTrafficDTO;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0086\b\u0018\u00002\u00020\u0001B_\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u00a2\u0006\u0002\u0010\u000fJ\t\u0010\u001b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001c\u001a\u00020\u0003H\u00c6\u0003J\u0011\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u00c6\u0003J\t\u0010\u001e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010 \u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\fH\u00c6\u0003J\t\u0010\"\u001a\u00020\u000eH\u00c6\u0003Jc\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u000eH\u00c6\u0001J\u0013\u0010$\u001a\u00020\u000e2\b\u0010%\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010&\u001a\u00020\u0003H\u00d6\u0001J\t\u0010'\u001a\u00020\u0007H\u00d6\u0001R\u0011\u0010\r\u001a\u00020\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0010R\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\n\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016\u00a8\u0006("}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/account/TenantUsageDTO;", "", "totalPixels", "", "totalPipelines", "pixelIds", "", "", "totalActivePixels", "totalActivePipeline", "totalInactivePixels", "tenantUsageByTraffic", "Lcom/facebook/business/cloudbridge/hub/graphql/data/account/TenantUsageByTrafficDTO;", "isSubdomainSetup", "", "(IILjava/util/List;IIILcom/facebook/business/cloudbridge/hub/graphql/data/account/TenantUsageByTrafficDTO;Z)V", "()Z", "getPixelIds", "()Ljava/util/List;", "getTenantUsageByTraffic", "()Lcom/facebook/business/cloudbridge/hub/graphql/data/account/TenantUsageByTrafficDTO;", "getTotalActivePipeline", "()I", "getTotalActivePixels", "getTotalInactivePixels", "getTotalPipelines", "getTotalPixels", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class TenantUsageDTO {
    private final int totalPixels;
    private final int totalPipelines;
    @Nullable
    private final List<String> pixelIds;
    private final int totalActivePixels;
    private final int totalActivePipeline;
    private final int totalInactivePixels;
    @Nullable
    private final TenantUsageByTrafficDTO tenantUsageByTraffic;
    private final boolean isSubdomainSetup;

    public TenantUsageDTO(int totalPixels, int totalPipelines, @Nullable List<String> pixelIds, int totalActivePixels, int totalActivePipeline, int totalInactivePixels, @Nullable TenantUsageByTrafficDTO tenantUsageByTraffic, boolean isSubdomainSetup) {
        this.totalPixels = totalPixels;
        this.totalPipelines = totalPipelines;
        this.pixelIds = pixelIds;
        this.totalActivePixels = totalActivePixels;
        this.totalActivePipeline = totalActivePipeline;
        this.totalInactivePixels = totalInactivePixels;
        this.tenantUsageByTraffic = tenantUsageByTraffic;
        this.isSubdomainSetup = isSubdomainSetup;
    }

    public /* synthetic */ TenantUsageDTO(int n, int n2, List list, int n3, int n4, int n5, TenantUsageByTrafficDTO tenantUsageByTrafficDTO, boolean bl, int n6, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n6 & 1) != 0) {
            n = 0;
        }
        if ((n6 & 2) != 0) {
            n2 = 0;
        }
        if ((n6 & 4) != 0) {
            list = null;
        }
        if ((n6 & 8) != 0) {
            n3 = 0;
        }
        if ((n6 & 0x10) != 0) {
            n4 = 0;
        }
        if ((n6 & 0x20) != 0) {
            n5 = 0;
        }
        if ((n6 & 0x40) != 0) {
            tenantUsageByTrafficDTO = null;
        }
        if ((n6 & 0x80) != 0) {
            bl = false;
        }
        this(n, n2, list, n3, n4, n5, tenantUsageByTrafficDTO, bl);
    }

    public final int getTotalPixels() {
        return this.totalPixels;
    }

    public final int getTotalPipelines() {
        return this.totalPipelines;
    }

    @Nullable
    public final List<String> getPixelIds() {
        return this.pixelIds;
    }

    public final int getTotalActivePixels() {
        return this.totalActivePixels;
    }

    public final int getTotalActivePipeline() {
        return this.totalActivePipeline;
    }

    public final int getTotalInactivePixels() {
        return this.totalInactivePixels;
    }

    @Nullable
    public final TenantUsageByTrafficDTO getTenantUsageByTraffic() {
        return this.tenantUsageByTraffic;
    }

    public final boolean isSubdomainSetup() {
        return this.isSubdomainSetup;
    }

    public final int component1() {
        return this.totalPixels;
    }

    public final int component2() {
        return this.totalPipelines;
    }

    @Nullable
    public final List<String> component3() {
        return this.pixelIds;
    }

    public final int component4() {
        return this.totalActivePixels;
    }

    public final int component5() {
        return this.totalActivePipeline;
    }

    public final int component6() {
        return this.totalInactivePixels;
    }

    @Nullable
    public final TenantUsageByTrafficDTO component7() {
        return this.tenantUsageByTraffic;
    }

    public final boolean component8() {
        return this.isSubdomainSetup;
    }

    @NotNull
    public final TenantUsageDTO copy(int totalPixels, int totalPipelines, @Nullable List<String> pixelIds, int totalActivePixels, int totalActivePipeline, int totalInactivePixels, @Nullable TenantUsageByTrafficDTO tenantUsageByTraffic, boolean isSubdomainSetup) {
        return new TenantUsageDTO(totalPixels, totalPipelines, pixelIds, totalActivePixels, totalActivePipeline, totalInactivePixels, tenantUsageByTraffic, isSubdomainSetup);
    }

    public static /* synthetic */ TenantUsageDTO copy$default(TenantUsageDTO tenantUsageDTO, int n, int n2, List list, int n3, int n4, int n5, TenantUsageByTrafficDTO tenantUsageByTrafficDTO, boolean bl, int n6, Object object) {
        if ((n6 & 1) != 0) {
            n = tenantUsageDTO.totalPixels;
        }
        if ((n6 & 2) != 0) {
            n2 = tenantUsageDTO.totalPipelines;
        }
        if ((n6 & 4) != 0) {
            list = tenantUsageDTO.pixelIds;
        }
        if ((n6 & 8) != 0) {
            n3 = tenantUsageDTO.totalActivePixels;
        }
        if ((n6 & 0x10) != 0) {
            n4 = tenantUsageDTO.totalActivePipeline;
        }
        if ((n6 & 0x20) != 0) {
            n5 = tenantUsageDTO.totalInactivePixels;
        }
        if ((n6 & 0x40) != 0) {
            tenantUsageByTrafficDTO = tenantUsageDTO.tenantUsageByTraffic;
        }
        if ((n6 & 0x80) != 0) {
            bl = tenantUsageDTO.isSubdomainSetup;
        }
        return tenantUsageDTO.copy(n, n2, list, n3, n4, n5, tenantUsageByTrafficDTO, bl);
    }

    @NotNull
    public String toString() {
        return "TenantUsageDTO(totalPixels=" + this.totalPixels + ", totalPipelines=" + this.totalPipelines + ", pixelIds=" + this.pixelIds + ", totalActivePixels=" + this.totalActivePixels + ", totalActivePipeline=" + this.totalActivePipeline + ", totalInactivePixels=" + this.totalInactivePixels + ", tenantUsageByTraffic=" + this.tenantUsageByTraffic + ", isSubdomainSetup=" + this.isSubdomainSetup + ")";
    }

    public int hashCode() {
        int result2 = Integer.hashCode(this.totalPixels);
        result2 = result2 * 31 + Integer.hashCode(this.totalPipelines);
        result2 = result2 * 31 + (this.pixelIds == null ? 0 : ((Object)this.pixelIds).hashCode());
        result2 = result2 * 31 + Integer.hashCode(this.totalActivePixels);
        result2 = result2 * 31 + Integer.hashCode(this.totalActivePipeline);
        result2 = result2 * 31 + Integer.hashCode(this.totalInactivePixels);
        result2 = result2 * 31 + (this.tenantUsageByTraffic == null ? 0 : this.tenantUsageByTraffic.hashCode());
        result2 = result2 * 31 + Boolean.hashCode(this.isSubdomainSetup);
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TenantUsageDTO)) {
            return false;
        }
        TenantUsageDTO tenantUsageDTO = (TenantUsageDTO)other;
        if (this.totalPixels != tenantUsageDTO.totalPixels) {
            return false;
        }
        if (this.totalPipelines != tenantUsageDTO.totalPipelines) {
            return false;
        }
        if (!Intrinsics.areEqual(this.pixelIds, tenantUsageDTO.pixelIds)) {
            return false;
        }
        if (this.totalActivePixels != tenantUsageDTO.totalActivePixels) {
            return false;
        }
        if (this.totalActivePipeline != tenantUsageDTO.totalActivePipeline) {
            return false;
        }
        if (this.totalInactivePixels != tenantUsageDTO.totalInactivePixels) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.tenantUsageByTraffic, (Object)tenantUsageDTO.tenantUsageByTraffic)) {
            return false;
        }
        return this.isSubdomainSetup == tenantUsageDTO.isSubdomainSetup;
    }

    public TenantUsageDTO() {
        this(0, 0, null, 0, 0, 0, null, false, 255, null);
    }
}

