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
package com.facebook.business.cloudbridge.infra.core;

import com.facebook.business.cloudbridge.infra.core.BuildType;
import com.facebook.business.cloudbridge.infra.core.ClusterType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b*\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u00a5\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0012\u00a2\u0006\u0002\u0010\u0016J\t\u0010)\u001a\u00020\u0003H\u00c6\u0003J\t\u0010*\u001a\u00020\u0003H\u00c6\u0003J\t\u0010+\u001a\u00020\u0003H\u00c6\u0003J\t\u0010,\u001a\u00020\u0003H\u00c6\u0003J\t\u0010-\u001a\u00020\u0012H\u00c6\u0003J\t\u0010.\u001a\u00020\u0012H\u00c6\u0003J\t\u0010/\u001a\u00020\u0012H\u00c6\u0003J\t\u00100\u001a\u00020\u0012H\u00c6\u0003J\t\u00101\u001a\u00020\u0005H\u00c6\u0003J\t\u00102\u001a\u00020\u0003H\u00c6\u0003J\t\u00103\u001a\u00020\u0003H\u00c6\u0003J\t\u00104\u001a\u00020\u0003H\u00c6\u0003J\t\u00105\u001a\u00020\u0003H\u00c6\u0003J\t\u00106\u001a\u00020\u000bH\u00c6\u0003J\t\u00107\u001a\u00020\u0003H\u00c6\u0003J\t\u00108\u001a\u00020\u0003H\u00c6\u0003J\u00a9\u0001\u00109\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0012H\u00c6\u0001J\u0013\u0010:\u001a\u00020\u00122\b\u0010;\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010<\u001a\u00020=H\u00d6\u0001J\t\u0010>\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\f\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u000e\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0011\u0010\t\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u0018R\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0018R\u0011\u0010\u0013\u001a\u00020\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\"R\u0011\u0010\u0014\u001a\u00020\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\"R\u0011\u0010\u0011\u001a\u00020\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010\"R\u0011\u0010\r\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0018R\u0011\u0010\u0015\u001a\u00020\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010\"R\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0018R\u0011\u0010\u000f\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0018R\u0011\u0010\u0010\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0018\u00a8\u0006?"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "", "instanceId", "", "clusterType", "Lcom/facebook/business/cloudbridge/infra/core/ClusterType;", "clusterRegion", "instanceType", "projectID", "clusterName", "buildType", "Lcom/facebook/business/cloudbridge/infra/core/BuildType;", "appVersion", "mainStackName", "clusterKeyId", "shortInstanceId", "topDiff", "liteMetricsEnabled", "", "isQueueConsumer", "isQueueEnabled", "pixelAgnosticEnabled", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/infra/core/ClusterType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/infra/core/BuildType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZ)V", "getAppVersion", "()Ljava/lang/String;", "getBuildType", "()Lcom/facebook/business/cloudbridge/infra/core/BuildType;", "getClusterKeyId", "getClusterName", "getClusterRegion", "getClusterType", "()Lcom/facebook/business/cloudbridge/infra/core/ClusterType;", "getInstanceId", "getInstanceType", "()Z", "getLiteMetricsEnabled", "getMainStackName", "getPixelAgnosticEnabled", "getProjectID", "getShortInstanceId", "getTopDiff", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.services.infra-core-api.jar-java17"})
public final class ClusterMetadata {
    @NotNull
    private final String instanceId;
    @NotNull
    private final ClusterType clusterType;
    @NotNull
    private final String clusterRegion;
    @NotNull
    private final String instanceType;
    @NotNull
    private final String projectID;
    @NotNull
    private final String clusterName;
    @NotNull
    private final BuildType buildType;
    @NotNull
    private final String appVersion;
    @NotNull
    private final String mainStackName;
    @NotNull
    private final String clusterKeyId;
    @NotNull
    private final String shortInstanceId;
    @NotNull
    private final String topDiff;
    private final boolean liteMetricsEnabled;
    private final boolean isQueueConsumer;
    private final boolean isQueueEnabled;
    private final boolean pixelAgnosticEnabled;

