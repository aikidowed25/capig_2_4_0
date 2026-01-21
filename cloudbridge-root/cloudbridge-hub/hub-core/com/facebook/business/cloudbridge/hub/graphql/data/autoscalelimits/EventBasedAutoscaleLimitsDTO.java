/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.data.autoscalelimits;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u000bJ\t\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0013J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\tH\u00c6\u0003\u00a2\u0006\u0002\u0010\u0016J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0013JH\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001\u00a2\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010#\u001a\u00020\u0005H\u00d6\u0001J\t\u0010$\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0018\u0010\u0013\u00a8\u0006%"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/autoscalelimits/EventBasedAutoscaleLimitsDTO;", "", "id", "", "maxEventPerSecond", "", "availableLimits", "", "peakEventPerSecond", "", "recommendedLimit", "(Ljava/lang/String;Ljava/lang/Integer;[ILjava/lang/Float;Ljava/lang/Integer;)V", "getAvailableLimits", "()[I", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "getMaxEventPerSecond", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPeakEventPerSecond", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getRecommendedLimit", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/Integer;[ILjava/lang/Float;Ljava/lang/Integer;)Lcom/facebook/business/cloudbridge/hub/graphql/data/autoscalelimits/EventBasedAutoscaleLimitsDTO;", "equals", "", "other", "hashCode", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class EventBasedAutoscaleLimitsDTO {
    @NotNull
    private String id;
    @Nullable
    private final Integer maxEventPerSecond;
    @Nullable
    private final int[] availableLimits;
    @Nullable
    private final Float peakEventPerSecond;
    @Nullable
    private final Integer recommendedLimit;

    public EventBasedAutoscaleLimitsDTO(@NotNull String id, @Nullable Integer maxEventPerSecond, @Nullable int[] availableLimits, @Nullable Float peakEventPerSecond, @Nullable Integer recommendedLimit) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        this.id = id;
        this.maxEventPerSecond = maxEventPerSecond;
        this.availableLimits = availableLimits;
        this.peakEventPerSecond = peakEventPerSecond;
        this.recommendedLimit = recommendedLimit;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final void setId(@NotNull String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"<set-?>");
        this.id = string;
    }

    @Nullable
    public final Integer getMaxEventPerSecond() {
        return this.maxEventPerSecond;
    }

    @Nullable
    public final int[] getAvailableLimits() {
        return this.availableLimits;
    }

    @Nullable
    public final Float getPeakEventPerSecond() {
        return this.peakEventPerSecond;
    }

    @Nullable
    public final Integer getRecommendedLimit() {
        return this.recommendedLimit;
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    @Nullable
    public final Integer component2() {
        return this.maxEventPerSecond;
    }

    @Nullable
    public final int[] component3() {
        return this.availableLimits;
    }

    @Nullable
    public final Float component4() {
        return this.peakEventPerSecond;
    }

    @Nullable
    public final Integer component5() {
        return this.recommendedLimit;
    }

    @NotNull
    public final EventBasedAutoscaleLimitsDTO copy(@NotNull String id, @Nullable Integer maxEventPerSecond, @Nullable int[] availableLimits, @Nullable Float peakEventPerSecond, @Nullable Integer recommendedLimit) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        return new EventBasedAutoscaleLimitsDTO(id, maxEventPerSecond, availableLimits, peakEventPerSecond, recommendedLimit);
    }

    public static /* synthetic */ EventBasedAutoscaleLimitsDTO copy$default(EventBasedAutoscaleLimitsDTO eventBasedAutoscaleLimitsDTO, String string, Integer n, int[] nArray, Float f, Integer n2, int n3, Object object) {
        if ((n3 & 1) != 0) {
            string = eventBasedAutoscaleLimitsDTO.id;
        }
        if ((n3 & 2) != 0) {
            n = eventBasedAutoscaleLimitsDTO.maxEventPerSecond;
        }
        if ((n3 & 4) != 0) {
            nArray = eventBasedAutoscaleLimitsDTO.availableLimits;
        }
        if ((n3 & 8) != 0) {
            f = eventBasedAutoscaleLimitsDTO.peakEventPerSecond;
        }
        if ((n3 & 0x10) != 0) {
            n2 = eventBasedAutoscaleLimitsDTO.recommendedLimit;
        }
        return eventBasedAutoscaleLimitsDTO.copy(string, n, nArray, f, n2);
    }

    @NotNull
    public String toString() {
        return "EventBasedAutoscaleLimitsDTO(id=" + this.id + ", maxEventPerSecond=" + this.maxEventPerSecond + ", availableLimits=" + Arrays.toString(this.availableLimits) + ", peakEventPerSecond=" + this.peakEventPerSecond + ", recommendedLimit=" + this.recommendedLimit + ")";
    }

    public int hashCode() {
        int result2 = this.id.hashCode();
        result2 = result2 * 31 + (this.maxEventPerSecond == null ? 0 : ((Object)this.maxEventPerSecond).hashCode());
        result2 = result2 * 31 + (this.availableLimits == null ? 0 : Arrays.hashCode(this.availableLimits));
        result2 = result2 * 31 + (this.peakEventPerSecond == null ? 0 : ((Object)this.peakEventPerSecond).hashCode());
        result2 = result2 * 31 + (this.recommendedLimit == null ? 0 : ((Object)this.recommendedLimit).hashCode());
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EventBasedAutoscaleLimitsDTO)) {
            return false;
        }
        EventBasedAutoscaleLimitsDTO eventBasedAutoscaleLimitsDTO = (EventBasedAutoscaleLimitsDTO)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)eventBasedAutoscaleLimitsDTO.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.maxEventPerSecond, (Object)eventBasedAutoscaleLimitsDTO.maxEventPerSecond)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.availableLimits, (Object)eventBasedAutoscaleLimitsDTO.availableLimits)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.peakEventPerSecond, (Object)eventBasedAutoscaleLimitsDTO.peakEventPerSecond)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.recommendedLimit, (Object)eventBasedAutoscaleLimitsDTO.recommendedLimit);
    }
}

