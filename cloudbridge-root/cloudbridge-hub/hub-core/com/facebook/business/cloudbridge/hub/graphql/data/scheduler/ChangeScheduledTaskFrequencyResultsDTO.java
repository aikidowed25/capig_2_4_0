/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.data.scheduler;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0010\u001a\u00020\u0011H\u00d6\u0001J\t\u0010\u0012\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0013"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/scheduler/ChangeScheduledTaskFrequencyResultsDTO;", "", "succeeded", "", "error", "", "(ZLjava/lang/String;)V", "getError", "()Ljava/lang/String;", "getSucceeded", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class ChangeScheduledTaskFrequencyResultsDTO {
    private final boolean succeeded;
    @NotNull
    private final String error;

    public ChangeScheduledTaskFrequencyResultsDTO(boolean succeeded, @NotNull String error) {
        Intrinsics.checkNotNullParameter((Object)error, (String)"error");
        this.succeeded = succeeded;
        this.error = error;
    }

    public /* synthetic */ ChangeScheduledTaskFrequencyResultsDTO(boolean bl, String string, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 2) != 0) {
            string = "";
        }
        this(bl, string);
    }

    public final boolean getSucceeded() {
        return this.succeeded;
    }

    @NotNull
    public final String getError() {
        return this.error;
    }

    public final boolean component1() {
        return this.succeeded;
    }

    @NotNull
    public final String component2() {
        return this.error;
    }

    @NotNull
    public final ChangeScheduledTaskFrequencyResultsDTO copy(boolean succeeded, @NotNull String error) {
        Intrinsics.checkNotNullParameter((Object)error, (String)"error");
        return new ChangeScheduledTaskFrequencyResultsDTO(succeeded, error);
    }

    public static /* synthetic */ ChangeScheduledTaskFrequencyResultsDTO copy$default(ChangeScheduledTaskFrequencyResultsDTO changeScheduledTaskFrequencyResultsDTO, boolean bl, String string, int n, Object object) {
        if ((n & 1) != 0) {
            bl = changeScheduledTaskFrequencyResultsDTO.succeeded;
        }
        if ((n & 2) != 0) {
            string = changeScheduledTaskFrequencyResultsDTO.error;
        }
        return changeScheduledTaskFrequencyResultsDTO.copy(bl, string);
    }

    @NotNull
    public String toString() {
        return "ChangeScheduledTaskFrequencyResultsDTO(succeeded=" + this.succeeded + ", error=" + this.error + ")";
    }

    public int hashCode() {
        int result2 = Boolean.hashCode(this.succeeded);
        result2 = result2 * 31 + this.error.hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChangeScheduledTaskFrequencyResultsDTO)) {
            return false;
        }
        ChangeScheduledTaskFrequencyResultsDTO changeScheduledTaskFrequencyResultsDTO = (ChangeScheduledTaskFrequencyResultsDTO)other;
        if (this.succeeded != changeScheduledTaskFrequencyResultsDTO.succeeded) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.error, (Object)changeScheduledTaskFrequencyResultsDTO.error);
    }
}

