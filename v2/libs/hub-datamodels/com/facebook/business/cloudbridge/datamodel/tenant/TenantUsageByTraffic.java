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

import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0002\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\nH\u00c6\u0003J=\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nH\u00c6\u0001J\u0013\u0010\u001b\u001a\u00020\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001d\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u001e\u001a\u00020\u001fH\u00d6\u0001R\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\r\u00a8\u0006 "}, d2={"Lcom/facebook/business/cloudbridge/datamodel/tenant/TenantUsageByTraffic;", "", "totalPixelsWithTraffic", "", "totalEventsReceived", "", "publishError", "", "durationInHours", "lastUpdatedAt", "Ljava/util/Date;", "(IJZILjava/util/Date;)V", "getDurationInHours", "()I", "getLastUpdatedAt", "()Ljava/util/Date;", "getPublishError", "()Z", "getTotalEventsReceived", "()J", "getTotalPixelsWithTraffic", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "", "signals.cloudbridge.v2.libs.hub-datamodels.jar-java17"})
public final class TenantUsageByTraffic {
    private final int totalPixelsWithTraffic;
    private final long totalEventsReceived;
    private final boolean publishError;
    private final int durationInHours;
    @Nullable
    private final Date lastUpdatedAt;

    public TenantUsageByTraffic(int totalPixelsWithTraffic, long totalEventsReceived, boolean publishError, int durationInHours, @Nullable Date lastUpdatedAt) {
        this.totalPixelsWithTraffic = totalPixelsWithTraffic;
        this.totalEventsReceived = totalEventsReceived;
        this.publishError = publishError;
        this.durationInHours = durationInHours;
        this.lastUpdatedAt = lastUpdatedAt;
    }

    public /* synthetic */ TenantUsageByTraffic(int n, long l, boolean bl, int n2, Date date, int n3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n3 & 1) != 0) {
            n = 0;
        }
        if ((n3 & 2) != 0) {
            l = 0L;
        }
        if ((n3 & 4) != 0) {
            bl = false;
        }
        if ((n3 & 8) != 0) {
            n2 = 0;
        }
        if ((n3 & 0x10) != 0) {
            date = null;
        }
        this(n, l, bl, n2, date);
    }

    public final int getTotalPixelsWithTraffic() {
        return this.totalPixelsWithTraffic;
    }

    public final long getTotalEventsReceived() {
        return this.totalEventsReceived;
    }

    public final boolean getPublishError() {
        return this.publishError;
    }

    public final int getDurationInHours() {
        return this.durationInHours;
    }

    @Nullable
    public final Date getLastUpdatedAt() {
        return this.lastUpdatedAt;
    }

    public final int component1() {
        return this.totalPixelsWithTraffic;
    }

    public final long component2() {
        return this.totalEventsReceived;
    }

    public final boolean component3() {
        return this.publishError;
    }

    public final int component4() {
        return this.durationInHours;
    }

    @Nullable
    public final Date component5() {
        return this.lastUpdatedAt;
    }

    @NotNull
    public final TenantUsageByTraffic copy(int totalPixelsWithTraffic, long totalEventsReceived, boolean publishError, int durationInHours, @Nullable Date lastUpdatedAt) {
        return new TenantUsageByTraffic(totalPixelsWithTraffic, totalEventsReceived, publishError, durationInHours, lastUpdatedAt);
    }

    public static /* synthetic */ TenantUsageByTraffic copy$default(TenantUsageByTraffic tenantUsageByTraffic, int n, long l, boolean bl, int n2, Date date, int n3, Object object) {
        if ((n3 & 1) != 0) {
            n = tenantUsageByTraffic.totalPixelsWithTraffic;
        }
        if ((n3 & 2) != 0) {
            l = tenantUsageByTraffic.totalEventsReceived;
        }
        if ((n3 & 4) != 0) {
            bl = tenantUsageByTraffic.publishError;
        }
        if ((n3 & 8) != 0) {
            n2 = tenantUsageByTraffic.durationInHours;
        }
        if ((n3 & 0x10) != 0) {
            date = tenantUsageByTraffic.lastUpdatedAt;
        }
        return tenantUsageByTraffic.copy(n, l, bl, n2, date);
    }

    @NotNull
    public String toString() {
        return "TenantUsageByTraffic(totalPixelsWithTraffic=" + this.totalPixelsWithTraffic + ", totalEventsReceived=" + this.totalEventsReceived + ", publishError=" + this.publishError + ", durationInHours=" + this.durationInHours + ", lastUpdatedAt=" + this.lastUpdatedAt + ")";
    }

    public int hashCode() {
        int result = Integer.hashCode(this.totalPixelsWithTraffic);
        result = result * 31 + Long.hashCode(this.totalEventsReceived);
        result = result * 31 + Boolean.hashCode(this.publishError);
        result = result * 31 + Integer.hashCode(this.durationInHours);
        result = result * 31 + (this.lastUpdatedAt == null ? 0 : this.lastUpdatedAt.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TenantUsageByTraffic)) {
            return false;
        }
        TenantUsageByTraffic tenantUsageByTraffic = (TenantUsageByTraffic)other;
        if (this.totalPixelsWithTraffic != tenantUsageByTraffic.totalPixelsWithTraffic) {
            return false;
        }
        if (this.totalEventsReceived != tenantUsageByTraffic.totalEventsReceived) {
            return false;
        }
        if (this.publishError != tenantUsageByTraffic.publishError) {
            return false;
        }
        if (this.durationInHours != tenantUsageByTraffic.durationInHours) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.lastUpdatedAt, (Object)tenantUsageByTraffic.lastUpdatedAt);
    }

    public TenantUsageByTraffic() {
        this(0, 0L, false, 0, null, 31, null);
    }
}

