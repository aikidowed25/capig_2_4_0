/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonInclude
 *  com.fasterxml.jackson.annotation.JsonInclude$Include
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.pipeline.source.ahSdk;

import com.facebook.business.cloudbridge.pipeline.source.ahSdk.CoarseConversionValue;
import com.facebook.business.cloudbridge.pipeline.source.ahSdk.SkanEvent;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@JsonInclude(value=JsonInclude.Include.NON_NULL)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u000e\b\u0001\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0006H\u00c6\u0003J#\u0010\u000e\u001a\u00020\u00002\u000e\b\u0003\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u0006H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0016"}, d2={"Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/CoarseCVRule;", "", "events", "", "Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/SkanEvent;", "coarseCv", "Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/CoarseConversionValue;", "(Ljava/util/List;Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/CoarseConversionValue;)V", "getCoarseCv", "()Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/CoarseConversionValue;", "getEvents", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "signals.cloudbridge.v2.pipeline.sources.pipeline-sources-common.jar-java17"})
public final class CoarseCVRule {
    @NotNull
    private final List<SkanEvent> events;
    @NotNull
    private final CoarseConversionValue coarseCv;

    public CoarseCVRule(@JsonProperty(value="events") @NotNull List<SkanEvent> events, @JsonProperty(value="coarse_cv") @NotNull CoarseConversionValue coarseCv) {
        Intrinsics.checkNotNullParameter(events, (String)"events");
        Intrinsics.checkNotNullParameter((Object)((Object)coarseCv), (String)"coarseCv");
        this.events = events;
        this.coarseCv = coarseCv;
    }

    @NotNull
    public final List<SkanEvent> getEvents() {
        return this.events;
    }

    @NotNull
    public final CoarseConversionValue getCoarseCv() {
        return this.coarseCv;
    }

    @NotNull
    public final List<SkanEvent> component1() {
        return this.events;
    }

    @NotNull
    public final CoarseConversionValue component2() {
        return this.coarseCv;
    }

    @NotNull
    public final CoarseCVRule copy(@JsonProperty(value="events") @NotNull List<SkanEvent> events, @JsonProperty(value="coarse_cv") @NotNull CoarseConversionValue coarseCv) {
        Intrinsics.checkNotNullParameter(events, (String)"events");
        Intrinsics.checkNotNullParameter((Object)((Object)coarseCv), (String)"coarseCv");
        return new CoarseCVRule(events, coarseCv);
    }

    public static /* synthetic */ CoarseCVRule copy$default(CoarseCVRule coarseCVRule, List list, CoarseConversionValue coarseConversionValue, int n, Object object) {
        if ((n & 1) != 0) {
            list = coarseCVRule.events;
        }
        if ((n & 2) != 0) {
            coarseConversionValue = coarseCVRule.coarseCv;
        }
        return coarseCVRule.copy(list, coarseConversionValue);
    }

    @NotNull
    public String toString() {
        return "CoarseCVRule(events=" + this.events + ", coarseCv=" + this.coarseCv + ")";
    }

    public int hashCode() {
        int result = ((Object)this.events).hashCode();
        result = result * 31 + this.coarseCv.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CoarseCVRule)) {
            return false;
        }
        CoarseCVRule coarseCVRule = (CoarseCVRule)other;
        if (!Intrinsics.areEqual(this.events, coarseCVRule.events)) {
            return false;
        }
        return this.coarseCv == coarseCVRule.coarseCv;
    }
}

