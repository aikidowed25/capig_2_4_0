/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.annotation.CoverageIgnore
 *  com.facebook.business.cloudbridge.datamodel.tenant.Tenant
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  io.vertx.core.buffer.Buffer
 *  io.vertx.core.json.JsonObject
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.Charsets
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import com.facebook.business.cloudbridge.commons.annotation.CoverageIgnore;
import com.facebook.business.cloudbridge.datamodel.tenant.Tenant;
import com.facebook.business.cloudbridge.storage.config.dataobjects.BackupData;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CapigTenantData;
import com.facebook.business.cloudbridge.storage.config.dataobjects.HubTenantData;
import com.facebook.business.cloudbridge.storage.config.dataobjects.InstanceMetadata;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerData;
import com.facebook.business.cloudbridge.storage.config.dataobjects.TenantData;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.vertx.core.buffer.Buffer;
import io.vertx.core.json.JsonObject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@CoverageIgnore(reason="Config is tested in root folder, can be ignored")
@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u001f\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0001\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\u000e\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\b\u0010\u0014\u001a\u00020\u0015H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0017"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/LegacyBackupData;", "", "partnerData", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PartnerData;", "tenantData", "", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CapigTenantData;", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PartnerData;Ljava/util/List;)V", "getPartnerData", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PartnerData;", "getTenantData", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "signals.cloudbridge.v2.libs.config.infra-migration-config.jar-java17"})
public final class LegacyBackupData {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final PartnerData partnerData;
    @NotNull
    private final List<CapigTenantData> tenantData;

    public LegacyBackupData(@JsonProperty(value="PARTNER_DATA") @NotNull PartnerData partnerData, @JsonProperty(value="TENANT_DATA") @NotNull List<CapigTenantData> tenantData) {
        Intrinsics.checkNotNullParameter((Object)partnerData, (String)"partnerData");
        Intrinsics.checkNotNullParameter(tenantData, (String)"tenantData");
        this.partnerData = partnerData;
        this.tenantData = tenantData;
    }

    @NotNull
    public final PartnerData getPartnerData() {
        return this.partnerData;
    }

    @NotNull
    public final List<CapigTenantData> getTenantData() {
        return this.tenantData;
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
    public final List<CapigTenantData> component2() {
        return this.tenantData;
    }

    @NotNull
    public final LegacyBackupData copy(@JsonProperty(value="PARTNER_DATA") @NotNull PartnerData partnerData, @JsonProperty(value="TENANT_DATA") @NotNull List<CapigTenantData> tenantData) {
        Intrinsics.checkNotNullParameter((Object)partnerData, (String)"partnerData");
        Intrinsics.checkNotNullParameter(tenantData, (String)"tenantData");
        return new LegacyBackupData(partnerData, tenantData);
    }

    public static /* synthetic */ LegacyBackupData copy$default(LegacyBackupData legacyBackupData, PartnerData partnerData, List list, int n, Object object) {
        if ((n & 1) != 0) {
            partnerData = legacyBackupData.partnerData;
        }
        if ((n & 2) != 0) {
            list = legacyBackupData.tenantData;
        }
        return legacyBackupData.copy(partnerData, list);
    }

    public int hashCode() {
        int result = this.partnerData.hashCode();
        result = result * 31 + ((Object)this.tenantData).hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LegacyBackupData)) {
            return false;
        }
        LegacyBackupData legacyBackupData = (LegacyBackupData)other;
        if (!Intrinsics.areEqual((Object)this.partnerData, (Object)legacyBackupData.partnerData)) {
            return false;
        }
        return Intrinsics.areEqual(this.tenantData, legacyBackupData.tenantData);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0004\u00a8\u0006\f"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/LegacyBackupData$Companion;", "", "()V", "deserialize", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/LegacyBackupData;", "byteArray", "", "serialize", "backupData", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/BackupData;", "toBackupData", "legacyBackupData", "signals.cloudbridge.v2.libs.config.infra-migration-config.jar-java17"})
    @SourceDebugExtension(value={"SMAP\nBackupData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BackupData.kt\ncom/facebook/business/cloudbridge/storage/config/dataobjects/LegacyBackupData$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,120:1\n1557#2:121\n1628#2,3:122\n*S KotlinDebug\n*F\n+ 1 BackupData.kt\ncom/facebook/business/cloudbridge/storage/config/dataobjects/LegacyBackupData$Companion\n*L\n35#1:121\n35#1:122,3\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final LegacyBackupData deserialize(@NotNull byte[] byteArray) {
            Intrinsics.checkNotNullParameter((Object)byteArray, (String)"byteArray");
            Object object = new JsonObject(Buffer.buffer((byte[])byteArray)).mapTo(LegacyBackupData.class);
            Intrinsics.checkNotNullExpressionValue((Object)object, (String)"mapTo(...)");
            return (LegacyBackupData)object;
        }

        @NotNull
        public final byte[] serialize(@NotNull BackupData backupData) {
            Intrinsics.checkNotNullParameter((Object)backupData, (String)"backupData");
            String string = backupData.toString();
            byte[] byArray = string.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue((Object)byArray, (String)"getBytes(...)");
            return byArray;
        }

        /*
         * WARNING - void declaration
         */
        @NotNull
        public final BackupData toBackupData(@NotNull LegacyBackupData legacyBackupData) {
            void $this$mapTo$iv$iv;
            void $this$map$iv;
            Intrinsics.checkNotNullParameter((Object)legacyBackupData, (String)"legacyBackupData");
            Iterable iterable = legacyBackupData.getTenantData();
            PartnerData partnerData = legacyBackupData.getPartnerData();
            boolean $i$f$map = false;
            void var4_5 = $this$map$iv;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
            boolean $i$f$mapTo = false;
            for (Object item$iv$iv : $this$mapTo$iv$iv) {
                void it;
                CapigTenantData capigTenantData = (CapigTenantData)item$iv$iv;
                Collection collection = destination$iv$iv;
                boolean bl = false;
                List list = CollectionsKt.emptyList();
                Tenant tenant = it.getLegacyTenant();
                Intrinsics.checkNotNull((Object)tenant);
                collection.add(new TenantData(new HubTenantData(list, tenant), (CapigTenantData)it));
            }
            InstanceMetadata instanceMetadata = new InstanceMetadata(false, null, null, null, null, null, 63, null);
            List list = (List)destination$iv$iv;
            PartnerData partnerData2 = partnerData;
            return new BackupData(partnerData2, list, instanceMetadata);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

