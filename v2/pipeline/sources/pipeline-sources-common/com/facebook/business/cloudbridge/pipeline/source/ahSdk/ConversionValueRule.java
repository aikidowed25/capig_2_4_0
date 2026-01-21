/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonInclude
 *  com.fasterxml.jackson.annotation.JsonInclude$Include
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.pipeline.source.ahSdk;

import com.facebook.business.cloudbridge.pipeline.source.ahSdk.SkanEvent;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@JsonInclude(value=JsonInclude.Include.NON_NULL)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0001\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\nJ\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0011J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0011JJ\u0010\u0019\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\u000e\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0003\u0010\u0007\u001a\u00020\u00032\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001\u00a2\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001e\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u001f\u001a\u00020 H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0015\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0013\u0010\u0011\u00a8\u0006!"}, d2={"Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/ConversionValueRule;", "", "conversionValue", "", "events", "", "Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/SkanEvent;", "lastConfigChangeTime", "minHrsPostInstall", "maxHrsPostInstall", "(ILjava/util/List;ILjava/lang/Integer;Ljava/lang/Integer;)V", "getConversionValue", "()I", "getEvents", "()Ljava/util/List;", "getLastConfigChangeTime", "getMaxHrsPostInstall", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMinHrsPostInstall", "component1", "component2", "component3", "component4", "component5", "copy", "(ILjava/util/List;ILjava/lang/Integer;Ljava/lang/Integer;)Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/ConversionValueRule;", "equals", "", "other", "hashCode", "toString", "", "signals.cloudbridge.v2.pipeline.sources.pipeline-sources-common.jar-java17"})
public final class ConversionValueRule {
    private final int conversionValue;
    @NotNull
    private final List<SkanEvent> events;
    private final int lastConfigChangeTime;
    @Nullable
    private final Integer minHrsPostInstall;
    @Nullable
    private final Integer maxHrsPostInstall;

    public ConversionValueRule(@JsonProperty(value="conversion_value") int conversionValue, @JsonProperty(value="events") @NotNull List<SkanEvent> events, @JsonProperty(value="update_time") int lastConfigChangeTime, @JsonProperty(value="min_hrs_post_install") @Nullable Integer minHrsPostInstall, @JsonProperty(value="max_hrs_post_install") @Nullable Integer maxHrsPostInstall) {
        Intrinsics.checkNotNullParameter(events, (String)"events");
        this.conversionValue = conversionValue;
        this.events = events;
        this.lastConfigChangeTime = lastConfigChangeTime;
        this.minHrsPostInstall = minHrsPostInstall;
        this.maxHrsPostInstall = maxHrsPostInstall;
    }

    public /* synthetic */ ConversionValueRule(int n, List list, int n2, Integer n3, Integer n4, int n5, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n5 & 8) != 0) {
            n3 = null;
        }
        if ((n5 & 0x10) != 0) {
            n4 = null;
        }
        this(n, list, n2, n3, n4);
    }

    public final int getConversionValue() {
        return this.conversionValue;
    }

    @NotNull
    public final List<SkanEvent> getEvents() {
        return this.events;
    }

    public final int getLastConfigChangeTime() {
        return this.lastConfigChangeTime;
    }

    @Nullable
    public final Integer getMinHrsPostInstall() {
        return this.minHrsPostInstall;
    }

    @Nullable
    public final Integer getMaxHrsPostInstall() {
        return this.maxHrsPostInstall;
    }

    public final int component1() {
        return this.conversionValue;
    }

    @NotNull
    public final List<SkanEvent> component2() {
        return this.events;
    }

    public final int component3() {
        return this.lastConfigChangeTime;
    }

    @Nullable
    public final Integer component4() {
        return this.minHrsPostInstall;
    }

    @Nullable
    public final Integer component5() {
        return this.maxHrsPostInstall;
    }

    @NotNull
    public final ConversionValueRule copy(@JsonProperty(value="conversion_value") int conversionValue, @JsonProperty(value="events") @NotNull List<SkanEvent> events, @JsonProperty(value="update_time") int lastConfigChangeTime, @JsonProperty(value="min_hrs_post_install") @Nullable Integer minHrsPostInstall, @JsonProperty(value="max_hrs_post_install") @Nullable Integer maxHrsPostInstall) {
        Intrinsics.checkNotNullParameter(events, (String)"events");
        return new ConversionValueRule(conversionValue, events, lastConfigChangeTime, minHrsPostInstall, maxHrsPostInstall);
    }

    public static /* synthetic */ ConversionValueRule copy$default(ConversionValueRule conversionValueRule, int n, List list, int n2, Integer n3, Integer n4, int n5, Object object) {
        if ((n5 & 1) != 0) {
            n = conversionValueRule.conversionValue;
        }
        if ((n5 & 2) != 0) {
            list = conversionValueRule.events;
        }
        if ((n5 & 4) != 0) {
            n2 = conversionValueRule.lastConfigChangeTime;
        }
        if ((n5 & 8) != 0) {
            n3 = conversionValueRule.minHrsPostInstall;
        }
        if ((n5 & 0x10) != 0) {
            n4 = conversionValueRule.maxHrsPostInstall;
        }
        return conversionValueRule.copy(n, list, n2, n3, n4);
    }

    @NotNull
    public String toString() {
        return "ConversionValueRule(conversionValue=" + this.conversionValue + ", events=" + this.events + ", lastConfigChangeTime=" + this.lastConfigChangeTime + ", minHrsPostInstall=" + this.minHrsPostInstall + ", maxHrsPostInstall=" + this.maxHrsPostInstall + ")";
    }

    public int hashCode() {
        int result = Integer.hashCode(this.conversionValue);
        result = result * 31 + ((Object)this.events).hashCode();
        result = result * 31 + Integer.hashCode(this.lastConfigChangeTime);
        result = result * 31 + (this.minHrsPostInstall == null ? 0 : ((Object)this.minHrsPostInstall).hashCode());
        result = result * 31 + (this.maxHrsPostInstall == null ? 0 : ((Object)this.maxHrsPostInstall).hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConversionValueRule)) {
            return false;
        }
        ConversionValueRule conversionValueRule = (ConversionValueRule)other;
        if (this.conversionValue != conversionValueRule.conversionValue) {
            return false;
        }
        if (!Intrinsics.areEqual(this.events, conversionValueRule.events)) {
            return false;
        }
        if (this.lastConfigChangeTime != conversionValueRule.lastConfigChangeTime) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.minHrsPostInstall, (Object)conversionValueRule.minHrsPostInstall)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.maxHrsPostInstall, (Object)conversionValueRule.maxHrsPostInstall);
    }
}