    public ClusterMetadata(@NotNull String instanceId, @NotNull ClusterType clusterType, @NotNull String clusterRegion, @NotNull String instanceType, @NotNull String projectID, @NotNull String clusterName, @NotNull BuildType buildType, @NotNull String appVersion, @NotNull String mainStackName, @NotNull String clusterKeyId, @NotNull String shortInstanceId, @NotNull String topDiff, boolean liteMetricsEnabled, boolean isQueueConsumer, boolean isQueueEnabled, boolean pixelAgnosticEnabled) {
        Intrinsics.checkNotNullParameter((Object)instanceId, (String)"instanceId");
        Intrinsics.checkNotNullParameter((Object)((Object)clusterType), (String)"clusterType");
        Intrinsics.checkNotNullParameter((Object)clusterRegion, (String)"clusterRegion");
        Intrinsics.checkNotNullParameter((Object)instanceType, (String)"instanceType");
        Intrinsics.checkNotNullParameter((Object)projectID, (String)"projectID");
        Intrinsics.checkNotNullParameter((Object)clusterName, (String)"clusterName");
        Intrinsics.checkNotNullParameter((Object)((Object)buildType), (String)"buildType");
        Intrinsics.checkNotNullParameter((Object)appVersion, (String)"appVersion");
        Intrinsics.checkNotNullParameter((Object)mainStackName, (String)"mainStackName");
        Intrinsics.checkNotNullParameter((Object)clusterKeyId, (String)"clusterKeyId");
        Intrinsics.checkNotNullParameter((Object)shortInstanceId, (String)"shortInstanceId");
        Intrinsics.checkNotNullParameter((Object)topDiff, (String)"topDiff");
        this.instanceId = instanceId;
        this.clusterType = clusterType;
        this.clusterRegion = clusterRegion;
        this.instanceType = instanceType;
        this.projectID = projectID;
        this.clusterName = clusterName;
        this.buildType = buildType;
        this.appVersion = appVersion;
        this.mainStackName = mainStackName;
        this.clusterKeyId = clusterKeyId;
        this.shortInstanceId = shortInstanceId;
        this.topDiff = topDiff;
        this.liteMetricsEnabled = liteMetricsEnabled;
        this.isQueueConsumer = isQueueConsumer;
        this.isQueueEnabled = isQueueEnabled;
        this.pixelAgnosticEnabled = pixelAgnosticEnabled;
    }

