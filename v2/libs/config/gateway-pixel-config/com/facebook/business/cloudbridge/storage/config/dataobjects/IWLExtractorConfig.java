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

import com.facebook.business.cloudbridge.storage.config.dataobjects.IWLParameterSelector;
import com.facebook.business.cloudbridge.storage.config.dataobjects.IWLParameterType;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0003\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\bH\u00c6\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J?\u0010\u0016\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0003\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001a\u001a\u00020\u001bH\u00d6\u0001J\t\u0010\u001c\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f\u00a8\u0006\u001d"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/IWLExtractorConfig;", "", "context", "", "parameterSelectors", "", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/IWLParameterSelector;", "parameterType", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/IWLParameterType;", "value", "(Ljava/lang/String;Ljava/util/List;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/IWLParameterType;Ljava/lang/String;)V", "getContext", "()Ljava/lang/String;", "getParameterSelectors", "()Ljava/util/List;", "getParameterType", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/IWLParameterType;", "getValue", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.config.gateway-pixel-config.jar-java17"})
public final class IWLExtractorConfig {
    @Nullable
    private final String context;
    @Nullable
    private final List<IWLParameterSelector> parameterSelectors;
    @Nullable
    private final IWLParameterType parameterType;
    @Nullable
    private final String value;

    public IWLExtractorConfig(@JsonProperty(value="context") @Nullable String context, @JsonProperty(value="parameterSelectors") @Nullable List<IWLParameterSelector> parameterSelectors, @JsonProperty(value="parameterType") @Nullable IWLParameterType parameterType, @JsonProperty(value="value") @Nullable String value) {
        this.context = context;
        this.parameterSelectors = parameterSelectors;
        this.parameterType = parameterType;
        this.value = value;
    }

    public /* synthetic */ IWLExtractorConfig(String string, List list, IWLParameterType iWLParameterType, String string2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            string = null;
        }
        if ((n & 2) != 0) {
            list = null;
        }
        if ((n & 4) != 0) {
            iWLParameterType = null;
        }
        if ((n & 8) != 0) {
            string2 = null;
        }
        this(string, list, iWLParameterType, string2);
    }

    @Nullable
    public final String getContext() {
        return this.context;
    }

    @Nullable
    public final List<IWLParameterSelector> getParameterSelectors() {
        return this.parameterSelectors;
    }

    @Nullable
    public final IWLParameterType getParameterType() {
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
    public final List<IWLParameterSelector> component2() {
        return this.parameterSelectors;
    }

    @Nullable
    public final IWLParameterType component3() {
        return this.parameterType;
    }

    @Nullable
    public final String component4() {
        return this.value;
    }

    @NotNull
    public final IWLExtractorConfig copy(@JsonProperty(value="context") @Nullable String context, @JsonProperty(value="parameterSelectors") @Nullable List<IWLParameterSelector> parameterSelectors, @JsonProperty(value="parameterType") @Nullable IWLParameterType parameterType, @JsonProperty(value="value") @Nullable String value) {
        return new IWLExtractorConfig(context, parameterSelectors, parameterType, value);
    }

    public static /* synthetic */ IWLExtractorConfig copy$default(IWLExtractorConfig iWLExtractorConfig, String string, List list, IWLParameterType iWLParameterType, String string2, int n, Object object) {
        if ((n & 1) != 0) {
            string = iWLExtractorConfig.context;
        }
        if ((n & 2) != 0) {
            list = iWLExtractorConfig.parameterSelectors;
        }
        if ((n & 4) != 0) {
            iWLParameterType = iWLExtractorConfig.parameterType;
        }
        if ((n & 8) != 0) {
            string2 = iWLExtractorConfig.value;
        }
        return iWLExtractorConfig.copy(string, list, iWLParameterType, string2);
    }

    @NotNull
    public String toString() {
        return "IWLExtractorConfig(context=" + this.context + ", parameterSelectors=" + this.parameterSelectors + ", parameterType=" + this.parameterType + ", value=" + this.value + ")";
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
        if (!(other instanceof IWLExtractorConfig)) {
            return false;
        }
        IWLExtractorConfig iWLExtractorConfig = (IWLExtractorConfig)other;
        if (!Intrinsics.areEqual((Object)this.context, (Object)iWLExtractorConfig.context)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.parameterSelectors, iWLExtractorConfig.parameterSelectors)) {
            return false;
        }
        if (this.parameterType != iWLExtractorConfig.parameterType) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.value, (Object)iWLExtractorConfig.value);
    }

    public IWLExtractorConfig() {
        this(null, null, null, null, 15, null);
    }
}

