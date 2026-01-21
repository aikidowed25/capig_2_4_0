/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.annotation.CoverageIgnore
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  io.vertx.core.buffer.Buffer
 *  io.vertx.core.json.JsonObject
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.Charsets
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import com.facebook.business.cloudbridge.commons.annotation.CoverageIgnore;
import com.facebook.business.cloudbridge.storage.config.dataobjects.InstanceMetadata;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerData;
import com.facebook.business.cloudbridge.storage.config.dataobjects.TenantData;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.vertx.core.buffer.Buffer;
import io.vertx.core.json.JsonObject;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@CoverageIgnore(reason="Config is tested in root folder, can be ignored")
@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB+\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0001\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\bH\u00c6\u0003J/\u0010\u0013\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\u000e\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\bH\u00c6\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0017\u001a\u00020\u0018H\u00d6\u0001J\b\u0010\u0019\u001a\u00020\u001aH\u0016R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\u00a8\u0006\u001c"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/BackupData;", "", "partnerData", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PartnerData;", "tenantData", "", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/TenantData;", "instanceMetadata", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/InstanceMetadata;", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PartnerData;Ljava/util/List;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/InstanceMetadata;)V", "getInstanceMetadata", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/InstanceMetadata;", "getPartnerData", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PartnerData;", "getTenantData", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "signals.cloudbridge.v2.libs.config.infra-migration-config.jar-java17"})
public final class BackupData {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final PartnerData partnerData;
    @NotNull
    private final List<TenantData> tenantData;
    @Nullable
    private final InstanceMetadata instanceMetadata;

    public BackupData(@JsonProperty(value="PARTNER_DATA") @NotNull PartnerData partnerData, @JsonProperty(value="TENANT_DATA") @NotNull List<TenantData> tenantData, @JsonProperty(value="INSTANCE_METADATA") @Nullable InstanceMetadata instanceMetadata) {
        Intrinsics.checkNotNullParameter((Object)partnerData, (String)"partnerData");
        Intrinsics.checkNotNullParameter(tenantData, (String)"tenantData");
        this.partnerData = partnerData;
        this.tenantData = tenantData;
        this.instanceMetadata = instanceMetadata;
    }

    public /* synthetic */ BackupData(PartnerData partnerData, List list, InstanceMetadata instanceMetadata, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 4) != 0) {
            instanceMetadata = null;
        }
        this(partnerData, list, instanceMetadata);
    }

    @NotNull
    public final PartnerData getPartnerData() {
        return this.partnerData;
    }

    @NotNull
    public final List<TenantData> getTenantData() {
        return this.tenantData;
    }

    @Nullable
    public final InstanceMetadata getInstanceMetadata() {
        return this.instanceMetadata;
    }

    @NotNull
    public String toString() {
        String string = JsonObject.mapFrom((Object)this).toString();
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"toString(...)");
        return string;
    }

    @NotNull
    public final PartnerData component1() {
        return this.partnerData;
    }

    @NotNull
    public final List<TenantData> component2() {
        return this.tenantData;
    }

    @Nullable
    public final InstanceMetadata component3() {
        return this.instanceMetadata;
    }

    @NotNull
    public final BackupData copy(@JsonProperty(value="PARTNER_DATA") @NotNull PartnerData partnerData, @JsonProperty(value="TENANT_DATA") @NotNull List<TenantData> tenantData, @JsonProperty(value="INSTANCE_METADATA") @Nullable InstanceMetadata instanceMetadata) {
        Intrinsics.checkNotNullParameter((Object)partnerData, (String)"partnerData");
        Intrinsics.checkNotNullParameter(tenantData, (String)"tenantData");
        return new BackupData(partnerData, tenantData, instanceMetadata);
    }

    public static /* synthetic */ BackupData copy$default(BackupData backupData, PartnerData partnerData, List list, InstanceMetadata instanceMetadata, int n, Object object) {
        if ((n & 1) != 0) {
            partnerData = backupData.partnerData;
        }
        if ((n & 2) != 0) {
            list = backupData.tenantData;
        }
        if ((n & 4) != 0) {
            instanceMetadata = backupData.instanceMetadata;
        }
        return backupData.copy(partnerData, list, instanceMetadata);
    }

    public int hashCode() {
        int result = this.partnerData.hashCode();
        result = result * 31 + ((Object)this.tenantData).hashCode();
        result = result * 31 + (this.instanceMetadata == null ? 0 : this.instanceMetadata.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BackupData)) {
            return false;
        }
        BackupData backupData = (BackupData)other;
        if (!Intrinsics.areEqual((Object)this.partnerData, (Object)backupData.partnerData)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.tenantData, backupData.tenantData)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.instanceMetadata, (Object)backupData.instanceMetadata);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0004\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/BackupData$Companion;", "", "()V", "deserialize", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/BackupData;", "byteArray", "", "serialize", "backupData", "signals.cloudbridge.v2.libs.config.infra-migration-config.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final BackupData deserialize(@NotNull byte[] byteArray) {
            Intrinsics.checkNotNullParameter((Object)byteArray, (String)"byteArray");
            Object object = new JsonObject(Buffer.buffer((byte[])byteArray)).mapTo(BackupData.class);
            Intrinsics.checkNotNullExpressionValue((Object)object, (String)"mapTo(...)");
            return (BackupData)object;
        }

        @NotNull
        public final byte[] serialize(@NotNull BackupData backupData) {
            Intrinsics.checkNotNullParameter((Object)backupData, (String)"backupData");
            String string = backupData.toString();
            byte[] byArray = string.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue((Object)byArray, (String)"getBytes(...)");
            return byArray;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

