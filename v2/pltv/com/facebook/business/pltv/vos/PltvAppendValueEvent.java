/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.pltv.vos;

import com.facebook.business.pltv.vos.PltvAmount;
import com.facebook.business.pltv.vos.PltvEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/pltv/vos/PltvAppendValueEvent;", "", "pltvEvent", "Lcom/facebook/business/pltv/vos/PltvEvent;", "pltvAmount", "Lcom/facebook/business/pltv/vos/PltvAmount;", "(Lcom/facebook/business/pltv/vos/PltvEvent;Lcom/facebook/business/pltv/vos/PltvAmount;)V", "getPltvAmount", "()Lcom/facebook/business/pltv/vos/PltvAmount;", "getPltvEvent", "()Lcom/facebook/business/pltv/vos/PltvEvent;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "signals.cloudbridge.v2.pltv.jar-java17"})
public final class PltvAppendValueEvent {
    @NotNull
    private final PltvEvent pltvEvent;
    @NotNull
    private final PltvAmount pltvAmount;

    public PltvAppendValueEvent(@NotNull PltvEvent pltvEvent, @NotNull PltvAmount pltvAmount) {
        Intrinsics.checkNotNullParameter((Object)pltvEvent, (String)"pltvEvent");
        Intrinsics.checkNotNullParameter((Object)pltvAmount, (String)"pltvAmount");
        this.pltvEvent = pltvEvent;
        this.pltvAmount = pltvAmount;
    }

    @NotNull
    public final PltvEvent getPltvEvent() {
        return this.pltvEvent;
    }

    @NotNull
    public final PltvAmount getPltvAmount() {
        return this.pltvAmount;
    }

    @NotNull
    public final PltvEvent component1() {
        return this.pltvEvent;
    }

    @NotNull
    public final PltvAmount component2() {
        return this.pltvAmount;
    }

    @NotNull
    public final PltvAppendValueEvent copy(@NotNull PltvEvent pltvEvent, @NotNull PltvAmount pltvAmount) {
        Intrinsics.checkNotNullParameter((Object)pltvEvent, (String)"pltvEvent");
        Intrinsics.checkNotNullParameter((Object)pltvAmount, (String)"pltvAmount");
        return new PltvAppendValueEvent(pltvEvent, pltvAmount);
    }

    public static /* synthetic */ PltvAppendValueEvent copy$default(PltvAppendValueEvent pltvAppendValueEvent, PltvEvent pltvEvent, PltvAmount pltvAmount, int n, Object object) {
        if ((n & 1) != 0) {
            pltvEvent = pltvAppendValueEvent.pltvEvent;
        }
        if ((n & 2) != 0) {
            pltvAmount = pltvAppendValueEvent.pltvAmount;
        }
        return pltvAppendValueEvent.copy(pltvEvent, pltvAmount);
    }

    @NotNull
    public String toString() {
        return "PltvAppendValueEvent(pltvEvent=" + this.pltvEvent + ", pltvAmount=" + this.pltvAmount + ")";
    }

    public int hashCode() {
        int result = this.pltvEvent.hashCode();
        result = result * 31 + this.pltvAmount.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PltvAppendValueEvent)) {
            return false;
        }
        PltvAppendValueEvent pltvAppendValueEvent = (PltvAppendValueEvent)other;
        if (!Intrinsics.areEqual((Object)this.pltvEvent, (Object)pltvAppendValueEvent.pltvEvent)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.pltvAmount, (Object)pltvAppendValueEvent.pltvAmount);
    }
}

