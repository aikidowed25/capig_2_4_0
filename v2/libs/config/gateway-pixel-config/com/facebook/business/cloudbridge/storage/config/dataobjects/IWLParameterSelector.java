/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import com.facebook.business.cloudbridge.storage.config.dataobjects.IWLParameterType;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J!\u0010\r\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0005H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/IWLParameterSelector;", "", "parameterType", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/IWLParameterType;", "selector", "", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/IWLParameterType;Ljava/lang/String;)V", "getParameterType", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/IWLParameterType;", "getSelector", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.config.gateway-pixel-config.jar-java17"})
public final class IWLParameterSelector {
    @Nullable
    private final IWLParameterType parameterType;
    @Nullable
    private final String selector;

    public IWLParameterSelector(@JsonProperty(value="parameterType") @Nullable IWLParameterType parameterType, @JsonProperty(value="selector") @Nullable String selector) {
        this.parameterType = parameterType;
        this.selector = selector;
    }

    public /* synthetic */ IWLParameterSelector(IWLParameterType iWLParameterType, String string, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            iWLParameterType = null;
        }
        if ((n & 2) != 0) {
            string = null;
        }
        this(iWLParameterType, string);
    }

    @Nullable
    public final IWLParameterType getParameterType() {
        return this.parameterType;
    }

    @Nullable
    public final String getSelector() {
        return this.selector;
    }

    @Nullable
    public final IWLParameterType component1() {
        return this.parameterType;
    }

    @Nullable
    public final String component2() {
        return this.selector;
    }

    @NotNull
    public final IWLParameterSelector copy(@JsonProperty(value="parameterType") @Nullable IWLParameterType parameterType, @JsonProperty(value="selector") @Nullable String selector) {
        return new IWLParameterSelector(parameterType, selector);
    }

    public static /* synthetic */ IWLParameterSelector copy$default(IWLParameterSelector iWLParameterSelector, IWLParameterType iWLParameterType, String string, int n, Object object) {
        if ((n & 1) != 0) {
            iWLParameterType = iWLParameterSelector.parameterType;
        }
        if ((n & 2) != 0) {
            string = iWLParameterSelector.selector;
        }
        return iWLParameterSelector.copy(iWLParameterType, string);
    }

    @NotNull
    public String toString() {
        return "IWLParameterSelector(parameterType=" + this.parameterType + ", selector=" + this.selector + ")";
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
        if (!(other instanceof IWLParameterSelector)) {
            return false;
        }
        IWLParameterSelector iWLParameterSelector = (IWLParameterSelector)other;
        if (this.parameterType != iWLParameterSelector.parameterType) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.selector, (Object)iWLParameterSelector.selector);
    }

    public IWLParameterSelector() {
        this(null, null, 3, null);
    }
}

