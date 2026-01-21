/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.vertx.codegen.annotations.DataObject
 *  io.vertx.core.json.JsonObject
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.metricsAggregators.data;

import com.facebook.business.cloudbridge.metricsAggregators.data.EventCounter;
import io.vertx.codegen.annotations.DataObject;
import io.vertx.core.json.JsonObject;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@DataObject
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\u0002\u0010\u0006J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u00c6\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\u0006\u0010\u0011\u001a\u00020\u0012J\b\u0010\u0013\u001a\u00020\u0004H\u0016R&\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0006\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/metricsAggregators/data/HeadlessAPISnapshot;", "", "endpointHitMap", "", "", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;", "(Ljava/util/Map;)V", "getEndpointHitMap", "()Ljava/util/Map;", "setEndpointHitMap", "component1", "copy", "equals", "", "other", "hashCode", "", "toJson", "Lio/vertx/core/json/JsonObject;", "toString", "signals.cloudbridge.v2.services.cb-meters-api.jar-java17"})
public final class HeadlessAPISnapshot {
    @NotNull
    private Map<String, EventCounter> endpointHitMap;

    public HeadlessAPISnapshot(@NotNull Map<String, EventCounter> endpointHitMap) {
        Intrinsics.checkNotNullParameter(endpointHitMap, (String)"endpointHitMap");
        this.endpointHitMap = endpointHitMap;
    }

    @NotNull
    public final Map<String, EventCounter> getEndpointHitMap() {
        return this.endpointHitMap;
    }

    public final void setEndpointHitMap(@NotNull Map<String, EventCounter> map) {
        Intrinsics.checkNotNullParameter(map, (String)"<set-?>");
        this.endpointHitMap = map;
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
    public final Map<String, EventCounter> component1() {
        return this.endpointHitMap;
    }

    @NotNull
    public final HeadlessAPISnapshot copy(@NotNull Map<String, EventCounter> endpointHitMap) {
        Intrinsics.checkNotNullParameter(endpointHitMap, (String)"endpointHitMap");
        return new HeadlessAPISnapshot(endpointHitMap);
    }

    public static /* synthetic */ HeadlessAPISnapshot copy$default(HeadlessAPISnapshot headlessAPISnapshot, Map map, int n, Object object) {
        if ((n & 1) != 0) {
            map = headlessAPISnapshot.endpointHitMap;
        }
        return headlessAPISnapshot.copy(map);
    }

    public int hashCode() {
        return ((Object)this.endpointHitMap).hashCode();
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HeadlessAPISnapshot)) {
            return false;
        }
        HeadlessAPISnapshot headlessAPISnapshot = (HeadlessAPISnapshot)other;
        return Intrinsics.areEqual(this.endpointHitMap, headlessAPISnapshot.endpointHitMap);
    }
}

