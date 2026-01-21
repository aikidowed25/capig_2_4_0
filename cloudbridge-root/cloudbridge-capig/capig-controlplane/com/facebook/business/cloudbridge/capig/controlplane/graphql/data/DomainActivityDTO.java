/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0006H\u00c6\u0003J1\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u00c6\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0017\u001a\u00020\u0006H\u00d6\u0001J\t\u0010\u0018\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r\u00a8\u0006\u0019"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/DomainActivityDTO;", "", "id", "", "domainName", "receivedCount", "", "publishedCount", "(Ljava/lang/String;Ljava/lang/String;II)V", "getDomainName", "()Ljava/lang/String;", "getId", "getPublishedCount", "()I", "getReceivedCount", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class DomainActivityDTO {
    @NotNull
    private final String id;
    @NotNull
    private final String domainName;
    private final int receivedCount;
    private final int publishedCount;

    public DomainActivityDTO(@NotNull String id, @NotNull String domainName, int receivedCount, int publishedCount) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)domainName, (String)"domainName");
        this.id = id;
        this.domainName = domainName;
        this.receivedCount = receivedCount;
        this.publishedCount = publishedCount;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getDomainName() {
        return this.domainName;
    }

    public final int getReceivedCount() {
        return this.receivedCount;
    }

    public final int getPublishedCount() {
        return this.publishedCount;
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final String component2() {
        return this.domainName;
    }

    public final int component3() {
        return this.receivedCount;
    }

    public final int component4() {
        return this.publishedCount;
    }

    @NotNull
    public final DomainActivityDTO copy(@NotNull String id, @NotNull String domainName, int receivedCount, int publishedCount) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)domainName, (String)"domainName");
        return new DomainActivityDTO(id, domainName, receivedCount, publishedCount);
    }

    public static /* synthetic */ DomainActivityDTO copy$default(DomainActivityDTO domainActivityDTO, String string, String string2, int n, int n2, int n3, Object object) {
        if ((n3 & 1) != 0) {
            string = domainActivityDTO.id;
        }
        if ((n3 & 2) != 0) {
            string2 = domainActivityDTO.domainName;
        }
        if ((n3 & 4) != 0) {
            n = domainActivityDTO.receivedCount;
        }
        if ((n3 & 8) != 0) {
            n2 = domainActivityDTO.publishedCount;
        }
        return domainActivityDTO.copy(string, string2, n, n2);
    }

    @NotNull
    public String toString() {
        return "DomainActivityDTO(id=" + this.id + ", domainName=" + this.domainName + ", receivedCount=" + this.receivedCount + ", publishedCount=" + this.publishedCount + ")";
    }

    public int hashCode() {
        int result = this.id.hashCode();
        result = result * 31 + this.domainName.hashCode();
        result = result * 31 + Integer.hashCode(this.receivedCount);
        result = result * 31 + Integer.hashCode(this.publishedCount);
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DomainActivityDTO)) {
            return false;
        }
        DomainActivityDTO domainActivityDTO = (DomainActivityDTO)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)domainActivityDTO.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.domainName, (Object)domainActivityDTO.domainName)) {
            return false;
        }
        if (this.receivedCount != domainActivityDTO.receivedCount) {
            return false;
        }
        return this.publishedCount == domainActivityDTO.publishedCount;
    }
}

