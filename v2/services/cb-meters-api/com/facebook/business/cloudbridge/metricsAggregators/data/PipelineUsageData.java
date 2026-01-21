/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.vertx.codegen.annotations.DataObject
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.metricsAggregators.data;

import com.facebook.business.cloudbridge.metricsAggregators.data.EventCounter;
import io.vertx.codegen.annotations.DataObject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0005\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/metricsAggregators/data/PipelineUsageData;", "", "()V", "DataDestUsageData", "DataSourceUsageData", "signals.cloudbridge.v2.services.cb-meters-api.jar-java17"})
public final class PipelineUsageData {

    @DataObject
    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\b\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004\u00a8\u0006\u0011"}, d2={"Lcom/facebook/business/cloudbridge/metricsAggregators/data/PipelineUsageData$DataDestUsageData;", "", "eventsSent", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;", "(Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;)V", "getEventsSent", "()Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;", "setEventsSent", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "signals.cloudbridge.v2.services.cb-meters-api.jar-java17"})
    public static final class DataDestUsageData {
        @NotNull
        private EventCounter eventsSent;

        public DataDestUsageData(@NotNull EventCounter eventsSent) {
            Intrinsics.checkNotNullParameter((Object)eventsSent, (String)"eventsSent");
            this.eventsSent = eventsSent;
        }

        @NotNull
        public final EventCounter getEventsSent() {
            return this.eventsSent;
        }

        public final void setEventsSent(@NotNull EventCounter eventCounter) {
            Intrinsics.checkNotNullParameter((Object)eventCounter, (String)"<set-?>");
            this.eventsSent = eventCounter;
        }

        @NotNull
        public final EventCounter component1() {
            return this.eventsSent;
        }

        @NotNull
        public final DataDestUsageData copy(@NotNull EventCounter eventsSent) {
            Intrinsics.checkNotNullParameter((Object)eventsSent, (String)"eventsSent");
            return new DataDestUsageData(eventsSent);
        }

        public static /* synthetic */ DataDestUsageData copy$default(DataDestUsageData dataDestUsageData, EventCounter eventCounter, int n, Object object) {
            if ((n & 1) != 0) {
                eventCounter = dataDestUsageData.eventsSent;
            }
            return dataDestUsageData.copy(eventCounter);
        }

        @NotNull
        public String toString() {
            return "DataDestUsageData(eventsSent=" + this.eventsSent + ")";
        }

        public int hashCode() {
            return this.eventsSent.hashCode();
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DataDestUsageData)) {
                return false;
            }
            DataDestUsageData dataDestUsageData = (DataDestUsageData)other;
            return Intrinsics.areEqual((Object)this.eventsSent, (Object)dataDestUsageData.eventsSent);
        }
    }

    @DataObject
    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\b\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004\u00a8\u0006\u0011"}, d2={"Lcom/facebook/business/cloudbridge/metricsAggregators/data/PipelineUsageData$DataSourceUsageData;", "", "eventsReceived", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;", "(Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;)V", "getEventsReceived", "()Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;", "setEventsReceived", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "signals.cloudbridge.v2.services.cb-meters-api.jar-java17"})
    public static final class DataSourceUsageData {
        @NotNull
        private EventCounter eventsReceived;

        public DataSourceUsageData(@NotNull EventCounter eventsReceived) {
            Intrinsics.checkNotNullParameter((Object)eventsReceived, (String)"eventsReceived");
            this.eventsReceived = eventsReceived;
        }

        @NotNull
        public final EventCounter getEventsReceived() {
            return this.eventsReceived;
        }

        public final void setEventsReceived(@NotNull EventCounter eventCounter) {
            Intrinsics.checkNotNullParameter((Object)eventCounter, (String)"<set-?>");
            this.eventsReceived = eventCounter;
        }

        @NotNull
        public final EventCounter component1() {
            return this.eventsReceived;
        }

        @NotNull
        public final DataSourceUsageData copy(@NotNull EventCounter eventsReceived) {
            Intrinsics.checkNotNullParameter((Object)eventsReceived, (String)"eventsReceived");
            return new DataSourceUsageData(eventsReceived);
        }

        public static /* synthetic */ DataSourceUsageData copy$default(DataSourceUsageData dataSourceUsageData, EventCounter eventCounter, int n, Object object) {
            if ((n & 1) != 0) {
                eventCounter = dataSourceUsageData.eventsReceived;
            }
            return dataSourceUsageData.copy(eventCounter);
        }

        @NotNull
        public String toString() {
            return "DataSourceUsageData(eventsReceived=" + this.eventsReceived + ")";
        }

        public int hashCode() {
            return this.eventsReceived.hashCode();
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DataSourceUsageData)) {
                return false;
            }
            DataSourceUsageData dataSourceUsageData = (DataSourceUsageData)other;
            return Intrinsics.areEqual((Object)this.eventsReceived, (Object)dataSourceUsageData.eventsReceived);
        }
    }
}

