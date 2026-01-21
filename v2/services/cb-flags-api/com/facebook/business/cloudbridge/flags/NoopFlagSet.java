/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.collections.SetsKt
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.flags;

import com.facebook.business.cloudbridge.flags.CloudbridgeFlagSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0017\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016\u00a2\u0006\u0002\u0010\u0007J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\tH\u0016J\u0017\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016\u00a2\u0006\u0002\u0010\fJ\u0017\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016\u00a2\u0006\u0002\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0006H\u0016\u00a8\u0006\u0011"}, d2={"Lcom/facebook/business/cloudbridge/flags/NoopFlagSet;", "Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlagSet;", "()V", "getBool", "", "flagName", "", "(Ljava/lang/String;)Ljava/lang/Boolean;", "getFlagNames", "", "getFloat", "", "(Ljava/lang/String;)Ljava/lang/Float;", "getInt", "", "(Ljava/lang/String;)Ljava/lang/Integer;", "getString", "signals.cloudbridge.v2.services.cb-flags-api.jar-java17"})
public final class NoopFlagSet
implements CloudbridgeFlagSet {
    @NotNull
    public static final NoopFlagSet INSTANCE = new NoopFlagSet();

    private NoopFlagSet() {
    }

    @Override
    @Nullable
    public String getString(@NotNull String flagName) {
        Intrinsics.checkNotNullParameter((Object)flagName, (String)"flagName");
        return null;
    }

    @Override
    @Nullable
    public Integer getInt(@NotNull String flagName) {
        Intrinsics.checkNotNullParameter((Object)flagName, (String)"flagName");
        return null;
    }

    @Override
    @Nullable
    public Float getFloat(@NotNull String flagName) {
        Intrinsics.checkNotNullParameter((Object)flagName, (String)"flagName");
        return null;
    }

    @Override
    @Nullable
    public Boolean getBool(@NotNull String flagName) {
        Intrinsics.checkNotNullParameter((Object)flagName, (String)"flagName");
        return null;
    }

    @Override
    @NotNull
    public Set<String> getFlagNames() {
        return SetsKt.emptySet();
    }
}

