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
package com.facebook.business.cloudbridge.pipeline.source.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0005J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0003H\u00d6\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/cloudbridge/pipeline/source/model/ApiKeyAuth;", "", "headerName", "", "headerValue", "(Ljava/lang/String;Ljava/lang/String;)V", "getHeaderName", "()Ljava/lang/String;", "setHeaderName", "(Ljava/lang/String;)V", "getHeaderValue", "setHeaderValue", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.pipeline.sources.pipeline-sources-common.jar-java17"})
public final class ApiKeyAuth {
    @Nullable
    private String headerName;
    @Nullable
    private String headerValue;

    public ApiKeyAuth(@JsonProperty(value="header_name") @Nullable String headerName, @JsonProperty(value="header_value") @Nullable String headerValue) {
        this.headerName = headerName;
        this.headerValue = headerValue;
    }

    public /* synthetic */ ApiKeyAuth(String string, String string2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            string = null;
        }
        if ((n & 2) != 0) {
            string2 = null;
        }
        this(string, string2);
    }

    @Nullable
    public final String getHeaderName() {
        return this.headerName;
    }

    public final void setHeaderName(@Nullable String string) {
        this.headerName = string;
    }

    @Nullable
    public final String getHeaderValue() {
        return this.headerValue;
    }

    public final void setHeaderValue(@Nullable String string) {
        this.headerValue = string;
    }

    @Nullable
    public final String component1() {
        return this.headerName;
    }

    @Nullable
    public final String component2() {
        return this.headerValue;
    }

    @NotNull
    public final ApiKeyAuth copy(@JsonProperty(value="header_name") @Nullable String headerName, @JsonProperty(value="header_value") @Nullable String headerValue) {
        return new ApiKeyAuth(headerName, headerValue);
    }

    public static /* synthetic */ ApiKeyAuth copy$default(ApiKeyAuth apiKeyAuth, String string, String string2, int n, Object object) {
        if ((n & 1) != 0) {
            string = apiKeyAuth.headerName;
        }
        if ((n & 2) != 0) {
            string2 = apiKeyAuth.headerValue;
        }
        return apiKeyAuth.copy(string, string2);
    }

    @NotNull
    public String toString() {
        return "ApiKeyAuth(headerName=" + this.headerName + ", headerValue=" + this.headerValue + ")";
    }

    public int hashCode() {
        int result = this.headerName == null ? 0 : this.headerName.hashCode();
        result = result * 31 + (this.headerValue == null ? 0 : this.headerValue.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApiKeyAuth)) {
            return false;
        }
        ApiKeyAuth apiKeyAuth = (ApiKeyAuth)other;
        if (!Intrinsics.areEqual((Object)this.headerName, (Object)apiKeyAuth.headerName)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.headerValue, (Object)apiKeyAuth.headerValue);
    }

    public ApiKeyAuth() {
        this(null, null, 3, null);
    }
}

