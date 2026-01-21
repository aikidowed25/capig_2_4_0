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
package com.facebook.business.cloudbridge.dataplane.databag.accessors;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@JsonInclude(value=JsonInclude.Include.NON_NULL)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\tJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\tJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\tJ>\u0010\u0011\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001J\t\u0010\u0017\u001a\u00020\u0003H\u00d6\u0001R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u0004\u0010\tR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u0006\u0010\tR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u0007\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0018"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/EventExperimentDetail;", "", "name", "", "isExposed", "", "isInControl", "isInTreatment", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getName", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/EventExperimentDetail;", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.databag.accessor.event-meta-info.jar-java17"})
public final class EventExperimentDetail {
    @Nullable
    private final String name;
    @Nullable
    private final Boolean isExposed;
    @Nullable
    private final Boolean isInControl;
    @Nullable
    private final Boolean isInTreatment;

    public EventExperimentDetail(@JsonProperty(value="name") @Nullable String name, @JsonProperty(value="is_exposed") @Nullable Boolean isExposed, @JsonProperty(value="is_in_control") @Nullable Boolean isInControl, @JsonProperty(value="is_in_treatment") @Nullable Boolean isInTreatment) {
        this.name = name;
        this.isExposed = isExposed;
        this.isInControl = isInControl;
        this.isInTreatment = isInTreatment;
    }

    public /* synthetic */ EventExperimentDetail(String string, Boolean bl, Boolean bl2, Boolean bl3, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            string = null;
        }
        if ((n & 2) != 0) {
            bl = null;
        }
        if ((n & 4) != 0) {
            bl2 = null;
        }
        if ((n & 8) != 0) {
            bl3 = null;
        }
        this(string, bl, bl2, bl3);
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final Boolean isExposed() {
        return this.isExposed;
    }

    @Nullable
    public final Boolean isInControl() {
        return this.isInControl;
    }

    @Nullable
    public final Boolean isInTreatment() {
        return this.isInTreatment;
    }

    @Nullable
    public final String component1() {
        return this.name;
    }

    @Nullable
    public final Boolean component2() {
        return this.isExposed;
    }

    @Nullable
    public final Boolean component3() {
        return this.isInControl;
    }

    @Nullable
    public final Boolean component4() {
        return this.isInTreatment;
    }

    @NotNull
    public final EventExperimentDetail copy(@JsonProperty(value="name") @Nullable String name, @JsonProperty(value="is_exposed") @Nullable Boolean isExposed, @JsonProperty(value="is_in_control") @Nullable Boolean isInControl, @JsonProperty(value="is_in_treatment") @Nullable Boolean isInTreatment) {
        return new EventExperimentDetail(name, isExposed, isInControl, isInTreatment);
    }

    public static /* synthetic */ EventExperimentDetail copy$default(EventExperimentDetail eventExperimentDetail, String string, Boolean bl, Boolean bl2, Boolean bl3, int n, Object object) {
        if ((n & 1) != 0) {
            string = eventExperimentDetail.name;
        }
        if ((n & 2) != 0) {
            bl = eventExperimentDetail.isExposed;
        }
        if ((n & 4) != 0) {
            bl2 = eventExperimentDetail.isInControl;
        }
        if ((n & 8) != 0) {
            bl3 = eventExperimentDetail.isInTreatment;
        }
        return eventExperimentDetail.copy(string, bl, bl2, bl3);
    }

    @NotNull
    public String toString() {
        return "EventExperimentDetail(name=" + this.name + ", isExposed=" + this.isExposed + ", isInControl=" + this.isInControl + ", isInTreatment=" + this.isInTreatment + ")";
    }

    public int hashCode() {
        int result = this.name == null ? 0 : this.name.hashCode();
        result = result * 31 + (this.isExposed == null ? 0 : ((Object)this.isExposed).hashCode());
        result = result * 31 + (this.isInControl == null ? 0 : ((Object)this.isInControl).hashCode());
        result = result * 31 + (this.isInTreatment == null ? 0 : ((Object)this.isInTreatment).hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EventExperimentDetail)) {
            return false;
        }
        EventExperimentDetail eventExperimentDetail = (EventExperimentDetail)other;
        if (!Intrinsics.areEqual((Object)this.name, (Object)eventExperimentDetail.name)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.isExposed, (Object)eventExperimentDetail.isExposed)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.isInControl, (Object)eventExperimentDetail.isInControl)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.isInTreatment, (Object)eventExperimentDetail.isInTreatment);
    }

    public EventExperimentDetail() {
        this(null, null, null, null, 15, null);
    }
}

