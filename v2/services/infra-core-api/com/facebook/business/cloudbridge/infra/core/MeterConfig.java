/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.annotation.CoverageIgnore
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.infra.core;

import com.facebook.business.cloudbridge.commons.annotation.CoverageIgnore;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@CoverageIgnore(reason="This class is verified in the unit tests from cloudbridge-root/cloudbridge-common")
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b+\b\u0087\b\u0018\u00002\u00020\u0001B\u008d\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\f\u001a\u00020\u0007\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0011J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010%\u001a\u00020\u0005H\u00c6\u0003J\t\u0010&\u001a\u00020\u0007H\u00c6\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010*\u001a\u00020\u0007H\u00c6\u0003J\t\u0010+\u001a\u00020\u0007H\u00c6\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0091\u0001\u0010-\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010.\u001a\u00020\u00072\b\u0010/\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u00100\u001a\u00020\u0005H\u00d6\u0001J\t\u00101\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\f\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0013R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u0015\u00a8\u00062"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/MeterConfig;", "", "promHost", "", "promPort", "", "promEnabled", "", "tsTableName", "tsDbName", "tsRegion", "tsEnabled", "ampEnabled", "ampQueryEndpoint", "metricsIngesterLambdaArn", "otlpS3Bucket", "otlpContainerID", "(Ljava/lang/String;IZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAmpEnabled", "()Z", "getAmpQueryEndpoint", "()Ljava/lang/String;", "getMetricsIngesterLambdaArn", "getOtlpContainerID", "getOtlpS3Bucket", "getPromEnabled", "getPromHost", "getPromPort", "()I", "getTsDbName", "getTsEnabled", "getTsRegion", "getTsTableName", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "signals.cloudbridge.v2.services.infra-core-api.jar-java17"})
public final class MeterConfig {
    @Nullable
    private final String promHost;
    private final int promPort;
    private final boolean promEnabled;
    @Nullable
    private final String tsTableName;
    @Nullable
    private final String tsDbName;
    @Nullable
    private final String tsRegion;
    private final boolean tsEnabled;
    private final boolean ampEnabled;
    @Nullable
    private final String ampQueryEndpoint;
    @Nullable
    private final String metricsIngesterLambdaArn;
    @Nullable
    private final String otlpS3Bucket;
    @Nullable
    private final String otlpContainerID;

    public MeterConfig(@Nullable String promHost, int promPort, boolean promEnabled, @Nullable String tsTableName, @Nullable String tsDbName, @Nullable String tsRegion, boolean tsEnabled, boolean ampEnabled, @Nullable String ampQueryEndpoint, @Nullable String metricsIngesterLambdaArn, @Nullable String otlpS3Bucket, @Nullable String otlpContainerID) {
        this.promHost = promHost;
        this.promPort = promPort;
        this.promEnabled = promEnabled;
        this.tsTableName = tsTableName;
        this.tsDbName = tsDbName;
        this.tsRegion = tsRegion;
        this.tsEnabled = tsEnabled;
        this.ampEnabled = ampEnabled;
        this.ampQueryEndpoint = ampQueryEndpoint;
        this.metricsIngesterLambdaArn = metricsIngesterLambdaArn;
        this.otlpS3Bucket = otlpS3Bucket;
        this.otlpContainerID = otlpContainerID;
    }

