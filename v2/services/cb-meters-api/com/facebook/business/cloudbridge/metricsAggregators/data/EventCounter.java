/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.vertx.codegen.annotations.DataObject
 *  io.vertx.core.json.JsonObject
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.metricsAggregators.data;

import io.vertx.codegen.annotations.DataObject;
import io.vertx.core.json.JsonObject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@DataObject
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\b\u0010\u0014\u001a\u00020\u0015H\u0002J\b\u0010\u0016\u001a\u00020\u0017H\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t\u00a8\u0006\u0018"}, d2={"Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;", "", "count", "", "timestamp", "(JJ)V", "getCount", "()J", "setCount", "(J)V", "getTimestamp", "setTimestamp", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toJson", "Lio/vertx/core/json/JsonObject;", "toString", "", "signals.cloudbridge.v2.services.cb-meters-api.jar-java17"})
public final class EventCounter {
    private long count;
    private long timestamp;

    public EventCounter(long count, long timestamp) {
        this.count = count;
        this.timestamp = timestamp;
    }

    public /* synthetic */ EventCounter(long l, long l2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            l = 0L;
        }
        if ((n & 2) != 0) {
            l2 = 0L;
        }
        this(l, l2);
    }

    public final long getCount() {
        return this.count;
    }

    public final void setCount(long l) {
        this.count = l;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final void setTimestamp(long l) {
        this.timestamp = l;
    }

    private final JsonObject toJson() {
        JsonObject jsonObject = JsonObject.mapFrom((Object)this);
        Intrinsics.checkNotNullExpressionValue((Object)jsonObject, (String)"mapFrom(...)");
        return jsonObject;
    }

    @NotNull
    public String toString() {
        String string = this.toJson().encode();
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"encode(...)");
        return string;
    }

    public final long component1() {
        return this.count;
    }

    public final long component2() {
        return this.timestamp;
    }

    @NotNull
    public final EventCounter copy(long count, long timestamp) {
        return new EventCounter(count, timestamp);
    }

    public static /* synthetic */ EventCounter copy$default(EventCounter eventCounter, long l, long l2, int n, Object object) {
        if ((n & 1) != 0) {
            l = eventCounter.count;
        }
        if ((n & 2) != 0) {
            l2 = eventCounter.timestamp;
        }
        return eventCounter.copy(l, l2);
    }

    public int hashCode() {
        int result = Long.hashCode(this.count);
        result = result * 31 + Long.hashCode(this.timestamp);
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EventCounter)) {
            return false;
        }
        EventCounter eventCounter = (EventCounter)other;
        if (this.count != eventCounter.count) {
            return false;
        }
        return this.timestamp == eventCounter.timestamp;
    }

    public EventCounter() {
        this(0L, 0L, 3, null);
    }
}

