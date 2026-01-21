/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CustomEventMappingFieldMap;", "", "externalField", "", "internalField", "(Ljava/lang/String;Ljava/lang/String;)V", "getExternalField", "()Ljava/lang/String;", "getInternalField", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.config.datasource-config.jar-java17"})
public final class CustomEventMappingFieldMap {
    @NotNull
    private final String externalField;
    @Nullable
    private final String internalField;

    public CustomEventMappingFieldMap(@JsonProperty(value="EXTERNAL_FIELD") @NotNull String externalField, @JsonProperty(value="INTERNAL_FIELD") @Nullable String internalField) {
        Intrinsics.checkNotNullParameter((Object)externalField, (String)"externalField");
        this.externalField = externalField;
        this.internalField = internalField;
    }

    @NotNull
    public final String getExternalField() {
        return this.externalField;
    }

    @Nullable
    public final String getInternalField() {
        return this.internalField;
    }

    @NotNull
    public final String component1() {
        return this.externalField;
    }

    @Nullable
    public final String component2() {
        return this.internalField;
    }

    @NotNull
    public final CustomEventMappingFieldMap copy(@JsonProperty(value="EXTERNAL_FIELD") @NotNull String externalField, @JsonProperty(value="INTERNAL_FIELD") @Nullable String internalField) {
        Intrinsics.checkNotNullParameter((Object)externalField, (String)"externalField");
        return new CustomEventMappingFieldMap(externalField, internalField);
    }

    public static /* synthetic */ CustomEventMappingFieldMap copy$default(CustomEventMappingFieldMap customEventMappingFieldMap, String string, String string2, int n, Object object) {
        if ((n & 1) != 0) {
            string = customEventMappingFieldMap.externalField;
        }
        if ((n & 2) != 0) {
            string2 = customEventMappingFieldMap.internalField;
        }
        return customEventMappingFieldMap.copy(string, string2);
    }

    @NotNull
    public String toString() {
        return "CustomEventMappingFieldMap(externalField=" + this.externalField + ", internalField=" + this.internalField + ")";
    }

    public int hashCode() {
        int result = this.externalField.hashCode();
        result = result * 31 + (this.internalField == null ? 0 : this.internalField.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CustomEventMappingFieldMap)) {
            return false;
        }
        CustomEventMappingFieldMap customEventMappingFieldMap = (CustomEventMappingFieldMap)other;
        if (!Intrinsics.areEqual((Object)this.externalField, (Object)customEventMappingFieldMap.externalField)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.internalField, (Object)customEventMappingFieldMap.internalField);
    }
}

