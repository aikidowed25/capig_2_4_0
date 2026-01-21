/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.model;

import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.model.Domain;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.model.ResultInfo;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0003\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\bH\u00c6\u0003J-\u0010\u0013\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\u000e\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0003\u0010\u0007\u001a\u00020\bH\u00c6\u0001J\u0013\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001J\t\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\u00a8\u0006\u001a"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/model/SuggestedDomainsResponse;", "", "success", "", "result", "", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/model/Domain;", "resultInfo", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/model/ResultInfo;", "(ZLjava/util/List;Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/model/ResultInfo;)V", "getResult", "()Ljava/util/List;", "getResultInfo", "()Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/model/ResultInfo;", "getSuccess", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class SuggestedDomainsResponse {
    private final boolean success;
    @NotNull
    private final List<Domain> result;
    @NotNull
    private final ResultInfo resultInfo;

    public SuggestedDomainsResponse(@JsonProperty(value="success") boolean success, @JsonProperty(value="result") @NotNull List<Domain> result2, @JsonProperty(value="result_info") @NotNull ResultInfo resultInfo) {
        Intrinsics.checkNotNullParameter(result2, (String)"result");
        Intrinsics.checkNotNullParameter((Object)resultInfo, (String)"resultInfo");
        this.success = success;
        this.result = result2;
        this.resultInfo = resultInfo;
    }

    public /* synthetic */ SuggestedDomainsResponse(boolean bl, List list, ResultInfo resultInfo, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            bl = false;
        }
        if ((n & 2) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((n & 4) != 0) {
            resultInfo = new ResultInfo(0, 0, 3, null);
        }
        this(bl, list, resultInfo);
    }

    public final boolean getSuccess() {
        return this.success;
    }

    @NotNull
    public final List<Domain> getResult() {
        return this.result;
    }

    @NotNull
    public final ResultInfo getResultInfo() {
        return this.resultInfo;
    }

    public final boolean component1() {
        return this.success;
    }

    @NotNull
    public final List<Domain> component2() {
        return this.result;
    }

    @NotNull
    public final ResultInfo component3() {
        return this.resultInfo;
    }

    @NotNull
    public final SuggestedDomainsResponse copy(@JsonProperty(value="success") boolean success, @JsonProperty(value="result") @NotNull List<Domain> result2, @JsonProperty(value="result_info") @NotNull ResultInfo resultInfo) {
        Intrinsics.checkNotNullParameter(result2, (String)"result");
        Intrinsics.checkNotNullParameter((Object)resultInfo, (String)"resultInfo");
        return new SuggestedDomainsResponse(success, result2, resultInfo);
    }

    public static /* synthetic */ SuggestedDomainsResponse copy$default(SuggestedDomainsResponse suggestedDomainsResponse, boolean bl, List list, ResultInfo resultInfo, int n, Object object) {
        if ((n & 1) != 0) {
            bl = suggestedDomainsResponse.success;
        }
        if ((n & 2) != 0) {
            list = suggestedDomainsResponse.result;
        }
        if ((n & 4) != 0) {
            resultInfo = suggestedDomainsResponse.resultInfo;
        }
        return suggestedDomainsResponse.copy(bl, list, resultInfo);
    }

    @NotNull
    public String toString() {
        return "SuggestedDomainsResponse(success=" + this.success + ", result=" + this.result + ", resultInfo=" + this.resultInfo + ")";
    }

    public int hashCode() {
        int result2 = Boolean.hashCode(this.success);
        result2 = result2 * 31 + ((Object)this.result).hashCode();
        result2 = result2 * 31 + this.resultInfo.hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SuggestedDomainsResponse)) {
            return false;
        }
        SuggestedDomainsResponse suggestedDomainsResponse = (SuggestedDomainsResponse)other;
        if (this.success != suggestedDomainsResponse.success) {
            return false;
        }
        if (!Intrinsics.areEqual(this.result, suggestedDomainsResponse.result)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.resultInfo, (Object)suggestedDomainsResponse.resultInfo);
    }

    public SuggestedDomainsResponse() {
        this(false, null, null, 7, null);
    }
}

