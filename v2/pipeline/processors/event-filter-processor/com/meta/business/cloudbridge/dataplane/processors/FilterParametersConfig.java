/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.meta.business.cloudbridge.dataplane.processors;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0004\u00a2\u0006\u0002\u0010\tJ\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0004H\u00c6\u0003J=\u0010\u0014\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0004H\u00c6\u0001J\u0013\u0010\u0015\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0017\u001a\u00020\u0018H\u00d6\u0001J\t\u0010\u0019\u001a\u00020\u0004H\u00d6\u0001R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\b\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000f\u00a8\u0006\u001a"}, d2={"Lcom/meta/business/cloudbridge/dataplane/processors/FilterParametersConfig;", "", "blockedEventTypes", "", "", "blockedDomains", "isEnable", "", "idStringForLogging", "(Ljava/util/List;Ljava/util/List;ZLjava/lang/String;)V", "getBlockedDomains", "()Ljava/util/List;", "getBlockedEventTypes", "getIdStringForLogging", "()Ljava/lang/String;", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.pipeline.processors.event-filter-processor.jar-java17"})
public final class FilterParametersConfig {
    @NotNull
    private final List<String> blockedEventTypes;
    @NotNull
    private final List<String> blockedDomains;
    private final boolean isEnable;
    @NotNull
    private final String idStringForLogging;

    public FilterParametersConfig(@NotNull List<String> blockedEventTypes, @NotNull List<String> blockedDomains, boolean isEnable, @NotNull String idStringForLogging) {
        Intrinsics.checkNotNullParameter(blockedEventTypes, (String)"blockedEventTypes");
        Intrinsics.checkNotNullParameter(blockedDomains, (String)"blockedDomains");
        Intrinsics.checkNotNullParameter((Object)idStringForLogging, (String)"idStringForLogging");
        this.blockedEventTypes = blockedEventTypes;
        this.blockedDomains = blockedDomains;
        this.isEnable = isEnable;
        this.idStringForLogging = idStringForLogging;
    }

    @NotNull
    public final List<String> getBlockedEventTypes() {
        return this.blockedEventTypes;
    }

    @NotNull
    public final List<String> getBlockedDomains() {
        return this.blockedDomains;
    }

    public final boolean isEnable() {
        return this.isEnable;
    }

    @NotNull
    public final String getIdStringForLogging() {
        return this.idStringForLogging;
    }

    @NotNull
    public final List<String> component1() {
        return this.blockedEventTypes;
    }

    @NotNull
    public final List<String> component2() {
        return this.blockedDomains;
    }

    public final boolean component3() {
        return this.isEnable;
    }

    @NotNull
    public final String component4() {
        return this.idStringForLogging;
    }

    @NotNull
    public final FilterParametersConfig copy(@NotNull List<String> blockedEventTypes, @NotNull List<String> blockedDomains, boolean isEnable, @NotNull String idStringForLogging) {
        Intrinsics.checkNotNullParameter(blockedEventTypes, (String)"blockedEventTypes");
        Intrinsics.checkNotNullParameter(blockedDomains, (String)"blockedDomains");
        Intrinsics.checkNotNullParameter((Object)idStringForLogging, (String)"idStringForLogging");
        return new FilterParametersConfig(blockedEventTypes, blockedDomains, isEnable, idStringForLogging);
    }

    public static /* synthetic */ FilterParametersConfig copy$default(FilterParametersConfig filterParametersConfig, List list, List list2, boolean bl, String string, int n, Object object) {
        if ((n & 1) != 0) {
            list = filterParametersConfig.blockedEventTypes;
        }
        if ((n & 2) != 0) {
            list2 = filterParametersConfig.blockedDomains;
        }
        if ((n & 4) != 0) {
            bl = filterParametersConfig.isEnable;
        }
        if ((n & 8) != 0) {
            string = filterParametersConfig.idStringForLogging;
        }
        return filterParametersConfig.copy(list, list2, bl, string);
    }

    @NotNull
    public String toString() {
        return "FilterParametersConfig(blockedEventTypes=" + this.blockedEventTypes + ", blockedDomains=" + this.blockedDomains + ", isEnable=" + this.isEnable + ", idStringForLogging=" + this.idStringForLogging + ")";
    }

    public int hashCode() {
        int result = ((Object)this.blockedEventTypes).hashCode();
        result = result * 31 + ((Object)this.blockedDomains).hashCode();
        result = result * 31 + Boolean.hashCode(this.isEnable);
        result = result * 31 + this.idStringForLogging.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FilterParametersConfig)) {
            return false;
        }
        FilterParametersConfig filterParametersConfig = (FilterParametersConfig)other;
        if (!Intrinsics.areEqual(this.blockedEventTypes, filterParametersConfig.blockedEventTypes)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.blockedDomains, filterParametersConfig.blockedDomains)) {
            return false;
        }
        if (this.isEnable != filterParametersConfig.isEnable) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.idStringForLogging, (Object)filterParametersConfig.idStringForLogging);
    }
}

