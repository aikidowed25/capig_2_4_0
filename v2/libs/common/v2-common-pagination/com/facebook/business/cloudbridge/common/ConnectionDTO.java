/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.common;

import com.facebook.business.cloudbridge.common.EdgeDTO;
import com.facebook.business.cloudbridge.common.EntityPage;
import com.facebook.business.cloudbridge.common.PageInfoDTO;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u0017*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0017B!\u0012\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0015\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\u0004H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0007H\u00c6\u0003J/\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0014\b\u0002\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u00c6\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002H\u00d6\u0003J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001R\u001d\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0018"}, d2={"Lcom/facebook/business/cloudbridge/common/ConnectionDTO;", "T", "", "edges", "", "Lcom/facebook/business/cloudbridge/common/EdgeDTO;", "pageInfo", "Lcom/facebook/business/cloudbridge/common/PageInfoDTO;", "(Ljava/util/List;Lcom/facebook/business/cloudbridge/common/PageInfoDTO;)V", "getEdges", "()Ljava/util/List;", "getPageInfo", "()Lcom/facebook/business/cloudbridge/common/PageInfoDTO;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "signals.cloudbridge.v2.libs.common.v2-common-pagination.jar-java17"})
public final class ConnectionDTO<T> {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final List<EdgeDTO<T>> edges;
    @NotNull
    private final PageInfoDTO pageInfo;

    public ConnectionDTO(@NotNull List<EdgeDTO<T>> edges, @NotNull PageInfoDTO pageInfo) {
        Intrinsics.checkNotNullParameter(edges, (String)"edges");
        Intrinsics.checkNotNullParameter((Object)pageInfo, (String)"pageInfo");
        this.edges = edges;
        this.pageInfo = pageInfo;
    }

    @NotNull
    public final List<EdgeDTO<T>> getEdges() {
        return this.edges;
    }

    @NotNull
    public final PageInfoDTO getPageInfo() {
        return this.pageInfo;
    }

    @NotNull
    public final List<EdgeDTO<T>> component1() {
        return this.edges;
    }

    @NotNull
    public final PageInfoDTO component2() {
        return this.pageInfo;
    }

    @NotNull
    public final ConnectionDTO<T> copy(@NotNull List<EdgeDTO<T>> edges, @NotNull PageInfoDTO pageInfo) {
        Intrinsics.checkNotNullParameter(edges, (String)"edges");
        Intrinsics.checkNotNullParameter((Object)pageInfo, (String)"pageInfo");
        return new ConnectionDTO<T>(edges, pageInfo);
    }

    public static /* synthetic */ ConnectionDTO copy$default(ConnectionDTO connectionDTO, List list, PageInfoDTO pageInfoDTO, int n, Object object) {
        if ((n & 1) != 0) {
            list = connectionDTO.edges;
        }
        if ((n & 2) != 0) {
            pageInfoDTO = connectionDTO.pageInfo;
        }
        return connectionDTO.copy(list, pageInfoDTO);
    }

    @NotNull
    public String toString() {
        return "ConnectionDTO(edges=" + this.edges + ", pageInfo=" + this.pageInfo + ")";
    }

    public int hashCode() {
        int result = ((Object)this.edges).hashCode();
        result = result * 31 + this.pageInfo.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConnectionDTO)) {
            return false;
        }
        ConnectionDTO connectionDTO = (ConnectionDTO)other;
        if (!Intrinsics.areEqual(this.edges, connectionDTO.edges)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.pageInfo, (Object)connectionDTO.pageInfo);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J>\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0004\"\u0004\b\u0001\u0010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00050\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u0002H\u0005\u0012\u0004\u0012\u00020\n0\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u00a8\u0006\f"}, d2={"Lcom/facebook/business/cloudbridge/common/ConnectionDTO$Companion;", "", "()V", "fromEntityPage", "Lcom/facebook/business/cloudbridge/common/ConnectionDTO;", "T", "entityPage", "Lcom/facebook/business/cloudbridge/common/EntityPage;", "cursorExtractor", "Lkotlin/Function1;", "", "after", "signals.cloudbridge.v2.libs.common.v2-common-pagination.jar-java17"})
    @SourceDebugExtension(value={"SMAP\nConnectionDTO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConnectionDTO.kt\ncom/facebook/business/cloudbridge/common/ConnectionDTO$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,41:1\n1557#2:42\n1628#2,3:43\n*S KotlinDebug\n*F\n+ 1 ConnectionDTO.kt\ncom/facebook/business/cloudbridge/common/ConnectionDTO$Companion\n*L\n27#1:42\n27#1:43,3\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        /*
         * WARNING - void declaration
         */
        @NotNull
        public final <T> ConnectionDTO<T> fromEntityPage(@NotNull EntityPage<T> entityPage, @NotNull Function1<? super T, String> cursorExtractor, @Nullable String after) {
            void $this$mapTo$iv$iv;
            Intrinsics.checkNotNullParameter(entityPage, (String)"entityPage");
            Intrinsics.checkNotNullParameter(cursorExtractor, (String)"cursorExtractor");
            Iterable $this$map$iv = entityPage.getItems();
            boolean $i$f$map = false;
            Iterable iterable = $this$map$iv;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
            boolean $i$f$mapTo = false;
            Iterator iterator = $this$mapTo$iv$iv.iterator();
            while (iterator.hasNext()) {
                void it;
                Object item$iv$iv;
                Object t = item$iv$iv = iterator.next();
                Collection collection = destination$iv$iv;
                boolean bl = false;
                collection.add(new EdgeDTO<void>(it, (String)cursorExtractor.invoke((Object)it)));
            }
            List edges = (List)destination$iv$iv;
            boolean bl = entityPage.getLastEvaluatedKey() != null;
            String string = entityPage.getLastEvaluatedKey();
            boolean bl2 = after != null;
            EdgeDTO edgeDTO = (EdgeDTO)CollectionsKt.firstOrNull((List)edges);
            String string2 = edgeDTO != null ? edgeDTO.getCursor() : null;
            return new ConnectionDTO(edges, new PageInfoDTO(bl2, bl, string2, string));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

