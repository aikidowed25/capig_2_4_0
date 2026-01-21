/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.plugin.onetrust;

import com.facebook.business.cloudbridge.plugin.onetrust.DataSubjectProfile;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\u0011"}, d2={"Lcom/facebook/business/cloudbridge/plugin/onetrust/DataSubjectResponse;", "", "content", "", "Lcom/facebook/business/cloudbridge/plugin/onetrust/DataSubjectProfile;", "(Ljava/util/List;)V", "getContent", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "signals.cloudbridge.v2.pipeline.processors.one-trust-processor.jar-java17"})
public final class DataSubjectResponse {
    @NotNull
    private final List<DataSubjectProfile> content;

    public DataSubjectResponse(@NotNull List<DataSubjectProfile> content) {
        Intrinsics.checkNotNullParameter(content, (String)"content");
        this.content = content;
    }

    @NotNull
    public final List<DataSubjectProfile> getContent() {
        return this.content;
    }

    @NotNull
    public final List<DataSubjectProfile> component1() {
        return this.content;
    }

    @NotNull
    public final DataSubjectResponse copy(@NotNull List<DataSubjectProfile> content) {
        Intrinsics.checkNotNullParameter(content, (String)"content");
        return new DataSubjectResponse(content);
    }

    public static /* synthetic */ DataSubjectResponse copy$default(DataSubjectResponse dataSubjectResponse, List list, int n, Object object) {
        if ((n & 1) != 0) {
            list = dataSubjectResponse.content;
        }
        return dataSubjectResponse.copy(list);
    }

    @NotNull
    public String toString() {
        return "DataSubjectResponse(content=" + this.content + ")";
    }

    public int hashCode() {
        return ((Object)this.content).hashCode();
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DataSubjectResponse)) {
            return false;
        }
        DataSubjectResponse dataSubjectResponse = (DataSubjectResponse)other;
        return Intrinsics.areEqual(this.content, dataSubjectResponse.content);
    }
}

