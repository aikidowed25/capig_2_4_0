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
package com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J;\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001J\t\u0010\u001a\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n\u00a8\u0006\u001b"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/model/CloudflareDnsParameters;", "", "token", "", "zoneId", "recordValue", "recordType", "recordKey", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getRecordKey", "()Ljava/lang/String;", "getRecordType", "getRecordValue", "getToken", "getZoneId", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class CloudflareDnsParameters {
    @NotNull
    private final String token;
    @NotNull
    private final String zoneId;
    @NotNull
    private final String recordValue;
    @NotNull
    private final String recordType;
    @NotNull
    private final String recordKey;

    public CloudflareDnsParameters(@NotNull String token, @NotNull String zoneId, @NotNull String recordValue, @NotNull String recordType, @NotNull String recordKey) {
        Intrinsics.checkNotNullParameter((Object)token, (String)"token");
        Intrinsics.checkNotNullParameter((Object)zoneId, (String)"zoneId");
        Intrinsics.checkNotNullParameter((Object)recordValue, (String)"recordValue");
        Intrinsics.checkNotNullParameter((Object)recordType, (String)"recordType");
        Intrinsics.checkNotNullParameter((Object)recordKey, (String)"recordKey");
        this.token = token;
        this.zoneId = zoneId;
        this.recordValue = recordValue;
        this.recordType = recordType;
        this.recordKey = recordKey;
    }

    public /* synthetic */ CloudflareDnsParameters(String string, String string2, String string3, String string4, String string5, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            string = "";
        }
        if ((n & 2) != 0) {
            string2 = "";
        }
        if ((n & 4) != 0) {
            string3 = "";
        }
        if ((n & 8) != 0) {
            string4 = "";
        }
        if ((n & 0x10) != 0) {
            string5 = "";
        }
        this(string, string2, string3, string4, string5);
    }

    @NotNull
    public final String getToken() {
        return this.token;
    }

    @NotNull
    public final String getZoneId() {
        return this.zoneId;
    }

    @NotNull
    public final String getRecordValue() {
        return this.recordValue;
    }

    @NotNull
    public final String getRecordType() {
        return this.recordType;
    }

    @NotNull
    public final String getRecordKey() {
        return this.recordKey;
    }

    @NotNull
    public final String component1() {
        return this.token;
    }

    @NotNull
    public final String component2() {
        return this.zoneId;
    }

    @NotNull
    public final String component3() {
        return this.recordValue;
    }

    @NotNull
    public final String component4() {
        return this.recordType;
    }

    @NotNull
    public final String component5() {
        return this.recordKey;
    }

    @NotNull
    public final CloudflareDnsParameters copy(@NotNull String token, @NotNull String zoneId, @NotNull String recordValue, @NotNull String recordType, @NotNull String recordKey) {
        Intrinsics.checkNotNullParameter((Object)token, (String)"token");
        Intrinsics.checkNotNullParameter((Object)zoneId, (String)"zoneId");
        Intrinsics.checkNotNullParameter((Object)recordValue, (String)"recordValue");
        Intrinsics.checkNotNullParameter((Object)recordType, (String)"recordType");
        Intrinsics.checkNotNullParameter((Object)recordKey, (String)"recordKey");
        return new CloudflareDnsParameters(token, zoneId, recordValue, recordType, recordKey);
    }

    public static /* synthetic */ CloudflareDnsParameters copy$default(CloudflareDnsParameters cloudflareDnsParameters, String string, String string2, String string3, String string4, String string5, int n, Object object) {
        if ((n & 1) != 0) {
            string = cloudflareDnsParameters.token;
        }
        if ((n & 2) != 0) {
            string2 = cloudflareDnsParameters.zoneId;
        }
        if ((n & 4) != 0) {
            string3 = cloudflareDnsParameters.recordValue;
        }
        if ((n & 8) != 0) {
            string4 = cloudflareDnsParameters.recordType;
        }
        if ((n & 0x10) != 0) {
            string5 = cloudflareDnsParameters.recordKey;
        }
        return cloudflareDnsParameters.copy(string, string2, string3, string4, string5);
    }

    @NotNull
    public String toString() {
        return "CloudflareDnsParameters(token=" + this.token + ", zoneId=" + this.zoneId + ", recordValue=" + this.recordValue + ", recordType=" + this.recordType + ", recordKey=" + this.recordKey + ")";
    }

    public int hashCode() {
        int result2 = this.token.hashCode();
        result2 = result2 * 31 + this.zoneId.hashCode();
        result2 = result2 * 31 + this.recordValue.hashCode();
        result2 = result2 * 31 + this.recordType.hashCode();
        result2 = result2 * 31 + this.recordKey.hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CloudflareDnsParameters)) {
            return false;
        }
        CloudflareDnsParameters cloudflareDnsParameters = (CloudflareDnsParameters)other;
        if (!Intrinsics.areEqual((Object)this.token, (Object)cloudflareDnsParameters.token)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.zoneId, (Object)cloudflareDnsParameters.zoneId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.recordValue, (Object)cloudflareDnsParameters.recordValue)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.recordType, (Object)cloudflareDnsParameters.recordType)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.recordKey, (Object)cloudflareDnsParameters.recordKey);
    }

    public CloudflareDnsParameters() {
        this(null, null, null, null, null, 31, null);
    }
}

