/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.plugin.onetrust;

import com.facebook.business.cloudbridge.plugin.onetrust.OneTrustPurpose;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\u0002\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J#\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0010\u001a\u00020\u0011H\u00d6\u0001J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/plugin/onetrust/OneTrustPurposeResult;", "", "isUserInfoFound", "", "purposes", "", "Lcom/facebook/business/cloudbridge/plugin/onetrust/OneTrustPurpose;", "(ZLjava/util/List;)V", "()Z", "getPurposes", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "signals.cloudbridge.v2.pipeline.processors.one-trust-processor.jar-java17"})
public final class OneTrustPurposeResult {
    private final boolean isUserInfoFound;
    @NotNull
    private final List<OneTrustPurpose> purposes;

    public OneTrustPurposeResult(boolean isUserInfoFound, @NotNull List<OneTrustPurpose> purposes) {
        Intrinsics.checkNotNullParameter(purposes, (String)"purposes");
        this.isUserInfoFound = isUserInfoFound;
        this.purposes = purposes;
    }

    public /* synthetic */ OneTrustPurposeResult(boolean bl, List list, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            bl = true;
        }
        if ((n & 2) != 0) {
            list = CollectionsKt.emptyList();
        }
        this(bl, list);
    }

    public final boolean isUserInfoFound() {
        return this.isUserInfoFound;
    }

    @NotNull
    public final List<OneTrustPurpose> getPurposes() {
        return this.purposes;
    }

    public final boolean component1() {
        return this.isUserInfoFound;
    }

    @NotNull
    public final List<OneTrustPurpose> component2() {
        return this.purposes;
    }

    @NotNull
    public final OneTrustPurposeResult copy(boolean isUserInfoFound, @NotNull List<OneTrustPurpose> purposes) {
        Intrinsics.checkNotNullParameter(purposes, (String)"purposes");
        return new OneTrustPurposeResult(isUserInfoFound, purposes);
    }

    public static /* synthetic */ OneTrustPurposeResult copy$default(OneTrustPurposeResult oneTrustPurposeResult, boolean bl, List list, int n, Object object) {
        if ((n & 1) != 0) {
            bl = oneTrustPurposeResult.isUserInfoFound;
        }
        if ((n & 2) != 0) {
            list = oneTrustPurposeResult.purposes;
        }
        return oneTrustPurposeResult.copy(bl, list);
    }

    @NotNull
    public String toString() {
        return "OneTrustPurposeResult(isUserInfoFound=" + this.isUserInfoFound + ", purposes=" + this.purposes + ")";
    }

    public int hashCode() {
        int result = Boolean.hashCode(this.isUserInfoFound);
        result = result * 31 + ((Object)this.purposes).hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OneTrustPurposeResult)) {
            return false;
        }
        OneTrustPurposeResult oneTrustPurposeResult = (OneTrustPurposeResult)other;
        if (this.isUserInfoFound != oneTrustPurposeResult.isUserInfoFound) {
            return false;
        }
        return Intrinsics.areEqual(this.purposes, oneTrustPurposeResult.purposes);
    }

    public OneTrustPurposeResult() {
        this(false, null, 3, null);
    }
}

