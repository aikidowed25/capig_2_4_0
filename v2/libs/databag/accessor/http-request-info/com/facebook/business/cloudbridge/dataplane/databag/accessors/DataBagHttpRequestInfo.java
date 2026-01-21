/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.dataplane.databag.accessors;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J!\u0010\u000b\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/DataBagHttpRequestInfo;", "", "ipAddress", "", "userAgent", "(Ljava/lang/String;Ljava/lang/String;)V", "getIpAddress", "()Ljava/lang/String;", "getUserAgent", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.databag.accessor.http-request-info.jar-java17"})
public final class DataBagHttpRequestInfo {
    @Nullable
    private final String ipAddress;
    @Nullable
    private final String userAgent;

    public DataBagHttpRequestInfo(@JsonProperty(value="ip_address") @Nullable String ipAddress, @JsonProperty(value="user_agent") @Nullable String userAgent) {
        this.ipAddress = ipAddress;
        this.userAgent = userAgent;
    }

    @Nullable
    public final String getIpAddress() {
        return this.ipAddress;
    }

    @Nullable
    public final String getUserAgent() {
        return this.userAgent;
    }

    @Nullable
    public final String component1() {
        return this.ipAddress;
    }

    @Nullable
    public final String component2() {
        return this.userAgent;
    }

    @NotNull
    public final DataBagHttpRequestInfo copy(@JsonProperty(value="ip_address") @Nullable String ipAddress, @JsonProperty(value="user_agent") @Nullable String userAgent) {
        return new DataBagHttpRequestInfo(ipAddress, userAgent);
    }

    public static /* synthetic */ DataBagHttpRequestInfo copy$default(DataBagHttpRequestInfo dataBagHttpRequestInfo, String string, String string2, int n, Object object) {
        if ((n & 1) != 0) {
            string = dataBagHttpRequestInfo.ipAddress;
        }
        if ((n & 2) != 0) {
            string2 = dataBagHttpRequestInfo.userAgent;
        }
        return dataBagHttpRequestInfo.copy(string, string2);
    }

    @NotNull
    public String toString() {
        return "DataBagHttpRequestInfo(ipAddress=" + this.ipAddress + ", userAgent=" + this.userAgent + ")";
    }

    public int hashCode() {
        int result = this.ipAddress == null ? 0 : this.ipAddress.hashCode();
        result = result * 31 + (this.userAgent == null ? 0 : this.userAgent.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DataBagHttpRequestInfo)) {
            return false;
        }
        DataBagHttpRequestInfo dataBagHttpRequestInfo = (DataBagHttpRequestInfo)other;
        if (!Intrinsics.areEqual((Object)this.ipAddress, (Object)dataBagHttpRequestInfo.ipAddress)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.userAgent, (Object)dataBagHttpRequestInfo.userAgent);
    }
}

