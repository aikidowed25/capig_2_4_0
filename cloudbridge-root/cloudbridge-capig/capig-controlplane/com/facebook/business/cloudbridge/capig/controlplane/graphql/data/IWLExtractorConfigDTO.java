/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.data;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.IWLParameterSelectorDTO;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J?\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001J\t\u0010\u001a\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b\u00a8\u0006\u001b"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/IWLExtractorConfigDTO;", "", "context", "", "parameterSelectors", "", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/IWLParameterSelectorDTO;", "parameterType", "value", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getContext", "()Ljava/lang/String;", "getParameterSelectors", "()Ljava/util/List;", "getParameterType", "getValue", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class IWLExtractorConfigDTO {
    @Nullable
    private final String context;
    @Nullable
    private final List<IWLParameterSelectorDTO> parameterSelectors;
    @Nullable
    private final String parameterType;
    @Nullable
    private final String value;

    public IWLExtractorConfigDTO(@Nullable String context, @Nullable List<IWLParameterSelectorDTO> parameterSelectors, @Nullable String parameterType, @Nullable String value) {
        this.context = context;
        this.parameterSelectors = parameterSelectors;
        this.parameterType = parameterType;
        this.value = value;
    }

    @Nullable
    public final String getContext() {
        return this.context;
    }

    @Nullable
    public final List<IWLParameterSelectorDTO> getParameterSelectors() {
        return this.parameterSelectors;
    }

    @Nullable
    public final String getParameterType() {
        return this.parameterType;
    }

    @Nullable
    public final String getValue() {
        return this.value;
    }

    @Nullable
    public final String component1() {
        return this.context;
    }

    @Nullable
    public final List<IWLParameterSelectorDTO> component2() {
        return this.parameterSelectors;
    }

    @Nullable
    public final String component3() {
        return this.parameterType;
    }

    @Nullable
    public final String component4() {
        return this.value;
    }

    @NotNull
    public final IWLExtractorConfigDTO copy(@Nullable String context, @Nullable List<IWLParameterSelectorDTO> parameterSelectors, @Nullable String parameterType, @Nullable String value) {
        return new IWLExtractorConfigDTO(context, parameterSelectors, parameterType, value);
    }

    public static /* synthetic */ IWLExtractorConfigDTO copy$default(IWLExtractorConfigDTO iWLExtractorConfigDTO, String string, List list, String string2, String string3, int n, Object object) {
        if ((n & 1) != 0) {
            string = iWLExtractorConfigDTO.context;
        }
        if ((n & 2) != 0) {
            list = iWLExtractorConfigDTO.parameterSelectors;
        }
        if ((n & 4) != 0) {
            string2 = iWLExtractorConfigDTO.parameterType;
        }
        if ((n & 8) != 0) {
            string3 = iWLExtractorConfigDTO.value;
        }
        return iWLExtractorConfigDTO.copy(string, list, string2, string3);
    }

    @NotNull
    public String toString() {
        return "IWLExtractorConfigDTO(context=" + this.context + ", parameterSelectors=" + this.parameterSelectors + ", parameterType=" + this.parameterType + ", value=" + this.value + ")";
    }

    public int hashCode() {
        int result = this.context == null ? 0 : this.context.hashCode();
        result = result * 31 + (this.parameterSelectors == null ? 0 : ((Object)this.parameterSelectors).hashCode());
        result = result * 31 + (this.parameterType == null ? 0 : this.parameterType.hashCode());
        result = result * 31 + (this.value == null ? 0 : this.value.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IWLExtractorConfigDTO)) {
            return false;
        }
        IWLExtractorConfigDTO iWLExtractorConfigDTO = (IWLExtractorConfigDTO)other;
        if (!Intrinsics.areEqual((Object)this.context, (Object)iWLExtractorConfigDTO.context)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.parameterSelectors, iWLExtractorConfigDTO.parameterSelectors)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.parameterType, (Object)iWLExtractorConfigDTO.parameterType)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.value, (Object)iWLExtractorConfigDTO.value);
    }
}