    public /* synthetic */ MeterConfig(String string, int n, boolean bl, String string2, String string3, String string4, boolean bl2, boolean bl3, String string5, String string6, String string7, String string8, int n2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n2 & 1) != 0) {
            string = "prom-prometheus";
        }
        if ((n2 & 2) != 0) {
            n = 9090;
        }
        if ((n2 & 4) != 0) {
            bl = false;
        }
        if ((n2 & 8) != 0) {
            string2 = "";
        }
        if ((n2 & 0x10) != 0) {
            string3 = "";
        }
        if ((n2 & 0x20) != 0) {
            string4 = "";
        }
        if ((n2 & 0x40) != 0) {
            bl2 = false;
        }
        if ((n2 & 0x80) != 0) {
            bl3 = false;
        }
        if ((n2 & 0x100) != 0) {
            string5 = "";
        }
        if ((n2 & 0x200) != 0) {
            string6 = "";
        }
        if ((n2 & 0x400) != 0) {
            string7 = "";
        }
        if ((n2 & 0x800) != 0) {
            string8 = "";
        }
        this(string, n, bl, string2, string3, string4, bl2, bl3, string5, string6, string7, string8);
    }

    @Nullable
    public final String getPromHost() {
        return this.promHost;
    }

    public final int getPromPort() {
        return this.promPort;
    }

    public final boolean getPromEnabled() {
        return this.promEnabled;
    }

    @Nullable
    public final String getTsTableName() {
        return this.tsTableName;
    }

    @Nullable
    public final String getTsDbName() {
        return this.tsDbName;
    }

    @Nullable
    public final String getTsRegion() {
        return this.tsRegion;
    }

    public final boolean getTsEnabled() {
        return this.tsEnabled;
    }

    public final boolean getAmpEnabled() {
        return this.ampEnabled;
    }

    @Nullable
    public final String getAmpQueryEndpoint() {
        return this.ampQueryEndpoint;
    }

    @Nullable
    public final String getMetricsIngesterLambdaArn() {
        return this.metricsIngesterLambdaArn;
    }

    @Nullable
    public final String getOtlpS3Bucket() {
        return this.otlpS3Bucket;
    }

    @Nullable
    public final String getOtlpContainerID() {
        return this.otlpContainerID;
    }

    @Nullable
    public final String component1() {
        return this.promHost;
    }

    public final int component2() {
        return this.promPort;
    }

    public final boolean component3() {
        return this.promEnabled;
    }

    @Nullable
    public final String component4() {
        return this.tsTableName;
    }

    @Nullable
    public final String component5() {
        return this.tsDbName;
    }

    @Nullable
    public final String component6() {
        return this.tsRegion;
    }

    public final boolean component7() {
        return this.tsEnabled;
    }

    public final boolean component8() {
        return this.ampEnabled;
    }

    @Nullable
    public final String component9() {
        return this.ampQueryEndpoint;
    }

    @Nullable
    public final String component10() {
        return this.metricsIngesterLambdaArn;
    }

    @Nullable
    public final String component11() {
        return this.otlpS3Bucket;
    }

    @Nullable
    public final String component12() {
        return this.otlpContainerID;
    }

    @NotNull
    public final MeterConfig copy(@Nullable String promHost, int promPort, boolean promEnabled, @Nullable String tsTableName, @Nullable String tsDbName, @Nullable String tsRegion, boolean tsEnabled, boolean ampEnabled, @Nullable String ampQueryEndpoint, @Nullable String metricsIngesterLambdaArn, @Nullable String otlpS3Bucket, @Nullable String otlpContainerID) {
        return new MeterConfig(promHost, promPort, promEnabled, tsTableName, tsDbName, tsRegion, tsEnabled, ampEnabled, ampQueryEndpoint, metricsIngesterLambdaArn, otlpS3Bucket, otlpContainerID);
    }

    public static /* synthetic */ MeterConfig copy$default(MeterConfig meterConfig, String string, int n, boolean bl, String string2, String string3, String string4, boolean bl2, boolean bl3, String string5, String string6, String string7, String string8, int n2, Object object) {
        if ((n2 & 1) != 0) {
            string = meterConfig.promHost;
        }
        if ((n2 & 2) != 0) {
            n = meterConfig.promPort;
        }
        if ((n2 & 4) != 0) {
            bl = meterConfig.promEnabled;
        }
        if ((n2 & 8) != 0) {
            string2 = meterConfig.tsTableName;
        }
        if ((n2 & 0x10) != 0) {
            string3 = meterConfig.tsDbName;
        }
        if ((n2 & 0x20) != 0) {
            string4 = meterConfig.tsRegion;
        }
        if ((n2 & 0x40) != 0) {
            bl2 = meterConfig.tsEnabled;
        }
        if ((n2 & 0x80) != 0) {
            bl3 = meterConfig.ampEnabled;
        }
        if ((n2 & 0x100) != 0) {
            string5 = meterConfig.ampQueryEndpoint;
        }
        if ((n2 & 0x200) != 0) {
            string6 = meterConfig.metricsIngesterLambdaArn;
        }
        if ((n2 & 0x400) != 0) {
            string7 = meterConfig.otlpS3Bucket;
        }
        if ((n2 & 0x800) != 0) {
            string8 = meterConfig.otlpContainerID;
        }
        return meterConfig.copy(string, n, bl, string2, string3, string4, bl2, bl3, string5, string6, string7, string8);
    }

    @NotNull
    public String toString() {
        return "MeterConfig(promHost=" + this.promHost + ", promPort=" + this.promPort + ", promEnabled=" + this.promEnabled + ", tsTableName=" + this.tsTableName + ", tsDbName=" + this.tsDbName + ", tsRegion=" + this.tsRegion + ", tsEnabled=" + this.tsEnabled + ", ampEnabled=" + this.ampEnabled + ", ampQueryEndpoint=" + this.ampQueryEndpoint + ", metricsIngesterLambdaArn=" + this.metricsIngesterLambdaArn + ", otlpS3Bucket=" + this.otlpS3Bucket + ", otlpContainerID=" + this.otlpContainerID + ")";
    }

    public int hashCode() {
        int result = this.promHost == null ? 0 : this.promHost.hashCode();
        result = result * 31 + Integer.hashCode(this.promPort);
        result = result * 31 + Boolean.hashCode(this.promEnabled);
        result = result * 31 + (this.tsTableName == null ? 0 : this.tsTableName.hashCode());
        result = result * 31 + (this.tsDbName == null ? 0 : this.tsDbName.hashCode());
        result = result * 31 + (this.tsRegion == null ? 0 : this.tsRegion.hashCode());
        result = result * 31 + Boolean.hashCode(this.tsEnabled);
        result = result * 31 + Boolean.hashCode(this.ampEnabled);
        result = result * 31 + (this.ampQueryEndpoint == null ? 0 : this.ampQueryEndpoint.hashCode());
        result = result * 31 + (this.metricsIngesterLambdaArn == null ? 0 : this.metricsIngesterLambdaArn.hashCode());
        result = result * 31 + (this.otlpS3Bucket == null ? 0 : this.otlpS3Bucket.hashCode());
        result = result * 31 + (this.otlpContainerID == null ? 0 : this.otlpContainerID.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MeterConfig)) {
            return false;
        }
        MeterConfig meterConfig = (MeterConfig)other;
        if (!Intrinsics.areEqual((Object)this.promHost, (Object)meterConfig.promHost)) {
            return false;
        }
        if (this.promPort != meterConfig.promPort) {
            return false;
        }
        if (this.promEnabled != meterConfig.promEnabled) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.tsTableName, (Object)meterConfig.tsTableName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.tsDbName, (Object)meterConfig.tsDbName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.tsRegion, (Object)meterConfig.tsRegion)) {
            return false;
        }
        if (this.tsEnabled != meterConfig.tsEnabled) {
            return false;
        }
        if (this.ampEnabled != meterConfig.ampEnabled) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.ampQueryEndpoint, (Object)meterConfig.ampQueryEndpoint)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.metricsIngesterLambdaArn, (Object)meterConfig.metricsIngesterLambdaArn)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.otlpS3Bucket, (Object)meterConfig.otlpS3Bucket)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.otlpContainerID, (Object)meterConfig.otlpContainerID);
    }

    public MeterConfig() {
        this(null, 0, false, null, null, null, false, false, null, null, null, null, 4095, null);
    }
}

