/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.audience.infra.db.Table
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.comparisons.ComparisonsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.audience.daos.query;

import com.facebook.business.audience.daos.AudienceTables;
import com.facebook.business.audience.infra.db.Table;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0001\rB\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e"}, d2={"Lcom/facebook/business/audience/daos/query/AudienceVersioningQuery;", "", "()V", "DEFAULT_TABLE_VERSION", "", "updateQueries", "", "Lcom/facebook/business/audience/daos/query/AudienceVersioningQuery$Version;", "getAllUpdatesQuery", "", "table", "Lcom/facebook/business/audience/infra/db/Table;", "sinceVersion", "Version", "signals.cloudbridge.v2.audience.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAudienceVersioningQuery.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AudienceVersioningQuery.kt\ncom/facebook/business/audience/daos/query/AudienceVersioningQuery\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,42:1\n774#2:43\n865#2,2:44\n1053#2:46\n1368#2:47\n1454#2,5:48\n*S KotlinDebug\n*F\n+ 1 AudienceVersioningQuery.kt\ncom/facebook/business/audience/daos/query/AudienceVersioningQuery\n*L\n37#1:43\n37#1:44,2\n38#1:46\n39#1:47\n39#1:48,5\n*E\n"})
public final class AudienceVersioningQuery {
    @NotNull
    public static final AudienceVersioningQuery INSTANCE = new AudienceVersioningQuery();
    public static final int DEFAULT_TABLE_VERSION = 1;
    @NotNull
    private static final List<Version> updateQueries = CollectionsKt.listOf((Object)new Version(0, AudienceTables.AUDIENCE_SNAPSHOT_LATEST.getTable(), CollectionsKt.listOf((Object)"")));

    private AudienceVersioningQuery() {
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public final List<String> getAllUpdatesQuery(@NotNull Table table, int sinceVersion) {
        void $this$flatMapTo$iv$iv;
        Version it;
        Iterable $this$filterTo$iv$iv;
        Intrinsics.checkNotNullParameter((Object)table, (String)"table");
        Iterable $this$filter$iv = updateQueries;
        boolean $i$f$filter = false;
        Iterable iterable = $this$filter$iv;
        Collection destination$iv$iv = new ArrayList();
        boolean $i$f$filterTo = false;
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            it = (Version)element$iv$iv;
            boolean bl = false;
            if (!(it.getVersion() > sinceVersion && Intrinsics.areEqual((Object)it.getTable().getName(), (Object)table.getName()))) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        Iterable $this$sortedBy$iv = (List)destination$iv$iv;
        boolean $i$f$sortedBy = false;
        Iterable $this$flatMap$iv = CollectionsKt.sortedWith((Iterable)$this$sortedBy$iv, (Comparator)new Comparator(){

            public final int compare(T a, T b) {
                Version it = (Version)a;
                boolean bl = false;
                Comparable comparable = Integer.valueOf(it.getVersion());
                it = (Version)b;
                Comparable comparable2 = comparable;
                bl = false;
                return ComparisonsKt.compareValues((Comparable)comparable2, (Comparable)Integer.valueOf(it.getVersion()));
            }
        });
        boolean $i$f$flatMap = false;
        $this$filterTo$iv$iv = $this$flatMap$iv;
        destination$iv$iv = new ArrayList();
        boolean $i$f$flatMapTo = false;
        for (Object element$iv$iv : $this$flatMapTo$iv$iv) {
            it = (Version)element$iv$iv;
            boolean bl = false;
            Iterable list$iv$iv = it.getQueryStringList();
            CollectionsKt.addAll((Collection)destination$iv$iv, (Iterable)list$iv$iv);
        }
        return (List)destination$iv$iv;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u00a2\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0005H\u00c6\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u00c6\u0003J-\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u00c6\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0017\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u0018\u001a\u00020\bH\u00d6\u0001R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\u00a8\u0006\u0019"}, d2={"Lcom/facebook/business/audience/daos/query/AudienceVersioningQuery$Version;", "", "version", "", "table", "Lcom/facebook/business/audience/infra/db/Table;", "queryStringList", "", "", "(ILcom/facebook/business/audience/infra/db/Table;Ljava/util/List;)V", "getQueryStringList", "()Ljava/util/List;", "getTable", "()Lcom/facebook/business/audience/infra/db/Table;", "getVersion", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "signals.cloudbridge.v2.audience.jar-java17"})
    public static final class Version {
        private final int version;
        @NotNull
        private final Table table;
        @NotNull
        private final List<String> queryStringList;

        public Version(int version, @NotNull Table table, @NotNull List<String> queryStringList) {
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
        public final Version copy(int version, @NotNull Table table, @NotNull List<String> queryStringList) {
            Intrinsics.checkNotNullParameter((Object)table, (String)"table");
            Intrinsics.checkNotNullParameter(queryStringList, (String)"queryStringList");
            return new Version(version, table, queryStringList);
        }

        public static /* synthetic */ Version copy$default(Version version, int n, Table table, List list, int n2, Object object) {
            if ((n2 & 1) != 0) {
                n = version.version;
            }
            if ((n2 & 2) != 0) {
                table = version.table;
            }
            if ((n2 & 4) != 0) {
                list = version.queryStringList;
            }
            return version.copy(n, table, list);
        }

        @NotNull
        public String toString() {
            return "Version(version=" + this.version + ", table=" + this.table + ", queryStringList=" + this.queryStringList + ")";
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
            if (!(other instanceof Version)) {
                return false;
            }
            Version version = (Version)other;
            if (this.version != version.version) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.table, (Object)version.table)) {
                return false;
            }
            return Intrinsics.areEqual(this.queryStringList, version.queryStringList);
        }
    }
}

