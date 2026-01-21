/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.collections.SetsKt
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.infra.core;

import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \u00132\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0013B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0006\u0010\u0007\u001a\u00020\bJ\u0006\u0010\t\u001a\u00020\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/ClusterType;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "isAws", "", "isGcp", "CBDEV", "SKAFFOLD", "AWS_EC2", "AWS_EKS", "AWS_APPRUNNER", "GCP_VM", "GCP_GKE", "AZURE_VM", "UNKNOWN", "Companion", "signals.cloudbridge.v2.services.infra-core-api.jar-java17"})
public final class ClusterType
extends Enum<ClusterType> {
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final String value;
    public static final /* enum */ ClusterType CBDEV;
    public static final /* enum */ ClusterType SKAFFOLD;
    public static final /* enum */ ClusterType AWS_EC2;
    public static final /* enum */ ClusterType AWS_EKS;
    public static final /* enum */ ClusterType AWS_APPRUNNER;
    public static final /* enum */ ClusterType GCP_VM;
    public static final /* enum */ ClusterType GCP_GKE;
    public static final /* enum */ ClusterType AZURE_VM;
    public static final /* enum */ ClusterType UNKNOWN;
    private static final /* synthetic */ ClusterType[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    private ClusterType(String value) {
        this.value = value;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    public final boolean isAws() {
        ClusterType[] clusterTypeArray = new ClusterType[]{AWS_EC2, AWS_APPRUNNER, AWS_EKS};
        return SetsKt.setOf((Object[])clusterTypeArray).contains((Object)this);
    }

    public final boolean isGcp() {
        ClusterType[] clusterTypeArray = new ClusterType[]{GCP_VM, GCP_GKE};
        return SetsKt.setOf((Object[])clusterTypeArray).contains((Object)this);
    }

    public static ClusterType[] values() {
        return (ClusterType[])$VALUES.clone();
    }

    public static ClusterType valueOf(String value) {
        return Enum.valueOf(ClusterType.class, value);
    }

    @NotNull
    public static EnumEntries<ClusterType> getEntries() {
        return $ENTRIES;
    }

    static {
        CBDEV = new ClusterType("cbvdev");
        SKAFFOLD = new ClusterType("local-dev");
        AWS_EC2 = new ClusterType("awsec2");
        AWS_EKS = new ClusterType("awseks");
        AWS_APPRUNNER = new ClusterType("aws_apprunner");
        GCP_VM = new ClusterType("gcpvm");
        GCP_GKE = new ClusterType("gcpgke");
        AZURE_VM = new ClusterType("azurevm");
        UNKNOWN = new ClusterType("unknown");
        $VALUES = clusterTypeArray = new ClusterType[]{ClusterType.CBDEV, ClusterType.SKAFFOLD, ClusterType.AWS_EC2, ClusterType.AWS_EKS, ClusterType.AWS_APPRUNNER, ClusterType.GCP_VM, ClusterType.GCP_GKE, ClusterType.AZURE_VM, ClusterType.UNKNOWN};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
        Companion = new Companion(null);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/ClusterType$Companion;", "", "()V", "fromString", "Lcom/facebook/business/cloudbridge/infra/core/ClusterType;", "value", "", "signals.cloudbridge.v2.services.infra-core-api.jar-java17"})
    @SourceDebugExtension(value={"SMAP\nClusterType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClusterType.kt\ncom/facebook/business/cloudbridge/infra/core/ClusterType$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,27:1\n295#2,2:28\n*S KotlinDebug\n*F\n+ 1 ClusterType.kt\ncom/facebook/business/cloudbridge/infra/core/ClusterType$Companion\n*L\n21#1:28,2\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final ClusterType fromString(@NotNull String value) {
            ClusterType clusterType;
            Object v0;
            block2: {
                Intrinsics.checkNotNullParameter((Object)value, (String)"value");
                Iterable $this$firstOrNull$iv = (Iterable)ClusterType.getEntries();
                boolean $i$f$firstOrNull = false;
                for (Object element$iv : $this$firstOrNull$iv) {
                    ClusterType it = (ClusterType)((Object)element$iv);
                    boolean bl = false;
                    if (!(StringsKt.equals((String)it.name(), (String)value, (boolean)true) || StringsKt.equals((String)it.getValue(), (String)value, (boolean)true))) continue;
                    v0 = element$iv;
                    break block2;
                }
                v0 = null;
            }
            if ((clusterType = (ClusterType)v0) == null) {
                clusterType = UNKNOWN;
            }
            return clusterType;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

