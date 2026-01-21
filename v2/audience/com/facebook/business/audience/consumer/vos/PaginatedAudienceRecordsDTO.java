/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.audience.consumer.vos;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/audience/consumer/vos/PaginatedAudienceRecordsDTO;", "", "records", "", "nextPageToken", "(Ljava/lang/String;Ljava/lang/String;)V", "getNextPageToken", "()Ljava/lang/String;", "getRecords", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.audience.jar-java17"})
public final class PaginatedAudienceRecordsDTO {
    @NotNull
    private final String records;
    @Nullable
    private final String nextPageToken;

    public PaginatedAudienceRecordsDTO(@NotNull String records, @Nullable String nextPageToken) {
        Intrinsics.checkNotNullParameter((Object)records, (String)"records");
        this.records = records;
        this.nextPageToken = nextPageToken;
    }

    @NotNull
    public final String getRecords() {
        return this.records;
    }

    @Nullable
    public final String getNextPageToken() {
        return this.nextPageToken;
    }

    @NotNull
    public final String component1() {
        return this.records;
    }

    @Nullable
    public final String component2() {
        return this.nextPageToken;
    }

    @NotNull
    public final PaginatedAudienceRecordsDTO copy(@NotNull String records, @Nullable String nextPageToken) {
        Intrinsics.checkNotNullParameter((Object)records, (String)"records");
        return new PaginatedAudienceRecordsDTO(records, nextPageToken);
    }

    public static /* synthetic */ PaginatedAudienceRecordsDTO copy$default(PaginatedAudienceRecordsDTO paginatedAudienceRecordsDTO, String string, String string2, int n, Object object) {
        if ((n & 1) != 0) {
            string = paginatedAudienceRecordsDTO.records;
        }
        if ((n & 2) != 0) {
            string2 = paginatedAudienceRecordsDTO.nextPageToken;
        }
        return paginatedAudienceRecordsDTO.copy(string, string2);
    }

    @NotNull
    public String toString() {
        return "PaginatedAudienceRecordsDTO(records=" + this.records + ", nextPageToken=" + this.nextPageToken + ")";
    }

    public int hashCode() {
        int result = this.records.hashCode();
        result = result * 31 + (this.nextPageToken == null ? 0 : this.nextPageToken.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaginatedAudienceRecordsDTO)) {
            return false;
        }
        PaginatedAudienceRecordsDTO paginatedAudienceRecordsDTO = (PaginatedAudienceRecordsDTO)other;
        if (!Intrinsics.areEqual((Object)this.records, (Object)paginatedAudienceRecordsDTO.records)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.nextPageToken, (Object)paginatedAudienceRecordsDTO.nextPageToken);
    }
}

