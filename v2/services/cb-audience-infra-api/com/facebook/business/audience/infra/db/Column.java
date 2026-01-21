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

import com.facebook.business.audience.infra.db.SqlDataType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0007H\u00c6\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u00c6\u0001J\u0013\u0010\u0012\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\u0006\u0010\u0014\u001a\u00020\u0003J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001J\u0006\u0010\u0017\u001a\u00020\u0003J\t\u0010\u0018\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u00a8\u0006\u0019"}, d2={"Lcom/facebook/business/audience/infra/db/Column;", "", "name", "", "type", "Lcom/facebook/business/audience/infra/db/SqlDataType;", "isNullable", "", "(Ljava/lang/String;Lcom/facebook/business/audience/infra/db/SqlDataType;Z)V", "()Z", "getName", "()Ljava/lang/String;", "getType", "()Lcom/facebook/business/audience/infra/db/SqlDataType;", "component1", "component2", "component3", "copy", "equals", "other", "getSqlType", "hashCode", "", "toSqlString", "toString", "signals.cloudbridge.v2.services.cb-audience-infra-api.jar-java17"})
public final class Column {
    @NotNull
    private final String name;
    @NotNull
    private final SqlDataType type;
    private final boolean isNullable;

    public Column(@NotNull String name, @NotNull SqlDataType type, boolean isNullable) {
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)((Object)type), (String)"type");
        this.name = name;
        this.type = type;
        this.isNullable = isNullable;
    }

    public /* synthetic */ Column(String string, SqlDataType sqlDataType, boolean bl, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 4) != 0) {
            bl = false;
        }
        this(string, sqlDataType, bl);
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final SqlDataType getType() {
        return this.type;
    }

    public final boolean isNullable() {
        return this.isNullable;
    }

    @NotNull
    public final String toSqlString() {
        return this.name + " " + this.type + (this.isNullable ? " NULL" : "");
    }

    @NotNull
    public final String getSqlType() {
        return this.type.toString();
    }

    @NotNull
    public final String component1() {
        return this.name;
    }

    @NotNull
    public final SqlDataType component2() {
        return this.type;
    }

    public final boolean component3() {
        return this.isNullable;
    }

    @NotNull
    public final Column copy(@NotNull String name, @NotNull SqlDataType type, boolean isNullable) {
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)((Object)type), (String)"type");
        return new Column(name, type, isNullable);
    }

    public static /* synthetic */ Column copy$default(Column column, String string, SqlDataType sqlDataType, boolean bl, int n, Object object) {
        if ((n & 1) != 0) {
            string = column.name;
        }
        if ((n & 2) != 0) {
            sqlDataType = column.type;
        }
        if ((n & 4) != 0) {
            bl = column.isNullable;
        }
        return column.copy(string, sqlDataType, bl);
    }

    @NotNull
    public String toString() {
        return "Column(name=" + this.name + ", type=" + this.type + ", isNullable=" + this.isNullable + ")";
    }

    public int hashCode() {
        int result = this.name.hashCode();
        result = result * 31 + this.type.hashCode();
        result = result * 31 + Boolean.hashCode(this.isNullable);
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Column)) {
            return false;
        }
        Column column = (Column)other;
        if (!Intrinsics.areEqual((Object)this.name, (Object)column.name)) {
            return false;
        }
        if (this.type != column.type) {
            return false;
        }
        return this.isNullable == column.isNullable;
    }
}

