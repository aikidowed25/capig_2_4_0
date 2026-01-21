/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.annotation.CoverageIgnore
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.infra.core;

import com.facebook.business.cloudbridge.commons.annotation.CoverageIgnore;
import java.time.Duration;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@CoverageIgnore(reason="Config class")
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0005H\u00d6\u0001J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/FirestoreDbConfig;", "", "changelogTTL", "Ljava/time/Duration;", "defaultPageSize", "", "(Ljava/time/Duration;I)V", "getChangelogTTL", "()Ljava/time/Duration;", "getDefaultPageSize", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "signals.cloudbridge.v2.services.infra-core-api.jar-java17"})
public final class FirestoreDbConfig {
    @NotNull
    private final Duration changelogTTL;
    private final int defaultPageSize;

    public FirestoreDbConfig(@NotNull Duration changelogTTL, int defaultPageSize) {
        Intrinsics.checkNotNullParameter((Object)changelogTTL, (String)"changelogTTL");
        this.changelogTTL = changelogTTL;
        this.defaultPageSize = defaultPageSize;
    }

    public /* synthetic */ FirestoreDbConfig(Duration duration, int n, int n2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n2 & 1) != 0) {
            Duration duration2 = Duration.ofHours(1L);
            Intrinsics.checkNotNullExpressionValue((Object)duration2, (String)"ofHours(...)");
            duration = duration2;
        }
        if ((n2 & 2) != 0) {
            n = 20000;
        }
        this(duration, n);
    }

    @NotNull
    public final Duration getChangelogTTL() {
        return this.changelogTTL;
    }

    public final int getDefaultPageSize() {
        return this.defaultPageSize;
    }

    @NotNull
    public final Duration component1() {
        return this.changelogTTL;
    }

    public final int component2() {
        return this.defaultPageSize;
    }

    @NotNull
    public final FirestoreDbConfig copy(@NotNull Duration changelogTTL, int defaultPageSize) {
        Intrinsics.checkNotNullParameter((Object)changelogTTL, (String)"changelogTTL");
        return new FirestoreDbConfig(changelogTTL, defaultPageSize);
    }

    public static /* synthetic */ FirestoreDbConfig copy$default(FirestoreDbConfig firestoreDbConfig, Duration duration, int n, int n2, Object object) {
        if ((n2 & 1) != 0) {
            duration = firestoreDbConfig.changelogTTL;
        }
        if ((n2 & 2) != 0) {
            n = firestoreDbConfig.defaultPageSize;
        }
        return firestoreDbConfig.copy(duration, n);
    }

    @NotNull
    public String toString() {
        return "FirestoreDbConfig(changelogTTL=" + this.changelogTTL + ", defaultPageSize=" + this.defaultPageSize + ")";
    }

    public int hashCode() {
        int result = this.changelogTTL.hashCode();
        result = result * 31 + Integer.hashCode(this.defaultPageSize);
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FirestoreDbConfig)) {
            return false;
        }
        FirestoreDbConfig firestoreDbConfig = (FirestoreDbConfig)other;
        if (!Intrinsics.areEqual((Object)this.changelogTTL, (Object)firestoreDbConfig.changelogTTL)) {
            return false;
        }
        return this.defaultPageSize == firestoreDbConfig.defaultPageSize;
    }

    public FirestoreDbConfig() {
        this(null, 0, 3, null);
    }
}

