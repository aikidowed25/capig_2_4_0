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

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J!\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/IWLParameterSelectorDTO;", "", "parameterType", "", "selector", "(Ljava/lang/String;Ljava/lang/String;)V", "getParameterType", "()Ljava/lang/String;", "getSelector", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class IWLParameterSelectorDTO {
    @Nullable
    private final String parameterType;
    @Nullable
    private final String selector;

    public IWLParameterSelectorDTO(@Nullable String parameterType, @Nullable String selector) {
        this.parameterType = parameterType;
        this.selector = selector;
    }

    @Nullable
    public final String getParameterType() {
        return this.parameterType;
    }

    @Nullable
    public final String getSelector() {
        return this.selector;
    }

    @Nullable
    public final String component1() {
        return this.parameterType;
    }

    @Nullable
    public final String component2() {
        return this.selector;
    }

    @NotNull
    public final IWLParameterSelectorDTO copy(@Nullable String parameterType, @Nullable String selector) {
        return new IWLParameterSelectorDTO(parameterType, selector);
    }

    public static /* synthetic */ IWLParameterSelectorDTO copy$default(IWLParameterSelectorDTO iWLParameterSelectorDTO, String string, String string2, int n, Object object) {
        if ((n & 1) != 0) {
            string = iWLParameterSelectorDTO.parameterType;
        }
        if ((n & 2) != 0) {
            string2 = iWLParameterSelectorDTO.selector;
        }
        return iWLParameterSelectorDTO.copy(string, string2);
    }

    @NotNull
    public String toString() {
        return "IWLParameterSelectorDTO(parameterType=" + this.parameterType + ", selector=" + this.selector + ")";
    }

    public int hashCode() {
        int result = this.parameterType == null ? 0 : this.parameterType.hashCode();
        result = result * 31 + (this.selector == null ? 0 : this.selector.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IWLParameterSelectorDTO)) {
            return false;
        }
        IWLParameterSelectorDTO iWLParameterSelectorDTO = (IWLParameterSelectorDTO)other;
        if (!Intrinsics.areEqual((Object)this.parameterType, (Object)iWLParameterSelectorDTO.parameterType)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.selector, (Object)iWLParameterSelectorDTO.selector);
    }
}

