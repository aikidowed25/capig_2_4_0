/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.BaseConfigObject
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import com.facebook.business.cloudbridge.storage.config.dataobjects.BaseConfigObject;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u000e\b\u0001\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0003\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u00d6\u0003J\b\u0010\u000e\u001a\u00020\u0004H\u0016J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0004H\u00d6\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DomainMetricsConfig;", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/BaseConfigObject;", "domainNames", "", "", "(Ljava/util/List;)V", "getDomainNames", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "getKey", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.config.event-metrics-config.jar-java17"})
public final class DomainMetricsConfig
extends BaseConfigObject {
    @NotNull
    private final List<String> domainNames;

    public DomainMetricsConfig(@JsonProperty(value="DOMAIN_NAMES") @NotNull List<String> domainNames) {
        Intrinsics.checkNotNullParameter(domainNames, (String)"domainNames");
        this.domainNames = domainNames;
    }

    @NotNull
    public final List<String> getDomainNames() {
        return this.domainNames;
    }

    @NotNull
    public String getKey() {
        return "DOMAIN_METRICS_CONFIG";
    }

    @NotNull
    public final List<String> component1() {
        return this.domainNames;
    }

    @NotNull
    public final DomainMetricsConfig copy(@JsonProperty(value="DOMAIN_NAMES") @NotNull List<String> domainNames) {
        Intrinsics.checkNotNullParameter(domainNames, (String)"domainNames");
        return new DomainMetricsConfig(domainNames);
    }

    public static /* synthetic */ DomainMetricsConfig copy$default(DomainMetricsConfig domainMetricsConfig, List list, int n, Object object) {
        if ((n & 1) != 0) {
            list = domainMetricsConfig.domainNames;
        }
        return domainMetricsConfig.copy(list);
    }

    @NotNull
    public String toString() {
        return "DomainMetricsConfig(domainNames=" + this.domainNames + ")";
    }

    public int hashCode() {
        return ((Object)this.domainNames).hashCode();
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DomainMetricsConfig)) {
            return false;
        }
        DomainMetricsConfig domainMetricsConfig = (DomainMetricsConfig)((Object)other);
        return Intrinsics.areEqual(this.domainNames, domainMetricsConfig.domainNames);
    }
}

