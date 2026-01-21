/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.vertx.codegen.annotations.DataObject
 *  io.vertx.core.json.JsonObject
 *  kotlin.Metadata
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.metricsAggregators.data;

import io.vertx.codegen.annotations.DataObject;
import io.vertx.core.json.JsonObject;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@DataObject
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012 \b\u0002\u0010\u0002\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u0003\u00a2\u0006\u0002\u0010\u0006J!\u0010\n\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u0003H\u00c6\u0003J+\u0010\u000b\u001a\u00020\u00002 \b\u0002\u0010\u0002\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\u0006\u0010\u0011\u001a\u00020\u0012J\b\u0010\u0013\u001a\u00020\u0004H\u0016R2\u0010\u0002\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0006\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/metricsAggregators/data/TelemetryPublishErrorCodeSnapshot;", "", "pixelsWithPublishErrorCode", "", "", "", "(Ljava/util/Map;)V", "getPixelsWithPublishErrorCode", "()Ljava/util/Map;", "setPixelsWithPublishErrorCode", "component1", "copy", "equals", "", "other", "hashCode", "", "toJson", "Lio/vertx/core/json/JsonObject;", "toString", "signals.cloudbridge.v2.services.cb-meters-api.jar-java17"})
public final class TelemetryPublishErrorCodeSnapshot {
    @NotNull
    private Map<String, ? extends Map<String, Long>> pixelsWithPublishErrorCode;

    public TelemetryPublishErrorCodeSnapshot(@NotNull Map<String, ? extends Map<String, Long>> pixelsWithPublishErrorCode) {
        Intrinsics.checkNotNullParameter(pixelsWithPublishErrorCode, (String)"pixelsWithPublishErrorCode");
        this.pixelsWithPublishErrorCode = pixelsWithPublishErrorCode;
    }

    public /* synthetic */ TelemetryPublishErrorCodeSnapshot(Map map, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            map = MapsKt.emptyMap();
        }
        this(map);
    }

    @NotNull
    public final Map<String, Map<String, Long>> getPixelsWithPublishErrorCode() {
        return this.pixelsWithPublishErrorCode;
    }

    public final void setPixelsWithPublishErrorCode(@NotNull Map<String, ? extends Map<String, Long>> map) {
        Intrinsics.checkNotNullParameter(map, (String)"<set-?>");
        this.pixelsWithPublishErrorCode = map;
    }

    @NotNull
    public final JsonObject toJson() {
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

    @NotNull
    public final Map<String, Map<String, Long>> component1() {
        return this.pixelsWithPublishErrorCode;
    }

    @NotNull
    public final TelemetryPublishErrorCodeSnapshot copy(@NotNull Map<String, ? extends Map<String, Long>> pixelsWithPublishErrorCode) {
        Intrinsics.checkNotNullParameter(pixelsWithPublishErrorCode, (String)"pixelsWithPublishErrorCode");
        return new TelemetryPublishErrorCodeSnapshot(pixelsWithPublishErrorCode);
    }

    public static /* synthetic */ TelemetryPublishErrorCodeSnapshot copy$default(TelemetryPublishErrorCodeSnapshot telemetryPublishErrorCodeSnapshot, Map map, int n, Object object) {
        if ((n & 1) != 0) {
            map = telemetryPublishErrorCodeSnapshot.pixelsWithPublishErrorCode;
        }
        return telemetryPublishErrorCodeSnapshot.copy(map);
    }

    public int hashCode() {
        return ((Object)this.pixelsWithPublishErrorCode).hashCode();
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TelemetryPublishErrorCodeSnapshot)) {
            return false;
        }
        TelemetryPublishErrorCodeSnapshot telemetryPublishErrorCodeSnapshot = (TelemetryPublishErrorCodeSnapshot)other;
        return Intrinsics.areEqual(this.pixelsWithPublishErrorCode, telemetryPublishErrorCodeSnapshot.pixelsWithPublishErrorCode);
    }

    public TelemetryPublishErrorCodeSnapshot() {
        this(null, 1, null);
    }
}

