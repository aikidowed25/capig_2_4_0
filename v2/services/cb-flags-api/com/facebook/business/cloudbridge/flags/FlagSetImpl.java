/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.flags;

import com.facebook.business.cloudbridge.flags.CloudbridgeFlagSet;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0002\u0010\u0005J\u0017\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u0004H\u0016\u00a2\u0006\u0002\u0010\tJ\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u000bH\u0016J\u0017\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\b\u001a\u00020\u0004H\u0016\u00a2\u0006\u0002\u0010\u000eJ\u0017\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\b\u001a\u00020\u0004H\u0016\u00a2\u0006\u0002\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0016R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0013"}, d2={"Lcom/facebook/business/cloudbridge/flags/FlagSetImpl;", "Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlagSet;", "data", "", "", "(Ljava/util/Map;)V", "getBool", "", "flagName", "(Ljava/lang/String;)Ljava/lang/Boolean;", "getFlagNames", "", "getFloat", "", "(Ljava/lang/String;)Ljava/lang/Float;", "getInt", "", "(Ljava/lang/String;)Ljava/lang/Integer;", "getString", "signals.cloudbridge.v2.services.cb-flags-api.jar-java17"})
public final class FlagSetImpl
implements CloudbridgeFlagSet {
    @NotNull
    private final Map<String, String> data;

    public FlagSetImpl(@NotNull Map<String, String> data) {
        Intrinsics.checkNotNullParameter(data, (String)"data");
        this.data = data;
    }

    @Override
    @Nullable
    public String getString(@NotNull String flagName) {
        Intrinsics.checkNotNullParameter((Object)flagName, (String)"flagName");
        return this.data.get(flagName);
    }

    @Override
    @Nullable
    public Integer getInt(@NotNull String flagName) {
        Intrinsics.checkNotNullParameter((Object)flagName, (String)"flagName");
        String string = this.data.get(flagName);
        return string != null ? StringsKt.toIntOrNull((String)string) : null;
    }

    @Override
    @Nullable
    public Float getFloat(@NotNull String flagName) {
        Intrinsics.checkNotNullParameter((Object)flagName, (String)"flagName");
        String string = this.data.get(flagName);
        return string != null ? StringsKt.toFloatOrNull((String)string) : null;
    }

    @Override
    @Nullable
    public Boolean getBool(@NotNull String flagName) {
        Intrinsics.checkNotNullParameter((Object)flagName, (String)"flagName");
        String string = this.data.get(flagName);
        return string != null ? StringsKt.toBooleanStrictOrNull((String)string) : null;
    }

    @Override
    @NotNull
    public Set<String> getFlagNames() {
        return this.data.keySet();
    }
}

