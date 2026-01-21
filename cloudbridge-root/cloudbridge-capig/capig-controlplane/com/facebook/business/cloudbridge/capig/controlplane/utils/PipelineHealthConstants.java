/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.metricsAggregators.data.EventMetricsSummary
 *  com.facebook.business.cloudbridge.notification.Notification
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSeverity
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSubjectType
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.time.DurationKt
 *  kotlin.time.DurationUnit
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.utils;

import com.facebook.business.cloudbridge.metricsAggregators.data.EventMetricsSummary;
import com.facebook.business.cloudbridge.notification.Notification;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSeverity;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSubjectType;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u00c6\u0002\u0018\u00002\u00020\u0001:\b\u001c\u001d\u001e\u001f !\"#B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u0004X\u0086D\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0019\u0010\t\u001a\u00020\n\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u000e\u001a\u00020\n\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000f\u0010\fR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\u0018\u001a\u00020\u0019\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b\u0082\u0002\u000b\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b!\u00a8\u0006$"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/utils/PipelineHealthConstants;", "", "()V", "DROP_RATE_THRESHOLD", "", "getDROP_RATE_THRESHOLD", "()D", "ERROR_RATE_THRESHOLD", "getERROR_RATE_THRESHOLD", "METRICS_CACHE_EXPIRE_TTL", "Lkotlin/time/Duration;", "getMETRICS_CACHE_EXPIRE_TTL-UwyO8pc", "()J", "J", "METRICS_CACHE_REFRESH_TTL", "getMETRICS_CACHE_REFRESH_TTL-UwyO8pc", "RELEVANT_NOTIFICATION_SEVERITIES", "", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSeverity;", "getRELEVANT_NOTIFICATION_SEVERITIES", "()Ljava/util/List;", "RELEVANT_NOTIFICATION_TYPES", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSubjectType;", "getRELEVANT_NOTIFICATION_TYPES", "TIME_WINDOW", "", "getTIME_WINDOW", "()I", "MetricsData", "PipelineDiagnostics", "PipelineHealthFactorObj", "PipelineHealthFactors", "PipelineHealthLevel", "PipelineHealthLevelBoundary", "PipelineHealthLevelValue", "PipelineMetrics", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class PipelineHealthConstants {
    @NotNull
    public static final PipelineHealthConstants INSTANCE = new PipelineHealthConstants();
    private static final int TIME_WINDOW = (int)TimeUnit.DAYS.toMinutes(1L);
    private static final long METRICS_CACHE_REFRESH_TTL = DurationKt.toDuration((int)15, (DurationUnit)DurationUnit.MINUTES);
    private static final long METRICS_CACHE_EXPIRE_TTL = DurationKt.toDuration((int)30, (DurationUnit)DurationUnit.MINUTES);
    private static final double DROP_RATE_THRESHOLD = 0.2;
    private static final double ERROR_RATE_THRESHOLD = 0.05;
    @NotNull
    private static final List<NotificationSubjectType> RELEVANT_NOTIFICATION_TYPES;
    @NotNull
    private static final List<NotificationSeverity> RELEVANT_NOTIFICATION_SEVERITIES;

    private PipelineHealthConstants() {
    }

    public final int getTIME_WINDOW() {
        return TIME_WINDOW;
    }

    public final long getMETRICS_CACHE_REFRESH_TTL-UwyO8pc() {
        return METRICS_CACHE_REFRESH_TTL;
    }

    public final long getMETRICS_CACHE_EXPIRE_TTL-UwyO8pc() {
        return METRICS_CACHE_EXPIRE_TTL;
    }

    public final double getDROP_RATE_THRESHOLD() {
        return DROP_RATE_THRESHOLD;
    }

    public final double getERROR_RATE_THRESHOLD() {
        return ERROR_RATE_THRESHOLD;
    }

    @NotNull
    public final List<NotificationSubjectType> getRELEVANT_NOTIFICATION_TYPES() {
        return RELEVANT_NOTIFICATION_TYPES;
    }

    @NotNull
    public final List<NotificationSeverity> getRELEVANT_NOTIFICATION_SEVERITIES() {
        return RELEVANT_NOTIFICATION_SEVERITIES;
    }

    static {
        Object[] objectArray = new NotificationSubjectType[]{NotificationSubjectType.DATA_SOURCE, NotificationSubjectType.DATA_DESTINATION};
        RELEVANT_NOTIFICATION_TYPES = CollectionsKt.listOf((Object[])objectArray);
        objectArray = new NotificationSeverity[]{NotificationSeverity.ERROR, NotificationSeverity.WARNING};
        RELEVANT_NOTIFICATION_SEVERITIES = CollectionsKt.listOf((Object[])objectArray);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\u0002\u0010\u0006J\u0015\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u00c6\u0003J\u001f\u0010\n\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u00c6\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000e\u001a\u00020\u000fH\u00d6\u0001J\t\u0010\u0010\u001a\u00020\u0004H\u00d6\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\u0011"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/utils/PipelineHealthConstants$MetricsData;", "", "data", "", "", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventMetricsSummary;", "(Ljava/util/Map;)V", "getData", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
    public static final class MetricsData {
        @NotNull
        private final Map<String, EventMetricsSummary> data;

        public MetricsData(@NotNull Map<String, EventMetricsSummary> data) {
            Intrinsics.checkNotNullParameter(data, (String)"data");
            this.data = data;
        }

        @NotNull
        public final Map<String, EventMetricsSummary> getData() {
            return this.data;
        }

        @NotNull
        public final Map<String, EventMetricsSummary> component1() {
            return this.data;
        }

        @NotNull
        public final MetricsData copy(@NotNull Map<String, EventMetricsSummary> data) {
            Intrinsics.checkNotNullParameter(data, (String)"data");
            return new MetricsData(data);
        }

        public static /* synthetic */ MetricsData copy$default(MetricsData metricsData, Map map, int n, Object object) {
            if ((n & 1) != 0) {
                map = metricsData.data;
            }
            return metricsData.copy(map);
        }

        @NotNull
        public String toString() {
            return "MetricsData(data=" + this.data + ")";
        }

        public int hashCode() {
            return ((Object)this.data).hashCode();
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MetricsData)) {
                return false;
            }
            MetricsData metricsData = (MetricsData)other;
            return Intrinsics.areEqual(this.data, metricsData.data);
        }
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0018\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003\u0012\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003\u00a2\u0006\u0002\u0010\bJ\u001b\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003H\u00c6\u0003J\u001b\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003H\u00c6\u0003JA\u0010\u000e\u001a\u00020\u00002\u001a\b\u0002\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00032\u001a\b\u0002\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0004H\u00d6\u0001R#\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR#\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/utils/PipelineHealthConstants$PipelineDiagnostics;", "", "sourcesDiagnostics", "", "", "", "Lcom/facebook/business/cloudbridge/notification/Notification;", "destinationsDiagnostics", "(Ljava/util/Map;Ljava/util/Map;)V", "getDestinationsDiagnostics", "()Ljava/util/Map;", "getSourcesDiagnostics", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
    public static final class PipelineDiagnostics {
        @NotNull
        private final Map<String, List<Notification>> sourcesDiagnostics;
        @NotNull
        private final Map<String, List<Notification>> destinationsDiagnostics;

        public PipelineDiagnostics(@NotNull Map<String, ? extends List<Notification>> sourcesDiagnostics, @NotNull Map<String, ? extends List<Notification>> destinationsDiagnostics) {
            Intrinsics.checkNotNullParameter(sourcesDiagnostics, (String)"sourcesDiagnostics");
            Intrinsics.checkNotNullParameter(destinationsDiagnostics, (String)"destinationsDiagnostics");
            this.sourcesDiagnostics = sourcesDiagnostics;
            this.destinationsDiagnostics = destinationsDiagnostics;
        }

        @NotNull
        public final Map<String, List<Notification>> getSourcesDiagnostics() {
            return this.sourcesDiagnostics;
        }

        @NotNull
        public final Map<String, List<Notification>> getDestinationsDiagnostics() {
            return this.destinationsDiagnostics;
        }

        @NotNull
        public final Map<String, List<Notification>> component1() {
            return this.sourcesDiagnostics;
        }

        @NotNull
        public final Map<String, List<Notification>> component2() {
            return this.destinationsDiagnostics;
        }

        @NotNull
        public final PipelineDiagnostics copy(@NotNull Map<String, ? extends List<Notification>> sourcesDiagnostics, @NotNull Map<String, ? extends List<Notification>> destinationsDiagnostics) {
            Intrinsics.checkNotNullParameter(sourcesDiagnostics, (String)"sourcesDiagnostics");
            Intrinsics.checkNotNullParameter(destinationsDiagnostics, (String)"destinationsDiagnostics");
            return new PipelineDiagnostics(sourcesDiagnostics, destinationsDiagnostics);
        }

        public static /* synthetic */ PipelineDiagnostics copy$default(PipelineDiagnostics pipelineDiagnostics, Map map, Map map2, int n, Object object) {
            if ((n & 1) != 0) {
                map = pipelineDiagnostics.sourcesDiagnostics;
            }
            if ((n & 2) != 0) {
                map2 = pipelineDiagnostics.destinationsDiagnostics;
            }
            return pipelineDiagnostics.copy(map, map2);
        }

        @NotNull
        public String toString() {
            return "PipelineDiagnostics(sourcesDiagnostics=" + this.sourcesDiagnostics + ", destinationsDiagnostics=" + this.destinationsDiagnostics + ")";
        }

        public int hashCode() {
            int result = ((Object)this.sourcesDiagnostics).hashCode();
            result = result * 31 + ((Object)this.destinationsDiagnostics).hashCode();
            return result;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PipelineDiagnostics)) {
                return false;
            }
            PipelineDiagnostics pipelineDiagnostics = (PipelineDiagnostics)other;
            if (!Intrinsics.areEqual(this.sourcesDiagnostics, pipelineDiagnostics.sourcesDiagnostics)) {
                return false;
            }
            return Intrinsics.areEqual(this.destinationsDiagnostics, pipelineDiagnostics.destinationsDiagnostics);
        }
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005\u00a2\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/utils/PipelineHealthConstants$PipelineHealthFactorObj;", "", "key", "", "message", "Lkotlin/Function1;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "getKey", "()Ljava/lang/String;", "getMessage", "()Lkotlin/jvm/functions/Function1;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
    public static class PipelineHealthFactorObj {
        @NotNull
        private final String key;
        @NotNull
        private final Function1<String, String> message;

        public PipelineHealthFactorObj(@NotNull String key, @NotNull Function1<? super String, String> message) {
            Intrinsics.checkNotNullParameter((Object)key, (String)"key");
            Intrinsics.checkNotNullParameter(message, (String)"message");
            this.key = key;
            this.message = message;
        }

        @NotNull
        public final String getKey() {
            return this.key;
        }

        @NotNull
        public final Function1<String, String> getMessage() {
            return this.message;
        }
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\f\b\u00c6\u0002\u0018\u00002\u00020\u0001:\n\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\fB\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\r"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/utils/PipelineHealthConstants$PipelineHealthFactors;", "", "()V", "DESTINATION_DIAGNOSTIC", "HIGH_DROP_RATE", "HIGH_ERROR_RATE", "LOW_EMQ_SCORE", "NO_DESTINATION", "NO_RECENT_EVENTS_RECEIVED", "NO_RECENT_EVENTS_SENT", "NO_SOURCE", "SOURCE_DIAGNOSTIC", "UNAVAILABLE_EMQ_SCORE", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
    public static final class PipelineHealthFactors {
        @NotNull
        public static final PipelineHealthFactors INSTANCE = new PipelineHealthFactors();

        private PipelineHealthFactors() {
        }

        @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/utils/PipelineHealthConstants$PipelineHealthFactors$DESTINATION_DIAGNOSTIC;", "Lcom/facebook/business/cloudbridge/capig/controlplane/utils/PipelineHealthConstants$PipelineHealthFactorObj;", "()V", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
        public static final class DESTINATION_DIAGNOSTIC
        extends PipelineHealthFactorObj {
            @NotNull
            public static final DESTINATION_DIAGNOSTIC INSTANCE = new DESTINATION_DIAGNOSTIC();

            private DESTINATION_DIAGNOSTIC() {
                super("destination_diagnostic", (Function1<? super String, String>)((Function1)1.INSTANCE));
            }
        }

        @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/utils/PipelineHealthConstants$PipelineHealthFactors$HIGH_DROP_RATE;", "Lcom/facebook/business/cloudbridge/capig/controlplane/utils/PipelineHealthConstants$PipelineHealthFactorObj;", "()V", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
        public static final class HIGH_DROP_RATE
        extends PipelineHealthFactorObj {
            @NotNull
            public static final HIGH_DROP_RATE INSTANCE = new HIGH_DROP_RATE();

            private HIGH_DROP_RATE() {
                super("high_drop_rate", (Function1<? super String, String>)((Function1)1.INSTANCE));
            }
        }

        @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/utils/PipelineHealthConstants$PipelineHealthFactors$HIGH_ERROR_RATE;", "Lcom/facebook/business/cloudbridge/capig/controlplane/utils/PipelineHealthConstants$PipelineHealthFactorObj;", "()V", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
        public static final class HIGH_ERROR_RATE
        extends PipelineHealthFactorObj {
            @NotNull
            public static final HIGH_ERROR_RATE INSTANCE = new HIGH_ERROR_RATE();

            private HIGH_ERROR_RATE() {
                super("high_error_rate", (Function1<? super String, String>)((Function1)1.INSTANCE));
            }
        }

        @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/utils/PipelineHealthConstants$PipelineHealthFactors$LOW_EMQ_SCORE;", "Lcom/facebook/business/cloudbridge/capig/controlplane/utils/PipelineHealthConstants$PipelineHealthFactorObj;", "()V", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
        public static final class LOW_EMQ_SCORE
        extends PipelineHealthFactorObj {
            @NotNull
            public static final LOW_EMQ_SCORE INSTANCE = new LOW_EMQ_SCORE();

            private LOW_EMQ_SCORE() {
                super("low_emq_score", (Function1<? super String, String>)((Function1)1.INSTANCE));
            }
        }

        @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/utils/PipelineHealthConstants$PipelineHealthFactors$NO_DESTINATION;", "Lcom/facebook/business/cloudbridge/capig/controlplane/utils/PipelineHealthConstants$PipelineHealthFactorObj;", "()V", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
        public static final class NO_DESTINATION
        extends PipelineHealthFactorObj {
            @NotNull
            public static final NO_DESTINATION INSTANCE = new NO_DESTINATION();

            private NO_DESTINATION() {
                super("no_destination", (Function1<? super String, String>)((Function1)1.INSTANCE));
            }
        }

        @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/utils/PipelineHealthConstants$PipelineHealthFactors$NO_RECENT_EVENTS_RECEIVED;", "Lcom/facebook/business/cloudbridge/capig/controlplane/utils/PipelineHealthConstants$PipelineHealthFactorObj;", "()V", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
        public static final class NO_RECENT_EVENTS_RECEIVED
        extends PipelineHealthFactorObj {
            @NotNull
            public static final NO_RECENT_EVENTS_RECEIVED INSTANCE = new NO_RECENT_EVENTS_RECEIVED();

            private NO_RECENT_EVENTS_RECEIVED() {
                super("no_recent_events_received", (Function1<? super String, String>)((Function1)1.INSTANCE));
            }
        }

        @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/utils/PipelineHealthConstants$PipelineHealthFactors$NO_RECENT_EVENTS_SENT;", "Lcom/facebook/business/cloudbridge/capig/controlplane/utils/PipelineHealthConstants$PipelineHealthFactorObj;", "()V", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
        public static final class NO_RECENT_EVENTS_SENT
        extends PipelineHealthFactorObj {
            @NotNull
            public static final NO_RECENT_EVENTS_SENT INSTANCE = new NO_RECENT_EVENTS_SENT();

            private NO_RECENT_EVENTS_SENT() {
                super("no_recent_events_sent", (Function1<? super String, String>)((Function1)1.INSTANCE));
            }
        }

        @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/utils/PipelineHealthConstants$PipelineHealthFactors$NO_SOURCE;", "Lcom/facebook/business/cloudbridge/capig/controlplane/utils/PipelineHealthConstants$PipelineHealthFactorObj;", "()V", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
        public static final class NO_SOURCE
        extends PipelineHealthFactorObj {
            @NotNull
            public static final NO_SOURCE INSTANCE = new NO_SOURCE();

            private NO_SOURCE() {
                super("no_source", (Function1<? super String, String>)((Function1)1.INSTANCE));
            }
        }

        @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/utils/PipelineHealthConstants$PipelineHealthFactors$SOURCE_DIAGNOSTIC;", "Lcom/facebook/business/cloudbridge/capig/controlplane/utils/PipelineHealthConstants$PipelineHealthFactorObj;", "()V", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
        public static final class SOURCE_DIAGNOSTIC
        extends PipelineHealthFactorObj {
            @NotNull
            public static final SOURCE_DIAGNOSTIC INSTANCE = new SOURCE_DIAGNOSTIC();

            private SOURCE_DIAGNOSTIC() {
                super("source_diagnostic", (Function1<? super String, String>)((Function1)1.INSTANCE));
            }
        }

        @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/utils/PipelineHealthConstants$PipelineHealthFactors$UNAVAILABLE_EMQ_SCORE;", "Lcom/facebook/business/cloudbridge/capig/controlplane/utils/PipelineHealthConstants$PipelineHealthFactorObj;", "()V", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
        public static final class UNAVAILABLE_EMQ_SCORE
        extends PipelineHealthFactorObj {
            @NotNull
            public static final UNAVAILABLE_EMQ_SCORE INSTANCE = new UNAVAILABLE_EMQ_SCORE();

            private UNAVAILABLE_EMQ_SCORE() {
                super("unavailable_emq_score", (Function1<? super String, String>)((Function1)1.INSTANCE));
            }
        }
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005\u00a8\u0006\u0006"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/utils/PipelineHealthConstants$PipelineHealthLevel;", "", "(Ljava/lang/String;I)V", "LOW", "MEDIUM", "HIGH", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
    public static final class PipelineHealthLevel
    extends Enum<PipelineHealthLevel> {
        public static final /* enum */ PipelineHealthLevel LOW = new PipelineHealthLevel();
        public static final /* enum */ PipelineHealthLevel MEDIUM = new PipelineHealthLevel();
        public static final /* enum */ PipelineHealthLevel HIGH = new PipelineHealthLevel();
        private static final /* synthetic */ PipelineHealthLevel[] $VALUES;
        private static final /* synthetic */ EnumEntries $ENTRIES;

        public static PipelineHealthLevel[] values() {
            return (PipelineHealthLevel[])$VALUES.clone();
        }

        public static PipelineHealthLevel valueOf(String value) {
            return Enum.valueOf(PipelineHealthLevel.class, value);
        }

        @NotNull
        public static EnumEntries<PipelineHealthLevel> getEntries() {
            return $ENTRIES;
        }

        static {
            $VALUES = pipelineHealthLevelArray = new PipelineHealthLevel[]{PipelineHealthLevel.LOW, PipelineHealthLevel.MEDIUM, PipelineHealthLevel.HIGH};
            $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
        }
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/utils/PipelineHealthConstants$PipelineHealthLevelBoundary;", "", "()V", "HIGH", "", "LOW", "MAX", "MEDIUM", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
    public static final class PipelineHealthLevelBoundary {
        @NotNull
        public static final PipelineHealthLevelBoundary INSTANCE = new PipelineHealthLevelBoundary();
        public static final double LOW = 0.0;
        public static final double MEDIUM = 1.0;
        public static final double HIGH = 2.0;
        public static final double MAX = 3.0;

        private PipelineHealthLevelBoundary() {
        }
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/utils/PipelineHealthConstants$PipelineHealthLevelValue;", "", "()V", "HIGH", "", "LOW", "MEDIUM", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
    public static final class PipelineHealthLevelValue {
        @NotNull
        public static final PipelineHealthLevelValue INSTANCE = new PipelineHealthLevelValue();
        public static final double LOW = 0.5;
        public static final double MEDIUM = 1.5;
        public static final double HIGH = 2.5;

        private PipelineHealthLevelValue() {
        }
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\u0015\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005H\u00c6\u0003J\u0015\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005H\u00c6\u0003J?\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u00052\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005H\u00c6\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001J\t\u0010\u0017\u001a\u00020\u0006H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f\u00a8\u0006\u0018"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/utils/PipelineHealthConstants$PipelineMetrics;", "", "aggregateMetrics", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventMetricsSummary;", "sourcesMetrics", "", "", "destinationsMetrics", "(Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventMetricsSummary;Ljava/util/Map;Ljava/util/Map;)V", "getAggregateMetrics", "()Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventMetricsSummary;", "getDestinationsMetrics", "()Ljava/util/Map;", "getSourcesMetrics", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
    public static final class PipelineMetrics {
        @NotNull
        private final EventMetricsSummary aggregateMetrics;
        @NotNull
        private final Map<String, EventMetricsSummary> sourcesMetrics;
        @NotNull
        private final Map<String, EventMetricsSummary> destinationsMetrics;

        public PipelineMetrics(@NotNull EventMetricsSummary aggregateMetrics, @NotNull Map<String, EventMetricsSummary> sourcesMetrics, @NotNull Map<String, EventMetricsSummary> destinationsMetrics) {
            Intrinsics.checkNotNullParameter((Object)aggregateMetrics, (String)"aggregateMetrics");
            Intrinsics.checkNotNullParameter(sourcesMetrics, (String)"sourcesMetrics");
            Intrinsics.checkNotNullParameter(destinationsMetrics, (String)"destinationsMetrics");
            this.aggregateMetrics = aggregateMetrics;
            this.sourcesMetrics = sourcesMetrics;
            this.destinationsMetrics = destinationsMetrics;
        }

        @NotNull
        public final EventMetricsSummary getAggregateMetrics() {
            return this.aggregateMetrics;
        }

        @NotNull
        public final Map<String, EventMetricsSummary> getSourcesMetrics() {
            return this.sourcesMetrics;
        }

        @NotNull
        public final Map<String, EventMetricsSummary> getDestinationsMetrics() {
            return this.destinationsMetrics;
        }

        @NotNull
        public final EventMetricsSummary component1() {
            return this.aggregateMetrics;
        }

        @NotNull
        public final Map<String, EventMetricsSummary> component2() {
            return this.sourcesMetrics;
        }

        @NotNull
        public final Map<String, EventMetricsSummary> component3() {
            return this.destinationsMetrics;
        }

        @NotNull
        public final PipelineMetrics copy(@NotNull EventMetricsSummary aggregateMetrics, @NotNull Map<String, EventMetricsSummary> sourcesMetrics, @NotNull Map<String, EventMetricsSummary> destinationsMetrics) {
            Intrinsics.checkNotNullParameter((Object)aggregateMetrics, (String)"aggregateMetrics");
            Intrinsics.checkNotNullParameter(sourcesMetrics, (String)"sourcesMetrics");
            Intrinsics.checkNotNullParameter(destinationsMetrics, (String)"destinationsMetrics");
            return new PipelineMetrics(aggregateMetrics, sourcesMetrics, destinationsMetrics);
        }

        public static /* synthetic */ PipelineMetrics copy$default(PipelineMetrics pipelineMetrics, EventMetricsSummary eventMetricsSummary, Map map, Map map2, int n, Object object) {
            if ((n & 1) != 0) {
                eventMetricsSummary = pipelineMetrics.aggregateMetrics;
            }
            if ((n & 2) != 0) {
                map = pipelineMetrics.sourcesMetrics;
            }
            if ((n & 4) != 0) {
                map2 = pipelineMetrics.destinationsMetrics;
            }
            return pipelineMetrics.copy(eventMetricsSummary, map, map2);
        }

        @NotNull
        public String toString() {
            return "PipelineMetrics(aggregateMetrics=" + this.aggregateMetrics + ", sourcesMetrics=" + this.sourcesMetrics + ", destinationsMetrics=" + this.destinationsMetrics + ")";
        }

        public int hashCode() {
            int result = this.aggregateMetrics.hashCode();
            result = result * 31 + ((Object)this.sourcesMetrics).hashCode();
            result = result * 31 + ((Object)this.destinationsMetrics).hashCode();
            return result;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PipelineMetrics)) {
                return false;
            }
            PipelineMetrics pipelineMetrics = (PipelineMetrics)other;
            if (!Intrinsics.areEqual((Object)this.aggregateMetrics, (Object)pipelineMetrics.aggregateMetrics)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.sourcesMetrics, pipelineMetrics.sourcesMetrics)) {
                return false;
            }
            return Intrinsics.areEqual(this.destinationsMetrics, pipelineMetrics.destinationsMetrics);
        }
    }
}

