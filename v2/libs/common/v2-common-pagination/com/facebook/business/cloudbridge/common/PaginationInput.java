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

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\bJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\rJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\rJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J>\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0019\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u001a\u001a\u00020\u0005H\u00d6\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u000f\u0010\r\u00a8\u0006\u001c"}, d2={"Lcom/facebook/business/cloudbridge/common/PaginationInput;", "", "first", "", "after", "", "last", "before", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "getAfter", "()Ljava/lang/String;", "getBefore", "getFirst", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getLast", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lcom/facebook/business/cloudbridge/common/PaginationInput;", "equals", "", "other", "hashCode", "toString", "Companion", "signals.cloudbridge.v2.libs.common.v2-common-pagination.jar-java17"})
public final class PaginationInput {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @Nullable
    private final Integer first;
    @Nullable
    private final String after;
    @Nullable
    private final Integer last;
    @Nullable
    private final String before;

    public PaginationInput(@Nullable Integer first, @Nullable String after, @Nullable Integer last, @Nullable String before) {
        this.first = first;
        this.after = after;
        this.last = last;
        this.before = before;
    }

    @Nullable
    public final Integer getFirst() {
        return this.first;
    }

    @Nullable
    public final String getAfter() {
        return this.after;
    }

    @Nullable
    public final Integer getLast() {
        return this.last;
    }

    @Nullable
    public final String getBefore() {
        return this.before;
    }

    @Nullable
    public final Integer component1() {
        return this.first;
    }

    @Nullable
    public final String component2() {
        return this.after;
    }

    @Nullable
    public final Integer component3() {
        return this.last;
    }

    @Nullable
    public final String component4() {
        return this.before;
    }

    @NotNull
    public final PaginationInput copy(@Nullable Integer first, @Nullable String after, @Nullable Integer last, @Nullable String before) {
        return new PaginationInput(first, after, last, before);
    }

    public static /* synthetic */ PaginationInput copy$default(PaginationInput paginationInput, Integer n, String string, Integer n2, String string2, int n3, Object object) {
        if ((n3 & 1) != 0) {
            n = paginationInput.first;
        }
        if ((n3 & 2) != 0) {
            string = paginationInput.after;
        }
        if ((n3 & 4) != 0) {
            n2 = paginationInput.last;
        }
        if ((n3 & 8) != 0) {
            string2 = paginationInput.before;
        }
        return paginationInput.copy(n, string, n2, string2);
    }

    @NotNull
    public String toString() {
        return "PaginationInput(first=" + this.first + ", after=" + this.after + ", last=" + this.last + ", before=" + this.before + ")";
    }

    public int hashCode() {
        int result = this.first == null ? 0 : ((Object)this.first).hashCode();
        result = result * 31 + (this.after == null ? 0 : this.after.hashCode());
        result = result * 31 + (this.last == null ? 0 : ((Object)this.last).hashCode());
        result = result * 31 + (this.before == null ? 0 : this.before.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaginationInput)) {
            return false;
        }
        PaginationInput paginationInput = (PaginationInput)other;
        if (!Intrinsics.areEqual((Object)this.first, (Object)paginationInput.first)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.after, (Object)paginationInput.after)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.last, (Object)paginationInput.last)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.before, (Object)paginationInput.before);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u0006\u00a8\u0006\b"}, d2={"Lcom/facebook/business/cloudbridge/common/PaginationInput$Companion;", "", "()V", "fromMap", "Lcom/facebook/business/cloudbridge/common/PaginationInput;", "map", "", "", "signals.cloudbridge.v2.libs.common.v2-common-pagination.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final PaginationInput fromMap(@NotNull Map<String, ? extends Object> map) {
            Intrinsics.checkNotNullParameter(map, (String)"map");
            return new PaginationInput((Integer)map.get("first"), (String)map.get("after"), (Integer)map.get("last"), (String)map.get("before"));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