    public /* synthetic */ ClusterMetadata(String string, ClusterType clusterType, String string2, String string3, String string4, String string5, BuildType buildType, String string6, String string7, String string8, String string9, String string10, boolean bl, boolean bl2, boolean bl3, boolean bl4, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            string = "";
        }
        if ((n & 2) != 0) {
            clusterType = ClusterType.UNKNOWN;
        }
        if ((n & 4) != 0) {
            string2 = "unknown";
        }
        if ((n & 8) != 0) {
            string3 = "unknown";
        }
        if ((n & 0x10) != 0) {
            string4 = "";
        }
        if ((n & 0x20) != 0) {
            string5 = "";
        }
        if ((n & 0x40) != 0) {
            buildType = BuildType.UNKNOWN;
        }
        if ((n & 0x80) != 0) {
            string6 = "";
        }
        if ((n & 0x100) != 0) {
            string7 = "";
        }
        if ((n & 0x200) != 0) {
            string8 = "";
        }
        if ((n & 0x400) != 0) {
            string9 = "";
        }
        if ((n & 0x800) != 0) {
            string10 = "unknown";
        }
        if ((n & 0x1000) != 0) {
            bl = false;
        }
        if ((n & 0x2000) != 0) {
            bl2 = false;
        }
        if ((n & 0x4000) != 0) {
            bl3 = false;
        }
        if ((n & 0x8000) != 0) {
            bl4 = false;
        }
        this(string, clusterType, string2, string3, string4, string5, buildType, string6, string7, string8, string9, string10, bl, bl2, bl3, bl4);
    }

    @NotNull
    public final String getInstanceId() {
        return this.instanceId;
    }

    @NotNull
    public final ClusterType getClusterType() {
        return this.clusterType;
    }

    @NotNull
    public final String getClusterRegion() {
        return this.clusterRegion;
    }

    @NotNull
    public final String getInstanceType() {
        return this.instanceType;
    }

    @NotNull
    public final String getProjectID() {
        return this.projectID;
    }

    @NotNull
    public final String getClusterName() {
        return this.clusterName;
    }

    @NotNull
    public final BuildType getBuildType() {
        return this.buildType;
    }

    @NotNull
    public final String getAppVersion() {
        return this.appVersion;
    }

    @NotNull
    public final String getMainStackName() {
        return this.mainStackName;
    }

    @NotNull
    public final String getClusterKeyId() {
        return this.clusterKeyId;
    }

    @NotNull
    public final String getShortInstanceId() {
        return this.shortInstanceId;
    }

    @NotNull
    public final String getTopDiff() {
        return this.topDiff;
    }

    public final boolean getLiteMetricsEnabled() {
        return this.liteMetricsEnabled;
    }

    public final boolean isQueueConsumer() {
        return this.isQueueConsumer;
    }

    public final boolean isQueueEnabled() {
        return this.isQueueEnabled;
    }

    public final boolean getPixelAgnosticEnabled() {
        return this.pixelAgnosticEnabled;
    }

    @NotNull
    public final String component1() {
        return this.instanceId;
    }

    @NotNull
    public final ClusterType component2() {
        return this.clusterType;
    }

    @NotNull
    public final String component3() {
        return this.clusterRegion;
    }

    @NotNull
    public final String component4() {
        return this.instanceType;
    }

    @NotNull
    public final String component5() {
        return this.projectID;
    }

    @NotNull
    public final String component6() {
        return this.clusterName;
    }

    @NotNull
    public final BuildType component7() {
        return this.buildType;
    }

    @NotNull
    public final String component8() {
        return this.appVersion;
    }

    @NotNull
    public final String component9() {
        return this.mainStackName;
    }

    @NotNull
    public final String component10() {
        return this.clusterKeyId;
    }

    @NotNull
    public final String component11() {
        return this.shortInstanceId;
    }

    @NotNull
    public final String component12() {
        return this.topDiff;
    }

    public final boolean component13() {
        return this.liteMetricsEnabled;
    }

    public final boolean component14() {
        return this.isQueueConsumer;
    }

    public final boolean component15() {
        return this.isQueueEnabled;
    }

    public final boolean component16() {
        return this.pixelAgnosticEnabled;
    }

    @NotNull
    public final ClusterMetadata copy(@NotNull String instanceId, @NotNull ClusterType clusterType, @NotNull String clusterRegion, @NotNull String instanceType, @NotNull String projectID, @NotNull String clusterName, @NotNull BuildType buildType, @NotNull String appVersion, @NotNull String mainStackName, @NotNull String clusterKeyId, @NotNull String shortInstanceId, @NotNull String topDiff, boolean liteMetricsEnabled, boolean isQueueConsumer, boolean isQueueEnabled, boolean pixelAgnosticEnabled) {
        Intrinsics.checkNotNullParameter((Object)instanceId, (String)"instanceId");
        Intrinsics.checkNotNullParameter((Object)((Object)clusterType), (String)"clusterType");
        Intrinsics.checkNotNullParameter((Object)clusterRegion, (String)"clusterRegion");
        Intrinsics.checkNotNullParameter((Object)instanceType, (String)"instanceType");
        Intrinsics.checkNotNullParameter((Object)projectID, (String)"projectID");
        Intrinsics.checkNotNullParameter((Object)clusterName, (String)"clusterName");
        Intrinsics.checkNotNullParameter((Object)((Object)buildType), (String)"buildType");
        Intrinsics.checkNotNullParameter((Object)appVersion, (String)"appVersion");
        Intrinsics.checkNotNullParameter((Object)mainStackName, (String)"mainStackName");
        Intrinsics.checkNotNullParameter((Object)clusterKeyId, (String)"clusterKeyId");
        Intrinsics.checkNotNullParameter((Object)shortInstanceId, (String)"shortInstanceId");
        Intrinsics.checkNotNullParameter((Object)topDiff, (String)"topDiff");
        return new ClusterMetadata(instanceId, clusterType, clusterRegion, instanceType, projectID, clusterName, buildType, appVersion, mainStackName, clusterKeyId, shortInstanceId, topDiff, liteMetricsEnabled, isQueueConsumer, isQueueEnabled, pixelAgnosticEnabled);
    }

    public static /* synthetic */ ClusterMetadata copy$default(ClusterMetadata clusterMetadata, String string, ClusterType clusterType, String string2, String string3, String string4, String string5, BuildType buildType, String string6, String string7, String string8, String string9, String string10, boolean bl, boolean bl2, boolean bl3, boolean bl4, int n, Object object) {
        if ((n & 1) != 0) {
            string = clusterMetadata.instanceId;
        }
        if ((n & 2) != 0) {
            clusterType = clusterMetadata.clusterType;
        }
        if ((n & 4) != 0) {
            string2 = clusterMetadata.clusterRegion;
        }
        if ((n & 8) != 0) {
            string3 = clusterMetadata.instanceType;
        }
        if ((n & 0x10) != 0) {
            string4 = clusterMetadata.projectID;
        }
        if ((n & 0x20) != 0) {
            string5 = clusterMetadata.clusterName;
        }
        if ((n & 0x40) != 0) {
            buildType = clusterMetadata.buildType;
        }
        if ((n & 0x80) != 0) {
            string6 = clusterMetadata.appVersion;
        }
        if ((n & 0x100) != 0) {
            string7 = clusterMetadata.mainStackName;
        }
        if ((n & 0x200) != 0) {
            string8 = clusterMetadata.clusterKeyId;
        }
        if ((n & 0x400) != 0) {
            string9 = clusterMetadata.shortInstanceId;
        }
        if ((n & 0x800) != 0) {
            string10 = clusterMetadata.topDiff;
        }
        if ((n & 0x1000) != 0) {
            bl = clusterMetadata.liteMetricsEnabled;
        }
        if ((n & 0x2000) != 0) {
            bl2 = clusterMetadata.isQueueConsumer;
        }
        if ((n & 0x4000) != 0) {
            bl3 = clusterMetadata.isQueueEnabled;
        }
        if ((n & 0x8000) != 0) {
            bl4 = clusterMetadata.pixelAgnosticEnabled;
        }
        return clusterMetadata.copy(string, clusterType, string2, string3, string4, string5, buildType, string6, string7, string8, string9, string10, bl, bl2, bl3, bl4);
    }

    @NotNull
    public String toString() {
        return "ClusterMetadata(instanceId=" + this.instanceId + ", clusterType=" + this.clusterType + ", clusterRegion=" + this.clusterRegion + ", instanceType=" + this.instanceType + ", projectID=" + this.projectID + ", clusterName=" + this.clusterName + ", buildType=" + this.buildType + ", appVersion=" + this.appVersion + ", mainStackName=" + this.mainStackName + ", clusterKeyId=" + this.clusterKeyId + ", shortInstanceId=" + this.shortInstanceId + ", topDiff=" + this.topDiff + ", liteMetricsEnabled=" + this.liteMetricsEnabled + ", isQueueConsumer=" + this.isQueueConsumer + ", isQueueEnabled=" + this.isQueueEnabled + ", pixelAgnosticEnabled=" + this.pixelAgnosticEnabled + ")";
    }

    public int hashCode() {
        int result = this.instanceId.hashCode();
        result = result * 31 + this.clusterType.hashCode();
        result = result * 31 + this.clusterRegion.hashCode();
        result = result * 31 + this.instanceType.hashCode();
        result = result * 31 + this.projectID.hashCode();
        result = result * 31 + this.clusterName.hashCode();
        result = result * 31 + this.buildType.hashCode();
        result = result * 31 + this.appVersion.hashCode();
        result = result * 31 + this.mainStackName.hashCode();
        result = result * 31 + this.clusterKeyId.hashCode();
        result = result * 31 + this.shortInstanceId.hashCode();
        result = result * 31 + this.topDiff.hashCode();
        result = result * 31 + Boolean.hashCode(this.liteMetricsEnabled);
        result = result * 31 + Boolean.hashCode(this.isQueueConsumer);
        result = result * 31 + Boolean.hashCode(this.isQueueEnabled);
        result = result * 31 + Boolean.hashCode(this.pixelAgnosticEnabled);
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClusterMetadata)) {
            return false;
        }
        ClusterMetadata clusterMetadata = (ClusterMetadata)other;
        if (!Intrinsics.areEqual((Object)this.instanceId, (Object)clusterMetadata.instanceId)) {
            return false;
        }
        if (this.clusterType != clusterMetadata.clusterType) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.clusterRegion, (Object)clusterMetadata.clusterRegion)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.instanceType, (Object)clusterMetadata.instanceType)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.projectID, (Object)clusterMetadata.projectID)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.clusterName, (Object)clusterMetadata.clusterName)) {
            return false;
        }
        if (this.buildType != clusterMetadata.buildType) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.appVersion, (Object)clusterMetadata.appVersion)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.mainStackName, (Object)clusterMetadata.mainStackName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.clusterKeyId, (Object)clusterMetadata.clusterKeyId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.shortInstanceId, (Object)clusterMetadata.shortInstanceId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.topDiff, (Object)clusterMetadata.topDiff)) {
            return false;
        }
        if (this.liteMetricsEnabled != clusterMetadata.liteMetricsEnabled) {
            return false;
        }
        if (this.isQueueConsumer != clusterMetadata.isQueueConsumer) {
            return false;
        }
        if (this.isQueueEnabled != clusterMetadata.isQueueEnabled) {
            return false;
        }
        return this.pixelAgnosticEnabled == clusterMetadata.pixelAgnosticEnabled;
    }

    public ClusterMetadata() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, 65535, null);
    }
}

