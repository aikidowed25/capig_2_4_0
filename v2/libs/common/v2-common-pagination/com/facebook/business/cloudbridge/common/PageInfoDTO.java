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
package com.facebook.business.cloudbridge.common;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J5\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u00c6\u0001J\u0013\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001J\t\u0010\u0018\u001a\u00020\u0006H\u00d6\u0001R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n\u00a8\u0006\u0019"}, d2={"Lcom/facebook/business/cloudbridge/common/PageInfoDTO;", "", "hasPreviousPage", "", "hasNextPage", "startCursor", "", "endCursor", "(ZZLjava/lang/String;Ljava/lang/String;)V", "getEndCursor", "()Ljava/lang/String;", "getHasNextPage", "()Z", "getHasPreviousPage", "getStartCursor", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.common.v2-common-pagination.jar-java17"})
public final class PageInfoDTO {
    private final boolean hasPreviousPage;
    private final boolean hasNextPage;
    @Nullable
    private final String startCursor;
    @Nullable
    private final String endCursor;

    public PageInfoDTO(boolean hasPreviousPage, boolean hasNextPage, @Nullable String startCursor, @Nullable String endCursor) {
        this.hasPreviousPage = hasPreviousPage;
        this.hasNextPage = hasNextPage;
        this.startCursor = startCursor;
        this.endCursor = endCursor;
    }

    public /* synthetic */ PageInfoDTO(boolean bl, boolean bl2, String string, String string2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 4) != 0) {
            string = null;
        }
        if ((n & 8) != 0) {
            string2 = null;
        }
        this(bl, bl2, string, string2);
    }

    public final boolean getHasPreviousPage() {
        return this.hasPreviousPage;
    }

    public final boolean getHasNextPage() {
        return this.hasNextPage;
    }

    @Nullable
    public final String getStartCursor() {
        return this.startCursor;
    }

    @Nullable
    public final String getEndCursor() {
        return this.endCursor;
    }

    public final boolean component1() {
        return this.hasPreviousPage;
    }

    public final boolean component2() {
        return this.hasNextPage;
    }

    @Nullable
    public final String component3() {
        return this.startCursor;
    }

    @Nullable
    public final String component4() {
        return this.endCursor;
    }

    @NotNull
    public final PageInfoDTO copy(boolean hasPreviousPage, boolean hasNextPage, @Nullable String startCursor, @Nullable String endCursor) {
        return new PageInfoDTO(hasPreviousPage, hasNextPage, startCursor, endCursor);
    }

    public static /* synthetic */ PageInfoDTO copy$default(PageInfoDTO pageInfoDTO, boolean bl, boolean bl2, String string, String string2, int n, Object object) {
        if ((n & 1) != 0) {
            bl = pageInfoDTO.hasPreviousPage;
        }
        if ((n & 2) != 0) {
            bl2 = pageInfoDTO.hasNextPage;
        }
        if ((n & 4) != 0) {
            string = pageInfoDTO.startCursor;
        }
        if ((n & 8) != 0) {
            string2 = pageInfoDTO.endCursor;
        }
        return pageInfoDTO.copy(bl, bl2, string, string2);
    }

    @NotNull
    public String toString() {
        return "PageInfoDTO(hasPreviousPage=" + this.hasPreviousPage + ", hasNextPage=" + this.hasNextPage + ", startCursor=" + this.startCursor + ", endCursor=" + this.endCursor + ")";
    }

    public int hashCode() {
        int result = Boolean.hashCode(this.hasPreviousPage);
        result = result * 31 + Boolean.hashCode(this.hasNextPage);
        result = result * 31 + (this.startCursor == null ? 0 : this.startCursor.hashCode());
        result = result * 31 + (this.endCursor == null ? 0 : this.endCursor.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PageInfoDTO)) {
            return false;
        }
        PageInfoDTO pageInfoDTO = (PageInfoDTO)other;
        if (this.hasPreviousPage != pageInfoDTO.hasPreviousPage) {
            return false;
        }
        if (this.hasNextPage != pageInfoDTO.hasNextPage) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.startCursor, (Object)pageInfoDTO.startCursor)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.endCursor, (Object)pageInfoDTO.endCursor);
    }
}

