/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.data.model;

import com.facebook.business.cloudbridge.hub.graphql.data.model.CustomSnippetRuleRecord;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0003\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u00c6\u0003J%\u0010\u000e\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\u0010\b\u0003\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/model/CloudflareSnippetRulesResponse;", "", "success", "", "result", "", "Lcom/facebook/business/cloudbridge/hub/graphql/data/model/CustomSnippetRuleRecord;", "(ZLjava/util/List;)V", "getResult", "()Ljava/util/List;", "getSuccess", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class CloudflareSnippetRulesResponse {
    private final boolean success;
    @Nullable
    private final List<CustomSnippetRuleRecord> result;

    public CloudflareSnippetRulesResponse(@JsonProperty(value="success") boolean success, @JsonProperty(value="result") @Nullable List<CustomSnippetRuleRecord> result2) {
        this.success = success;
        this.result = result2;
    }

    public /* synthetic */ CloudflareSnippetRulesResponse(boolean bl, List list, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            bl = false;
        }
        if ((n & 2) != 0) {
            list = null;
        }
        this(bl, list);
    }

    public final boolean getSuccess() {
        return this.success;
    }

    @Nullable
    public final List<CustomSnippetRuleRecord> getResult() {
        return this.result;
    }

    public final boolean component1() {
        return this.success;
    }

    @Nullable
    public final List<CustomSnippetRuleRecord> component2() {
        return this.result;
    }

    @NotNull
    public final CloudflareSnippetRulesResponse copy(@JsonProperty(value="success") boolean success, @JsonProperty(value="result") @Nullable List<CustomSnippetRuleRecord> result2) {
        return new CloudflareSnippetRulesResponse(success, result2);
    }

    public static /* synthetic */ CloudflareSnippetRulesResponse copy$default(CloudflareSnippetRulesResponse cloudflareSnippetRulesResponse, boolean bl, List list, int n, Object object) {
        if ((n & 1) != 0) {
            bl = cloudflareSnippetRulesResponse.success;
        }
        if ((n & 2) != 0) {
            list = cloudflareSnippetRulesResponse.result;
        }
        return cloudflareSnippetRulesResponse.copy(bl, list);
    }

    @NotNull
    public String toString() {
        return "CloudflareSnippetRulesResponse(success=" + this.success + ", result=" + this.result + ")";
    }

    public int hashCode() {
        int result2 = Boolean.hashCode(this.success);
        result2 = result2 * 31 + (this.result == null ? 0 : ((Object)this.result).hashCode());
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CloudflareSnippetRulesResponse)) {
            return false;
        }
        CloudflareSnippetRulesResponse cloudflareSnippetRulesResponse = (CloudflareSnippetRulesResponse)other;
        if (this.success != cloudflareSnippetRulesResponse.success) {
            return false;
        }
        return Intrinsics.areEqual(this.result, cloudflareSnippetRulesResponse.result);
    }

    public CloudflareSnippetRulesResponse() {
        this(false, null, 3, null);
    }
}

