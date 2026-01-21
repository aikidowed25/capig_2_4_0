/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u0010\u001a\u00020\u0011H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/model/ResultInfo;", "", "totalPages", "", "page", "(II)V", "getPage", "()I", "getTotalPages", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class ResultInfo {
    private final int totalPages;
    private final int page;

    public ResultInfo(@JsonProperty(value="total_pages") int totalPages, @JsonProperty(value="page") int page) {
        this.totalPages = totalPages;
        this.page = page;
    }

    public /* synthetic */ ResultInfo(int n, int n2, int n3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n3 & 1) != 0) {
            n = 0;
        }
        if ((n3 & 2) != 0) {
            n2 = 0;
        }
        this(n, n2);
    }

    public final int getTotalPages() {
        return this.totalPages;
    }

    public final int getPage() {
        return this.page;
    }

    public final int component1() {
        return this.totalPages;
    }

    public final int component2() {
        return this.page;
    }

    @NotNull
    public final ResultInfo copy(@JsonProperty(value="total_pages") int totalPages, @JsonProperty(value="page") int page) {
        return new ResultInfo(totalPages, page);
    }

    public static /* synthetic */ ResultInfo copy$default(ResultInfo resultInfo, int n, int n2, int n3, Object object) {
        if ((n3 & 1) != 0) {
            n = resultInfo.totalPages;
        }
        if ((n3 & 2) != 0) {
            n2 = resultInfo.page;
        }
        return resultInfo.copy(n, n2);
    }

    @NotNull
    public String toString() {
        return "ResultInfo(totalPages=" + this.totalPages + ", page=" + this.page + ")";
    }

    public int hashCode() {
        int result2 = Integer.hashCode(this.totalPages);
        result2 = result2 * 31 + Integer.hashCode(this.page);
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResultInfo)) {
            return false;
        }
        ResultInfo resultInfo = (ResultInfo)other;
        if (this.totalPages != resultInfo.totalPages) {
            return false;
        }
        return this.page == resultInfo.page;
    }

    public ResultInfo() {
        this(0, 0, 3, null);
    }
}

