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

import com.facebook.business.cloudbridge.pipeline.source.ahSdk.LockWindowType;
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
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0003\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\b\u0001\u0010\u0007\u001a\u00020\b\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0002\u0010\nJ\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\bH\u00c6\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\bH\u00c6\u0003\u00a2\u0006\u0002\u0010\u0012J@\u0010\u0018\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\u0010\b\u0003\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\b\b\u0003\u0010\u0007\u001a\u00020\b2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\bH\u00c6\u0001\u00a2\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001d\u001a\u00020\bH\u00d6\u0001J\t\u0010\u001e\u001a\u00020\u001fH\u00d6\u0001R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\t\u001a\u0004\u0018\u00010\b\u00a2\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012\u00a8\u0006 "}, d2={"Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/LockWindowRule;", "", "lockWindowType", "Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/LockWindowType;", "events", "", "Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/SkanEvent;", "lastConfigChangeTime", "", "postbackSequenceIndex", "(Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/LockWindowType;Ljava/util/List;ILjava/lang/Integer;)V", "getEvents", "()Ljava/util/List;", "getLastConfigChangeTime", "()I", "getLockWindowType", "()Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/LockWindowType;", "getPostbackSequenceIndex", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "copy", "(Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/LockWindowType;Ljava/util/List;ILjava/lang/Integer;)Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/LockWindowRule;", "equals", "", "other", "hashCode", "toString", "", "signals.cloudbridge.v2.pipeline.sources.pipeline-sources-common.jar-java17"})
public final class LockWindowRule {
    @NotNull
    private final LockWindowType lockWindowType;
    @Nullable
    private final List<SkanEvent> events;
    private final int lastConfigChangeTime;
    @Nullable
    private final Integer postbackSequenceIndex;

    public LockWindowRule(@JsonProperty(value="lock_window_type") @NotNull LockWindowType lockWindowType, @JsonProperty(value="events") @Nullable List<SkanEvent> events, @JsonProperty(value="time") int lastConfigChangeTime, @JsonProperty(value="postback_sequence_index") @Nullable Integer postbackSequenceIndex) {
        Intrinsics.checkNotNullParameter((Object)((Object)lockWindowType), (String)"lockWindowType");
        this.lockWindowType = lockWindowType;
        this.events = events;
        this.lastConfigChangeTime = lastConfigChangeTime;
        this.postbackSequenceIndex = postbackSequenceIndex;
    }

    public /* synthetic */ LockWindowRule(LockWindowType lockWindowType, List list, int n, Integer n2, int n3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n3 & 2) != 0) {
            list = null;
        }
        if ((n3 & 8) != 0) {
            n2 = null;
        }
        this(lockWindowType, list, n, n2);
    }

    @NotNull
    public final LockWindowType getLockWindowType() {
        return this.lockWindowType;
    }

    @Nullable
    public final List<SkanEvent> getEvents() {
        return this.events;
    }

    public final int getLastConfigChangeTime() {
        return this.lastConfigChangeTime;
    }

    @Nullable
    public final Integer getPostbackSequenceIndex() {
        return this.postbackSequenceIndex;
    }

    @NotNull
    public final LockWindowType component1() {
        return this.lockWindowType;
    }

    @Nullable
    public final List<SkanEvent> component2() {
        return this.events;
    }

    public final int component3() {
        return this.lastConfigChangeTime;
    }

    @Nullable
    public final Integer component4() {
        return this.postbackSequenceIndex;
    }

    @NotNull
    public final LockWindowRule copy(@JsonProperty(value="lock_window_type") @NotNull LockWindowType lockWindowType, @JsonProperty(value="events") @Nullable List<SkanEvent> events, @JsonProperty(value="time") int lastConfigChangeTime, @JsonProperty(value="postback_sequence_index") @Nullable Integer postbackSequenceIndex) {
        Intrinsics.checkNotNullParameter((Object)((Object)lockWindowType), (String)"lockWindowType");
        return new LockWindowRule(lockWindowType, events, lastConfigChangeTime, postbackSequenceIndex);
    }

    public static /* synthetic */ LockWindowRule copy$default(LockWindowRule lockWindowRule, LockWindowType lockWindowType, List list, int n, Integer n2, int n3, Object object) {
        if ((n3 & 1) != 0) {
            lockWindowType = lockWindowRule.lockWindowType;
        }
        if ((n3 & 2) != 0) {
            list = lockWindowRule.events;
        }
        if ((n3 & 4) != 0) {
            n = lockWindowRule.lastConfigChangeTime;
        }
        if ((n3 & 8) != 0) {
            n2 = lockWindowRule.postbackSequenceIndex;
        }
        return lockWindowRule.copy(lockWindowType, list, n, n2);
    }

    @NotNull
    public String toString() {
        return "LockWindowRule(lockWindowType=" + this.lockWindowType + ", events=" + this.events + ", lastConfigChangeTime=" + this.lastConfigChangeTime + ", postbackSequenceIndex=" + this.postbackSequenceIndex + ")";
    }

    public int hashCode() {
        int result = this.lockWindowType.hashCode();
        result = result * 31 + (this.events == null ? 0 : ((Object)this.events).hashCode());
        result = result * 31 + Integer.hashCode(this.lastConfigChangeTime);
        result = result * 31 + (this.postbackSequenceIndex == null ? 0 : ((Object)this.postbackSequenceIndex).hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LockWindowRule)) {
            return false;
        }
        LockWindowRule lockWindowRule = (LockWindowRule)other;
        if (this.lockWindowType != lockWindowRule.lockWindowType) {
            return false;
        }
        if (!Intrinsics.areEqual(this.events, lockWindowRule.events)) {
            return false;
        }
        if (this.lastConfigChangeTime != lockWindowRule.lastConfigChangeTime) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.postbackSequenceIndex, (Object)lockWindowRule.postbackSequenceIndex);
    }
}

