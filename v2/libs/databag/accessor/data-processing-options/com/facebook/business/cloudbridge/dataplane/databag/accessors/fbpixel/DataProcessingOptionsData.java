/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.dataplane.databag.accessors.fbpixel;

import com.facebook.business.cloudbridge.service.eventbridge.data.DataProcessingOptionsCountry;
import com.facebook.business.cloudbridge.service.eventbridge.data.DataProcessingOptionsState;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0002\u0010\tJ\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\bH\u00c6\u0003J3\u0010\u0013\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bH\u00c6\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0017\u001a\u00020\u0018H\u00d6\u0001J\t\u0010\u0019\u001a\u00020\u0004H\u00d6\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\u00a8\u0006\u001a"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/fbpixel/DataProcessingOptionsData;", "", "dataProcessingOptions", "", "", "dataProcessingOptionsCountry", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/DataProcessingOptionsCountry;", "dataProcessingOptionsState", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/DataProcessingOptionsState;", "(Ljava/util/List;Lcom/facebook/business/cloudbridge/service/eventbridge/data/DataProcessingOptionsCountry;Lcom/facebook/business/cloudbridge/service/eventbridge/data/DataProcessingOptionsState;)V", "getDataProcessingOptions", "()Ljava/util/List;", "getDataProcessingOptionsCountry", "()Lcom/facebook/business/cloudbridge/service/eventbridge/data/DataProcessingOptionsCountry;", "getDataProcessingOptionsState", "()Lcom/facebook/business/cloudbridge/service/eventbridge/data/DataProcessingOptionsState;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.databag.accessor.data-processing-options.jar-java17"})
public final class DataProcessingOptionsData {
    @Nullable
    private final List<String> dataProcessingOptions;
    @Nullable
    private final DataProcessingOptionsCountry dataProcessingOptionsCountry;
    @Nullable
    private final DataProcessingOptionsState dataProcessingOptionsState;

    public DataProcessingOptionsData(@Nullable List<String> dataProcessingOptions, @Nullable DataProcessingOptionsCountry dataProcessingOptionsCountry, @Nullable DataProcessingOptionsState dataProcessingOptionsState) {
        this.dataProcessingOptions = dataProcessingOptions;
        this.dataProcessingOptionsCountry = dataProcessingOptionsCountry;
        this.dataProcessingOptionsState = dataProcessingOptionsState;
    }

    @Nullable
    public final List<String> getDataProcessingOptions() {
        return this.dataProcessingOptions;
    }

    @Nullable
    public final DataProcessingOptionsCountry getDataProcessingOptionsCountry() {
        return this.dataProcessingOptionsCountry;
    }

    @Nullable
    public final DataProcessingOptionsState getDataProcessingOptionsState() {
        return this.dataProcessingOptionsState;
    }

    @Nullable
    public final List<String> component1() {
        return this.dataProcessingOptions;
    }

    @Nullable
    public final DataProcessingOptionsCountry component2() {
        return this.dataProcessingOptionsCountry;
    }

    @Nullable
    public final DataProcessingOptionsState component3() {
        return this.dataProcessingOptionsState;
    }

    @NotNull
    public final DataProcessingOptionsData copy(@Nullable List<String> dataProcessingOptions, @Nullable DataProcessingOptionsCountry dataProcessingOptionsCountry, @Nullable DataProcessingOptionsState dataProcessingOptionsState) {
        return new DataProcessingOptionsData(dataProcessingOptions, dataProcessingOptionsCountry, dataProcessingOptionsState);
    }

    public static /* synthetic */ DataProcessingOptionsData copy$default(DataProcessingOptionsData dataProcessingOptionsData, List list, DataProcessingOptionsCountry dataProcessingOptionsCountry, DataProcessingOptionsState dataProcessingOptionsState, int n, Object object) {
        if ((n & 1) != 0) {
            list = dataProcessingOptionsData.dataProcessingOptions;
        }
        if ((n & 2) != 0) {
            dataProcessingOptionsCountry = dataProcessingOptionsData.dataProcessingOptionsCountry;
        }
        if ((n & 4) != 0) {
            dataProcessingOptionsState = dataProcessingOptionsData.dataProcessingOptionsState;
        }
        return dataProcessingOptionsData.copy(list, dataProcessingOptionsCountry, dataProcessingOptionsState);
    }

    @NotNull
    public String toString() {
        return "DataProcessingOptionsData(dataProcessingOptions=" + this.dataProcessingOptions + ", dataProcessingOptionsCountry=" + this.dataProcessingOptionsCountry + ", dataProcessingOptionsState=" + this.dataProcessingOptionsState + ")";
    }

    public int hashCode() {
        int result = this.dataProcessingOptions == null ? 0 : ((Object)this.dataProcessingOptions).hashCode();
        result = result * 31 + (this.dataProcessingOptionsCountry == null ? 0 : this.dataProcessingOptionsCountry.hashCode());
        result = result * 31 + (this.dataProcessingOptionsState == null ? 0 : this.dataProcessingOptionsState.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DataProcessingOptionsData)) {
            return false;
        }
        DataProcessingOptionsData dataProcessingOptionsData = (DataProcessingOptionsData)other;
        if (!Intrinsics.areEqual(this.dataProcessingOptions, dataProcessingOptionsData.dataProcessingOptions)) {
            return false;
        }
        if (this.dataProcessingOptionsCountry != dataProcessingOptionsData.dataProcessingOptionsCountry) {
            return false;
        }
        return this.dataProcessingOptionsState == dataProcessingOptionsData.dataProcessingOptionsState;
    }
}

