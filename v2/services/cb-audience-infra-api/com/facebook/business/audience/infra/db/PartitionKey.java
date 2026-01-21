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
package com.facebook.business.audience.infra.db;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\nJ$\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001\u00a2\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0013\u001a\u00020\u0005H\u00d6\u0001J\u0006\u0010\u0014\u001a\u00020\u0003J\t\u0010\u0015\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0016"}, d2={"Lcom/facebook/business/audience/infra/db/PartitionKey;", "", "columnName", "", "numBuckets", "", "(Ljava/lang/String;Ljava/lang/Integer;)V", "getColumnName", "()Ljava/lang/String;", "getNumBuckets", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Integer;)Lcom/facebook/business/audience/infra/db/PartitionKey;", "equals", "", "other", "hashCode", "toSql", "toString", "signals.cloudbridge.v2.services.cb-audience-infra-api.jar-java17"})
public final class PartitionKey {
    @NotNull
    private final String columnName;
    @Nullable
    private final Integer numBuckets;

    public PartitionKey(@NotNull String columnName, @Nullable Integer numBuckets) {
        Intrinsics.checkNotNullParameter((Object)columnName, (String)"columnName");
        this.columnName = columnName;
        this.numBuckets = numBuckets;
    }

    public /* synthetic */ PartitionKey(String string, Integer n, int n2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n2 & 2) != 0) {
            n = null;
        }
        this(string, n);
    }

    @NotNull
    public final String getColumnName() {
        return this.columnName;
    }

    @Nullable
    public final Integer getNumBuckets() {
        return this.numBuckets;
    }

    @NotNull
    public final String toSql() {
        return this.numBuckets != null ? "bucket(" + this.numBuckets + ", " + this.columnName + ")" : this.columnName;
    }

    @NotNull
    public final String component1() {
        return this.columnName;
    }

    @Nullable
    public final Integer component2() {
        return this.numBuckets;
    }

    @NotNull
    public final PartitionKey copy(@NotNull String columnName, @Nullable Integer numBuckets) {
        Intrinsics.checkNotNullParameter((Object)columnName, (String)"columnName");
        return new PartitionKey(columnName, numBuckets);
    }

    public static /* synthetic */ PartitionKey copy$default(PartitionKey partitionKey, String string, Integer n, int n2, Object object) {
        if ((n2 & 1) != 0) {
            string = partitionKey.columnName;
        }
        if ((n2 & 2) != 0) {
            n = partitionKey.numBuckets;
        }
        return partitionKey.copy(string, n);
    }

    @NotNull
    public String toString() {
        return "PartitionKey(columnName=" + this.columnName + ", numBuckets=" + this.numBuckets + ")";
    }

    public int hashCode() {
        int result = this.columnName.hashCode();
        result = result * 31 + (this.numBuckets == null ? 0 : ((Object)this.numBuckets).hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PartitionKey)) {
            return false;
        }
        PartitionKey partitionKey = (PartitionKey)other;
        if (!Intrinsics.areEqual((Object)this.columnName, (Object)partitionKey.columnName)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.numBuckets, (Object)partitionKey.numBuckets);
    }
}

