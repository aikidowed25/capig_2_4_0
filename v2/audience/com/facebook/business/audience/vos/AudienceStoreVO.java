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
package com.facebook.business.audience.vos;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J;\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001a\u001a\u00020\u001bH\u00d6\u0001J\t\u0010\u001c\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b\u00a8\u0006\u001d"}, d2={"Lcom/facebook/business/audience/vos/AudienceStoreVO;", "", "id", "", "destinationId", "name", "retention", "", "tenantId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;)V", "getDestinationId", "()Ljava/lang/String;", "getId", "getName", "getRetention", "()J", "getTenantId", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.audience.jar-java17"})
public final class AudienceStoreVO {
    @NotNull
    private final String id;
    @NotNull
    private final String destinationId;
    @NotNull
    private final String name;
    private final long retention;
    @NotNull
    private final String tenantId;

    public AudienceStoreVO(@NotNull String id, @NotNull String destinationId, @NotNull String name, long retention, @NotNull String tenantId) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)destinationId, (String)"destinationId");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)tenantId, (String)"tenantId");
        this.id = id;
        this.destinationId = destinationId;
        this.name = name;
        this.retention = retention;
        this.tenantId = tenantId;
    }

    public /* synthetic */ AudienceStoreVO(String string, String string2, String string3, long l, String string4, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 0x10) != 0) {
            string4 = "";
        }
        this(string, string2, string3, l, string4);
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getDestinationId() {
        return this.destinationId;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final long getRetention() {
        return this.retention;
    }

    @NotNull
    public final String getTenantId() {
        return this.tenantId;
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final String component2() {
        return this.destinationId;
    }

    @NotNull
    public final String component3() {
        return this.name;
    }

    public final long component4() {
        return this.retention;
    }

    @NotNull
    public final String component5() {
        return this.tenantId;
    }

    @NotNull
    public final AudienceStoreVO copy(@NotNull String id, @NotNull String destinationId, @NotNull String name, long retention, @NotNull String tenantId) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)destinationId, (String)"destinationId");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)tenantId, (String)"tenantId");
        return new AudienceStoreVO(id, destinationId, name, retention, tenantId);
    }

    public static /* synthetic */ AudienceStoreVO copy$default(AudienceStoreVO audienceStoreVO, String string, String string2, String string3, long l, String string4, int n, Object object) {
        if ((n & 1) != 0) {
            string = audienceStoreVO.id;
        }
        if ((n & 2) != 0) {
            string2 = audienceStoreVO.destinationId;
        }
        if ((n & 4) != 0) {
            string3 = audienceStoreVO.name;
        }
        if ((n & 8) != 0) {
            l = audienceStoreVO.retention;
        }
        if ((n & 0x10) != 0) {
            string4 = audienceStoreVO.tenantId;
        }
        return audienceStoreVO.copy(string, string2, string3, l, string4);
    }

    @NotNull
    public String toString() {
        return "AudienceStoreVO(id=" + this.id + ", destinationId=" + this.destinationId + ", name=" + this.name + ", retention=" + this.retention + ", tenantId=" + this.tenantId + ")";
    }

    public int hashCode() {
        int result = this.id.hashCode();
        result = result * 31 + this.destinationId.hashCode();
        result = result * 31 + this.name.hashCode();
        result = result * 31 + Long.hashCode(this.retention);
        result = result * 31 + this.tenantId.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AudienceStoreVO)) {
            return false;
        }
        AudienceStoreVO audienceStoreVO = (AudienceStoreVO)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)audienceStoreVO.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.destinationId, (Object)audienceStoreVO.destinationId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.name, (Object)audienceStoreVO.name)) {
            return false;
        }
        if (this.retention != audienceStoreVO.retention) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.tenantId, (Object)audienceStoreVO.tenantId);
    }
}

