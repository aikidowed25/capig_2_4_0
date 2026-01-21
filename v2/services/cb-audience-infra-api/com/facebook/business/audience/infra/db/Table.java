/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.collections.ArraysKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.audience.infra.db;

import com.facebook.business.audience.infra.db.Column;
import com.facebook.business.audience.infra.db.PartitionKey;
import com.facebook.business.audience.infra.db.Table;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0011\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u00a2\u0006\u0002\u0010\u000bJ\u0016\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0003J\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\u0005H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\nH\u00c6\u0003J=\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\b\b\u0002\u0010\t\u001a\u00020\nH\u00c6\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005J\u0006\u0010\u001f\u001a\u00020\u0003J\u0006\u0010 \u001a\u00020\u0003J\t\u0010!\u001a\u00020\nH\u00d6\u0001J\u000e\u0010\"\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0003J\t\u0010#\u001a\u00020\u0003H\u00d6\u0001J\u001f\u0010$\u001a\u00020\u00002\u0012\u0010%\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0&\"\u00020\b\u00a2\u0006\u0002\u0010'R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012\u00a8\u0006("}, d2={"Lcom/facebook/business/audience/infra/db/Table;", "", "name", "", "columns", "", "Lcom/facebook/business/audience/infra/db/Column;", "partitionKeys", "Lcom/facebook/business/audience/infra/db/PartitionKey;", "version", "", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;I)V", "getColumns", "()Ljava/util/List;", "getName", "()Ljava/lang/String;", "getPartitionKeys", "getVersion", "()I", "bucket", "numBuckets", "columnName", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "getColumnNames", "getCreateTableStatement", "getPartitioningClause", "hashCode", "partitionBy", "toString", "withPartitionKeys", "keys", "", "([Lcom/facebook/business/audience/infra/db/PartitionKey;)Lcom/facebook/business/audience/infra/db/Table;", "signals.cloudbridge.v2.services.cb-audience-infra-api.jar-java17"})
@SourceDebugExtension(value={"SMAP\nTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Table.kt\ncom/facebook/business/audience/infra/db/Table\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,112:1\n1557#2:113\n1628#2,3:114\n2632#2,3:117\n2632#2,3:120\n2632#2,3:124\n13346#3:123\n13347#3:127\n*S KotlinDebug\n*F\n+ 1 Table.kt\ncom/facebook/business/audience/infra/db/Table\n*L\n34#1:113\n34#1:114,3\n46#1:117,3\n62#1:120,3\n80#1:124,3\n78#1:123\n78#1:127\n*E\n"})
public final class Table {
    @NotNull
    private final String name;
    @NotNull
    private final List<Column> columns;
    @NotNull
    private final List<PartitionKey> partitionKeys;
    private final int version;

    public Table(@NotNull String name, @NotNull List<Column> columns, @NotNull List<PartitionKey> partitionKeys, int version) {
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter(columns, (String)"columns");
        Intrinsics.checkNotNullParameter(partitionKeys, (String)"partitionKeys");
        this.name = name;
        this.columns = columns;
        this.partitionKeys = partitionKeys;
        this.version = version;
    }

    public /* synthetic */ Table(String string, List list, List list2, int n, int n2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n2 & 4) != 0) {
            list2 = CollectionsKt.emptyList();
        }
        if ((n2 & 8) != 0) {
            n = 1;
        }
        this(string, list, list2, n);
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final List<Column> getColumns() {
        return this.columns;
    }

    @NotNull
    public final List<PartitionKey> getPartitionKeys() {
        return this.partitionKeys;
    }

    public final int getVersion() {
        return this.version;
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public final List<String> getColumnNames() {
        void $this$mapTo$iv$iv;
        Iterable $this$map$iv = this.columns;
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void it;
            Column column = (Column)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add(it.getName());
        }
        return (List)destination$iv$iv;
    }

    @NotNull
    public final PartitionKey partitionBy(@NotNull String columnName) {
        boolean bl;
        block4: {
            Intrinsics.checkNotNullParameter((Object)columnName, (String)"columnName");
            Iterable $this$none$iv = this.columns;
            boolean $i$f$none = false;
            if ($this$none$iv instanceof Collection && ((Collection)$this$none$iv).isEmpty()) {
                bl = true;
            } else {
                for (Object element$iv : $this$none$iv) {
                    Column it = (Column)element$iv;
                    boolean bl2 = false;
                    if (!Intrinsics.areEqual((Object)it.getName(), (Object)columnName)) continue;
                    bl = false;
                    break block4;
                }
                bl = true;
            }
        }
        if (bl) {
            throw new IllegalArgumentException("Column " + columnName + " not found in table " + this.name);
        }
        return new PartitionKey(columnName, null, 2, null);
    }

    @NotNull
    public final PartitionKey bucket(int numBuckets, @NotNull String columnName) {
        boolean bl;
        block4: {
            Intrinsics.checkNotNullParameter((Object)columnName, (String)"columnName");
            Iterable $this$none$iv = this.columns;
            boolean $i$f$none = false;
            if ($this$none$iv instanceof Collection && ((Collection)$this$none$iv).isEmpty()) {
                bl = true;
            } else {
                for (Object element$iv : $this$none$iv) {
                    Column it = (Column)element$iv;
                    boolean bl2 = false;
                    if (!Intrinsics.areEqual((Object)it.getName(), (Object)columnName)) continue;
                    bl = false;
                    break block4;
                }
                bl = true;
            }
        }
        if (bl) {
            throw new IllegalArgumentException("Column " + columnName + " not found in table " + this.name);
        }
        return new PartitionKey(columnName, numBuckets);
    }

    @NotNull
    public final Table withPartitionKeys(PartitionKey ... keys) {
        Intrinsics.checkNotNullParameter((Object)keys, (String)"keys");
        PartitionKey[] $this$forEach$iv = keys;
        boolean $i$f$forEach = false;
        int n = $this$forEach$iv.length;
        for (int i = 0; i < n; ++i) {
            boolean bl;
            String columnName;
            block4: {
                PartitionKey element$iv;
                PartitionKey partitionKey = element$iv = $this$forEach$iv[i];
                boolean bl2 = false;
                columnName = partitionKey.getColumnName();
                Iterable $this$none$iv = this.columns;
                boolean $i$f$none = false;
                if ($this$none$iv instanceof Collection && ((Collection)$this$none$iv).isEmpty()) {
                    bl = true;
                } else {
                    for (Object element$iv2 : $this$none$iv) {
                        Column it = (Column)element$iv2;
                        boolean bl3 = false;
                        if (!Intrinsics.areEqual((Object)it.getName(), (Object)columnName)) continue;
                        bl = false;
                        break block4;
                    }
                    bl = true;
                }
            }
            if (!bl) continue;
            throw new IllegalArgumentException("Column " + columnName + " not found in table " + this.name);
        }
        return Table.copy$default(this, null, null, ArraysKt.toList((Object[])keys), 0, 11, null);
    }

    @NotNull
    public final String getPartitioningClause() {
        return !((Collection)this.partitionKeys).isEmpty() ? "PARTITIONED BY (" + CollectionsKt.joinToString$default((Iterable)this.partitionKeys, (CharSequence)", ", null, null, (int)0, null, (Function1)getPartitioningClause.1.INSTANCE, (int)30, null) + ")" : "";
    }

    @NotNull
    public final String getCreateTableStatement() {
        String columnDefinitions2 = CollectionsKt.joinToString$default((Iterable)this.columns, (CharSequence)", ", null, null, (int)0, null, (Function1)getCreateTableStatement.columnDefinitions.1.INSTANCE, (int)30, null);
        String partitioningClause = this.getPartitioningClause();
        return "CREATE TABLE IF NOT EXISTS " + this.name + " (" + columnDefinitions2 + ") " + partitioningClause;
    }

    @NotNull
    public final String component1() {
        return this.name;
    }

    @NotNull
    public final List<Column> component2() {
        return this.columns;
    }

    @NotNull
    public final List<PartitionKey> component3() {
        return this.partitionKeys;
    }

    public final int component4() {
        return this.version;
    }

    @NotNull
    public final Table copy(@NotNull String name, @NotNull List<Column> columns, @NotNull List<PartitionKey> partitionKeys, int version) {
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter(columns, (String)"columns");
        Intrinsics.checkNotNullParameter(partitionKeys, (String)"partitionKeys");
        return new Table(name, columns, partitionKeys, version);
    }

    public static /* synthetic */ Table copy$default(Table table, String string, List list, List list2, int n, int n2, Object object) {
        if ((n2 & 1) != 0) {
            string = table.name;
        }
        if ((n2 & 2) != 0) {
            list = table.columns;
        }
        if ((n2 & 4) != 0) {
            list2 = table.partitionKeys;
        }
        if ((n2 & 8) != 0) {
            n = table.version;
        }
        return table.copy(string, list, list2, n);
    }

    @NotNull
    public String toString() {
        return "Table(name=" + this.name + ", columns=" + this.columns + ", partitionKeys=" + this.partitionKeys + ", version=" + this.version + ")";
    }

    public int hashCode() {
        int result = this.name.hashCode();
        result = result * 31 + ((Object)this.columns).hashCode();
        result = result * 31 + ((Object)this.partitionKeys).hashCode();
        result = result * 31 + Integer.hashCode(this.version);
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Table)) {
            return false;
        }
        Table table = (Table)other;
        if (!Intrinsics.areEqual((Object)this.name, (Object)table.name)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.columns, table.columns)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.partitionKeys, table.partitionKeys)) {
            return false;
        }
        return this.version == table.version;
    }
}

