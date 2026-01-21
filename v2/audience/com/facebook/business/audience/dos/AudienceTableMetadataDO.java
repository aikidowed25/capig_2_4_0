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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J;\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001c\u001a\u00020\u0005H\u00d6\u0001J\t\u0010\u001d\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\b\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012\u00a8\u0006\u001e"}, d2={"Lcom/facebook/business/audience/dos/AudienceTableMetadataDO;", "", "name", "", "version", "", "lastModifiedOn", "Ljava/time/Instant;", "createdOn", "status", "(Ljava/lang/String;ILjava/time/Instant;Ljava/time/Instant;Ljava/lang/String;)V", "getCreatedOn", "()Ljava/time/Instant;", "getLastModifiedOn", "getName", "()Ljava/lang/String;", "getStatus", "getVersion", "()I", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "signals.cloudbridge.v2.audience.jar-java17"})
public final class AudienceTableMetadataDO {
    @NotNull
    private final String name;
    private final int version;
    @NotNull
    private final Instant lastModifiedOn;
    @NotNull
    private final Instant createdOn;
    @NotNull
    private final String status;

    public AudienceTableMetadataDO(@NotNull String name, int version, @NotNull Instant lastModifiedOn, @NotNull Instant createdOn, @NotNull String status) {
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)lastModifiedOn, (String)"lastModifiedOn");
        Intrinsics.checkNotNullParameter((Object)createdOn, (String)"createdOn");
        Intrinsics.checkNotNullParameter((Object)status, (String)"status");
        this.name = name;
        this.version = version;
        this.lastModifiedOn = lastModifiedOn;
        this.createdOn = createdOn;
        this.status = status;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final int getVersion() {
        return this.version;
    }

    @NotNull
    public final Instant getLastModifiedOn() {
        return this.lastModifiedOn;
    }

    @NotNull
    public final Instant getCreatedOn() {
        return this.createdOn;
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }

    @NotNull
    public final String component1() {
        return this.name;
    }

    public final int component2() {
        return this.version;
    }

    @NotNull
    public final Instant component3() {
        return this.lastModifiedOn;
    }

    @NotNull
    public final Instant component4() {
        return this.createdOn;
    }

    @NotNull
    public final String component5() {
        return this.status;
    }

    @NotNull
    public final AudienceTableMetadataDO copy(@NotNull String name, int version, @NotNull Instant lastModifiedOn, @NotNull Instant createdOn, @NotNull String status) {
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)lastModifiedOn, (String)"lastModifiedOn");
        Intrinsics.checkNotNullParameter((Object)createdOn, (String)"createdOn");
        Intrinsics.checkNotNullParameter((Object)status, (String)"status");
        return new AudienceTableMetadataDO(name, version, lastModifiedOn, createdOn, status);
    }

    public static /* synthetic */ AudienceTableMetadataDO copy$default(AudienceTableMetadataDO audienceTableMetadataDO, String string, int n, Instant instant, Instant instant2, String string2, int n2, Object object) {
        if ((n2 & 1) != 0) {
            string = audienceTableMetadataDO.name;
        }
        if ((n2 & 2) != 0) {
            n = audienceTableMetadataDO.version;
        }
        if ((n2 & 4) != 0) {
            instant = audienceTableMetadataDO.lastModifiedOn;
        }
        if ((n2 & 8) != 0) {
            instant2 = audienceTableMetadataDO.createdOn;
        }
        if ((n2 & 0x10) != 0) {
            string2 = audienceTableMetadataDO.status;
        }
        return audienceTableMetadataDO.copy(string, n, instant, instant2, string2);
    }

    @NotNull
    public String toString() {
        return "AudienceTableMetadataDO(name=" + this.name + ", version=" + this.version + ", lastModifiedOn=" + this.lastModifiedOn + ", createdOn=" + this.createdOn + ", status=" + this.status + ")";
    }

    public int hashCode() {
        int result = this.name.hashCode();
        result = result * 31 + Integer.hashCode(this.version);
        result = result * 31 + this.lastModifiedOn.hashCode();
        result = result * 31 + this.createdOn.hashCode();
        result = result * 31 + this.status.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AudienceTableMetadataDO)) {
            return false;
        }
        AudienceTableMetadataDO audienceTableMetadataDO = (AudienceTableMetadataDO)other;
        if (!Intrinsics.areEqual((Object)this.name, (Object)audienceTableMetadataDO.name)) {
            return false;
        }
        if (this.version != audienceTableMetadataDO.version) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.lastModifiedOn, (Object)audienceTableMetadataDO.lastModifiedOn)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.createdOn, (Object)audienceTableMetadataDO.createdOn)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.status, (Object)audienceTableMetadataDO.status);
    }
}

