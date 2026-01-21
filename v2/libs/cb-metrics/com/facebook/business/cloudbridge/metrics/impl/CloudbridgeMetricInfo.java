/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetricDimension
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.metrics.impl;

import com.facebook.business.cloudbridge.metrics.CloudbridgeMetricDimension;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0013"}, d2={"Lcom/facebook/business/cloudbridge/metrics/impl/CloudbridgeMetricInfo;", "", "name", "", "context", "(Ljava/lang/String;Ljava/lang/String;)V", "getContext", "()Ljava/lang/String;", "getName", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "signals.cloudbridge.v2.libs.cb-metrics.jar-java17"})
public final class CloudbridgeMetricInfo {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final String name;
    @Nullable
    private final String context;

    public CloudbridgeMetricInfo(@NotNull String name, @Nullable String context) {
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        this.name = name;
        this.context = context;
    }

    public /* synthetic */ CloudbridgeMetricInfo(String string, String string2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 2) != 0) {
            string2 = null;
        }
        this(string, string2);
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final String getContext() {
        return this.context;
    }

    @NotNull
    public final String component1() {
        return this.name;
    }

    @Nullable
    public final String component2() {
        return this.context;
    }

    @NotNull
    public final CloudbridgeMetricInfo copy(@NotNull String name, @Nullable String context) {
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        return new CloudbridgeMetricInfo(name, context);
    }

    public static /* synthetic */ CloudbridgeMetricInfo copy$default(CloudbridgeMetricInfo cloudbridgeMetricInfo, String string, String string2, int n, Object object) {
        if ((n & 1) != 0) {
            string = cloudbridgeMetricInfo.name;
        }
        if ((n & 2) != 0) {
            string2 = cloudbridgeMetricInfo.context;
        }
        return cloudbridgeMetricInfo.copy(string, string2);
    }

    @NotNull
    public String toString() {
        return "CloudbridgeMetricInfo(name=" + this.name + ", context=" + this.context + ")";
    }

    public int hashCode() {
        int result = this.name.hashCode();
        result = result * 31 + (this.context == null ? 0 : this.context.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CloudbridgeMetricInfo)) {
            return false;
        }
        CloudbridgeMetricInfo cloudbridgeMetricInfo = (CloudbridgeMetricInfo)other;
        if (!Intrinsics.areEqual((Object)this.name, (Object)cloudbridgeMetricInfo.name)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.context, (Object)cloudbridgeMetricInfo.context);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u0004*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007\u00a8\u0006\b"}, d2={"Lcom/facebook/business/cloudbridge/metrics/impl/CloudbridgeMetricInfo$Companion;", "", "()V", "forName", "Lcom/facebook/business/cloudbridge/metrics/impl/CloudbridgeMetricInfo;", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetricDimension;", "baseName", "", "signals.cloudbridge.v2.libs.cb-metrics.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final CloudbridgeMetricInfo forName(@NotNull CloudbridgeMetricDimension $this$forName, @NotNull String baseName) {
            Intrinsics.checkNotNullParameter((Object)$this$forName, (String)"<this>");
            Intrinsics.checkNotNullParameter((Object)baseName, (String)"baseName");
            String string = String.valueOf(StringsKt.first((CharSequence)$this$forName.name()));
            Intrinsics.checkNotNull((Object)string, (String)"null cannot be cast to non-null type java.lang.String");
            String string2 = string.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"toLowerCase(...)");
            return new CloudbridgeMetricInfo(baseName + "_" + string2, null, 2, null);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

