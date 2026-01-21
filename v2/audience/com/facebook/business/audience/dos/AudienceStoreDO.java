/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.audience.dos;

import java.time.Instant;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0002\u0010\fJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001b\u001a\u00020\bH\u00c6\u0003J\t\u0010\u001c\u001a\u00020\nH\u00c6\u0003J\t\u0010\u001d\u001a\u00020\nH\u00c6\u0003JQ\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u00c6\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\"\u001a\u00020#H\u00d6\u0001J\t\u0010$\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u000b\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010\u00a8\u0006%"}, d2={"Lcom/facebook/business/audience/dos/AudienceStoreDO;", "", "id", "", "tenantId", "destinationId", "name", "retention", "", "lastModifiedOn", "Ljava/time/Instant;", "createdOn", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/time/Instant;Ljava/time/Instant;)V", "getCreatedOn", "()Ljava/time/Instant;", "getDestinationId", "()Ljava/lang/String;", "getId", "getLastModifiedOn", "getName", "getRetention", "()J", "getTenantId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.audience.jar-java17"})
public final class AudienceStoreDO {
    @Nullable
    private final String id;
    @NotNull
    private final String tenantId;
    @NotNull
    private final String destinationId;
    @NotNull
    private final String name;
    private final long retention;
    @NotNull
    private final Instant lastModifiedOn;
    @NotNull
    private final Instant createdOn;

    public AudienceStoreDO(@Nullable String id, @NotNull String tenantId, @NotNull String destinationId, @NotNull String name, long retention, @NotNull Instant lastModifiedOn, @NotNull Instant createdOn) {
        Intrinsics.checkNotNullParameter((Object)tenantId, (String)"tenantId");
        Intrinsics.checkNotNullParameter((Object)destinationId, (String)"destinationId");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)lastModifiedOn, (String)"lastModifiedOn");
        Intrinsics.checkNotNullParameter((Object)createdOn, (String)"createdOn");
        this.id = id;
        this.tenantId = tenantId;
        this.destinationId = destinationId;
        this.name = name;
        this.retention = retention;
        this.lastModifiedOn = lastModifiedOn;
        this.createdOn = createdOn;
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getTenantId() {
        return this.tenantId;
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
    public final Instant getLastModifiedOn() {
        return this.lastModifiedOn;
    }

    @NotNull
    public final Instant getCreatedOn() {
        return this.createdOn;
    }

    @Nullable
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final String component2() {
        return this.tenantId;
    }

    @NotNull
    public final String component3() {
        return this.destinationId;
    }

    @NotNull
    public final String component4() {
        return this.name;
    }

    public final long component5() {
        return this.retention;
    }

    @NotNull
    public final Instant component6() {
        return this.lastModifiedOn;
    }

    @NotNull
    public final Instant component7() {
        return this.createdOn;
    }

    @NotNull
    public final AudienceStoreDO copy(@Nullable String id, @NotNull String tenantId, @NotNull String destinationId, @NotNull String name, long retention, @NotNull Instant lastModifiedOn, @NotNull Instant createdOn) {
        Intrinsics.checkNotNullParameter((Object)tenantId, (String)"tenantId");
        Intrinsics.checkNotNullParameter((Object)destinationId, (String)"destinationId");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)lastModifiedOn, (String)"lastModifiedOn");
        Intrinsics.checkNotNullParameter((Object)createdOn, (String)"createdOn");
        return new AudienceStoreDO(id, tenantId, destinationId, name, retention, lastModifiedOn, createdOn);
    }

    public static /* synthetic */ AudienceStoreDO copy$default(AudienceStoreDO audienceStoreDO, String string, String string2, String string3, String string4, long l, Instant instant, Instant instant2, int n, Object object) {
        if ((n & 1) != 0) {
            string = audienceStoreDO.id;
        }
        if ((n & 2) != 0) {
            string2 = audienceStoreDO.tenantId;
        }
        if ((n & 4) != 0) {
            string3 = audienceStoreDO.destinationId;
        }
        if ((n & 8) != 0) {
            string4 = audienceStoreDO.name;
        }
        if ((n & 0x10) != 0) {
            l = audienceStoreDO.retention;
        }
        if ((n & 0x20) != 0) {
            instant = audienceStoreDO.lastModifiedOn;
        }
        if ((n & 0x40) != 0) {
            instant2 = audienceStoreDO.createdOn;
        }
        return audienceStoreDO.copy(string, string2, string3, string4, l, instant, instant2);
    }

    @NotNull
    public String toString() {
        return "AudienceStoreDO(id=" + this.id + ", tenantId=" + this.tenantId + ", destinationId=" + this.destinationId + ", name=" + this.name + ", retention=" + this.retention + ", lastModifiedOn=" + this.lastModifiedOn + ", createdOn=" + this.createdOn + ")";
    }

    public int hashCode() {
        int result = this.id == null ? 0 : this.id.hashCode();
        result = result * 31 + this.tenantId.hashCode();
        result = result * 31 + this.destinationId.hashCode();
        result = result * 31 + this.name.hashCode();
        result = result * 31 + Long.hashCode(this.retention);
        result = result * 31 + this.lastModifiedOn.hashCode();
        result = result * 31 + this.createdOn.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AudienceStoreDO)) {
            return false;
        }
        AudienceStoreDO audienceStoreDO = (AudienceStoreDO)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)audienceStoreDO.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.tenantId, (Object)audienceStoreDO.tenantId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.destinationId, (Object)audienceStoreDO.destinationId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.name, (Object)audienceStoreDO.name)) {
            return false;
        }
        if (this.retention != audienceStoreDO.retention) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.lastModifiedOn, (Object)audienceStoreDO.lastModifiedOn)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.createdOn, (Object)audienceStoreDO.createdOn);
    }
}

