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

import com.facebook.business.cloudbridge.pipeline.source.ahSdk.SkanEventValue;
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
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0003\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0007J\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\u0011\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u00c6\u0003J%\u0010\u0010\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\u0010\b\u0003\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\t\u0010\u0016\u001a\u00020\u0003H\u00d6\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u00a8\u0006\u0017"}, d2={"Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/SkanEvent;", "", "eventName", "", "values", "", "Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/SkanEventValue;", "(Ljava/lang/String;Ljava/util/List;)V", "getEventName", "()Ljava/lang/String;", "setEventName", "(Ljava/lang/String;)V", "getValues", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.pipeline.sources.pipeline-sources-common.jar-java17"})
public final class SkanEvent {
    @NotNull
    private String eventName;
    @Nullable
    private final List<SkanEventValue> values;

    public SkanEvent(@JsonProperty(value="event_name") @NotNull String eventName, @JsonProperty(value="values") @Nullable List<SkanEventValue> values) {
        Intrinsics.checkNotNullParameter((Object)eventName, (String)"eventName");
        this.eventName = eventName;
        this.values = values;
    }

    public /* synthetic */ SkanEvent(String string, List list, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 2) != 0) {
            list = null;
        }
        this(string, list);
    }

    @NotNull
    public final String getEventName() {
        return this.eventName;
    }

    public final void setEventName(@NotNull String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"<set-?>");
        this.eventName = string;
    }

    @Nullable
    public final List<SkanEventValue> getValues() {
        return this.values;
    }

    @NotNull
    public final String component1() {
        return this.eventName;
    }

    @Nullable
    public final List<SkanEventValue> component2() {
        return this.values;
    }

    @NotNull
    public final SkanEvent copy(@JsonProperty(value="event_name") @NotNull String eventName, @JsonProperty(value="values") @Nullable List<SkanEventValue> values) {
        Intrinsics.checkNotNullParameter((Object)eventName, (String)"eventName");
        return new SkanEvent(eventName, values);
    }

    public static /* synthetic */ SkanEvent copy$default(SkanEvent skanEvent, String string, List list, int n, Object object) {
        if ((n & 1) != 0) {
            string = skanEvent.eventName;
        }
        if ((n & 2) != 0) {
            list = skanEvent.values;
        }
        return skanEvent.copy(string, list);
    }

    @NotNull
    public String toString() {
        return "SkanEvent(eventName=" + this.eventName + ", values=" + this.values + ")";
    }

    public int hashCode() {
        int result = this.eventName.hashCode();
        result = result * 31 + (this.values == null ? 0 : ((Object)this.values).hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SkanEvent)) {
            return false;
        }
        SkanEvent skanEvent = (SkanEvent)other;
        if (!Intrinsics.areEqual((Object)this.eventName, (Object)skanEvent.eventName)) {
            return false;
        }
        return Intrinsics.areEqual(this.values, skanEvent.values);
    }
}

