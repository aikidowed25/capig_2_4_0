/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/FirehoseConfig;", "", "deliveryStreamName", "", "region", "(Ljava/lang/String;Ljava/lang/String;)V", "getDeliveryStreamName", "()Ljava/lang/String;", "getRegion", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.services.cb-data-ingestion-api.firehose-core-api.jar-java17"})
public final class FirehoseConfig {
    @Nullable
    private final String deliveryStreamName;
    @NotNull
    private final String region;

    public FirehoseConfig(@Nullable String deliveryStreamName, @NotNull String region) {
        Intrinsics.checkNotNullParameter((Object)region, (String)"region");
        this.deliveryStreamName = deliveryStreamName;
        this.region = region;
    }

    @Nullable
    public final String getDeliveryStreamName() {
        return this.deliveryStreamName;
    }

    @NotNull
    public final String getRegion() {
        return this.region;
    }

    @Nullable
    public final String component1() {
        return this.deliveryStreamName;
    }

    @NotNull
    public final String component2() {
        return this.region;
    }

    @NotNull
    public final FirehoseConfig copy(@Nullable String deliveryStreamName, @NotNull String region) {
        Intrinsics.checkNotNullParameter((Object)region, (String)"region");
        return new FirehoseConfig(deliveryStreamName, region);
    }

    public static /* synthetic */ FirehoseConfig copy$default(FirehoseConfig firehoseConfig, String string, String string2, int n, Object object) {
        if ((n & 1) != 0) {
            string = firehoseConfig.deliveryStreamName;
        }
        if ((n & 2) != 0) {
            string2 = firehoseConfig.region;
        }
        return firehoseConfig.copy(string, string2);
    }

    @NotNull
    public String toString() {
        return "FirehoseConfig(deliveryStreamName=" + this.deliveryStreamName + ", region=" + this.region + ")";
    }

    public int hashCode() {
        int result = this.deliveryStreamName == null ? 0 : this.deliveryStreamName.hashCode();
        result = result * 31 + this.region.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FirehoseConfig)) {
            return false;
        }
        FirehoseConfig firehoseConfig = (FirehoseConfig)other;
        if (!Intrinsics.areEqual((Object)this.deliveryStreamName, (Object)firehoseConfig.deliveryStreamName)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.region, (Object)firehoseConfig.region);
    }
}

