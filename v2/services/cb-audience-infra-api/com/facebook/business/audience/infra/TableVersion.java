/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.audience.infra;

import com.facebook.business.audience.infra.db.Table;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u00a2\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0005H\u00c6\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u00c6\u0003J-\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u00c6\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0017\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u0018\u001a\u00020\bH\u00d6\u0001R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\u00a8\u0006\u0019"}, d2={"Lcom/facebook/business/audience/infra/TableVersion;", "", "version", "", "table", "Lcom/facebook/business/audience/infra/db/Table;", "queryStringList", "", "", "(ILcom/facebook/business/audience/infra/db/Table;Ljava/util/List;)V", "getQueryStringList", "()Ljava/util/List;", "getTable", "()Lcom/facebook/business/audience/infra/db/Table;", "getVersion", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "signals.cloudbridge.v2.services.cb-audience-infra-api.jar-java17"})
public final class TableVersion {
    private final int version;
    @NotNull
    private final Table table;
    @NotNull
    private final List<String> queryStringList;

    public TableVersion(int version, @NotNull Table table, @NotNull List<String> queryStringList) {
        Intrinsics.checkNotNullParameter((Object)table, (String)"table");
        Intrinsics.checkNotNullParameter(queryStringList, (String)"queryStringList");
        this.version = version;
        this.table = table;
        this.queryStringList = queryStringList;
    }

    public final int getVersion() {
        return this.version;
    }

    @NotNull
    public final Table getTable() {
        return this.table;
    }

    @NotNull
    public final List<String> getQueryStringList() {
        return this.queryStringList;
    }

    public final int component1() {
        return this.version;
    }

    @NotNull
    public final Table component2() {
        return this.table;
    }

    @NotNull
    public final List<String> component3() {
        return this.queryStringList;
    }

    @NotNull
    public final TableVersion copy(int version, @NotNull Table table, @NotNull List<String> queryStringList) {
        Intrinsics.checkNotNullParameter((Object)table, (String)"table");
        Intrinsics.checkNotNullParameter(queryStringList, (String)"queryStringList");
        return new TableVersion(version, table, queryStringList);
    }

    public static /* synthetic */ TableVersion copy$default(TableVersion tableVersion, int n, Table table, List list, int n2, Object object) {
        if ((n2 & 1) != 0) {
            n = tableVersion.version;
        }
        if ((n2 & 2) != 0) {
            table = tableVersion.table;
        }
        if ((n2 & 4) != 0) {
            list = tableVersion.queryStringList;
        }
        return tableVersion.copy(n, table, list);
    }

    @NotNull
    public String toString() {
        return "TableVersion(version=" + this.version + ", table=" + this.table + ", queryStringList=" + this.queryStringList + ")";
    }

    public int hashCode() {
        int result = Integer.hashCode(this.version);
        result = result * 31 + this.table.hashCode();
        result = result * 31 + ((Object)this.queryStringList).hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TableVersion)) {
            return false;
        }
        TableVersion tableVersion = (TableVersion)other;
        if (this.version != tableVersion.version) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.table, (Object)tableVersion.table)) {
            return false;
        }
        return Intrinsics.areEqual(this.queryStringList, tableVersion.queryStringList);
    }
}

