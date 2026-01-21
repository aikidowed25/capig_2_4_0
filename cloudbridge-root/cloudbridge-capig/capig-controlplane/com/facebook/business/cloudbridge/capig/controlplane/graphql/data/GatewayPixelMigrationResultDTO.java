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

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u001c\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\b\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f\u00a2\u0006\u0002\u0010\u000eJ\t\u0010\u001b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001c\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001d\u001a\u00020\u0006H\u00c6\u0003J\u0011\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\bH\u00c6\u0003J\t\u0010\u001f\u001a\u00020\u0006H\u00c6\u0003J\t\u0010 \u001a\u00020\u0006H\u00c6\u0003J\t\u0010!\u001a\u00020\fH\u00c6\u0003J\t\u0010\"\u001a\u00020\fH\u00c6\u0003Ja\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\b2\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\fH\u00c6\u0001J\u0013\u0010$\u001a\u00020\u00062\b\u0010%\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010&\u001a\u00020\fH\u00d6\u0001J\t\u0010'\u001a\u00020\u0003H\u00d6\u0001R\u0019\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\n\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\r\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019\u00a8\u0006("}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/GatewayPixelMigrationResultDTO;", "", "pixelId", "", "sourceMetaPixelId", "enableAam", "", "aamField", "", "enableFirstPartyCookie", "enableAutomaticForkMetaPixelEvent", "estRuleCount", "", "migratedEstRuleCount", "(Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;ZZII)V", "getAamField", "()Ljava/util/List;", "getEnableAam", "()Z", "getEnableAutomaticForkMetaPixelEvent", "getEnableFirstPartyCookie", "getEstRuleCount", "()I", "getMigratedEstRuleCount", "getPixelId", "()Ljava/lang/String;", "getSourceMetaPixelId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class GatewayPixelMigrationResultDTO {
    @NotNull
    private final String pixelId;
    @NotNull
    private final String sourceMetaPixelId;
    private final boolean enableAam;
    @NotNull
    private final List<String> aamField;
    private final boolean enableFirstPartyCookie;
    private final boolean enableAutomaticForkMetaPixelEvent;
    private final int estRuleCount;
    private final int migratedEstRuleCount;

    public GatewayPixelMigrationResultDTO(@NotNull String pixelId, @NotNull String sourceMetaPixelId, boolean enableAam, @NotNull List<String> aamField, boolean enableFirstPartyCookie, boolean enableAutomaticForkMetaPixelEvent, int estRuleCount, int migratedEstRuleCount) {
        Intrinsics.checkNotNullParameter((Object)pixelId, (String)"pixelId");
        Intrinsics.checkNotNullParameter((Object)sourceMetaPixelId, (String)"sourceMetaPixelId");
        Intrinsics.checkNotNullParameter(aamField, (String)"aamField");
        this.pixelId = pixelId;
        this.sourceMetaPixelId = sourceMetaPixelId;
        this.enableAam = enableAam;
        this.aamField = aamField;
        this.enableFirstPartyCookie = enableFirstPartyCookie;
        this.enableAutomaticForkMetaPixelEvent = enableAutomaticForkMetaPixelEvent;
        this.estRuleCount = estRuleCount;
        this.migratedEstRuleCount = migratedEstRuleCount;
    }

    @NotNull
    public final String getPixelId() {
        return this.pixelId;
    }

    @NotNull
    public final String getSourceMetaPixelId() {
        return this.sourceMetaPixelId;
    }

    public final boolean getEnableAam() {
        return this.enableAam;
    }

    @NotNull
    public final List<String> getAamField() {
        return this.aamField;
    }

    public final boolean getEnableFirstPartyCookie() {
        return this.enableFirstPartyCookie;
    }

    public final boolean getEnableAutomaticForkMetaPixelEvent() {
        return this.enableAutomaticForkMetaPixelEvent;
    }

    public final int getEstRuleCount() {
        return this.estRuleCount;
    }

    public final int getMigratedEstRuleCount() {
        return this.migratedEstRuleCount;
    }

    @NotNull
    public final String component1() {
        return this.pixelId;
    }

    @NotNull
    public final String component2() {
        return this.sourceMetaPixelId;
    }

    public final boolean component3() {
        return this.enableAam;
    }

    @NotNull
    public final List<String> component4() {
        return this.aamField;
    }

    public final boolean component5() {
        return this.enableFirstPartyCookie;
    }

    public final boolean component6() {
        return this.enableAutomaticForkMetaPixelEvent;
    }

    public final int component7() {
        return this.estRuleCount;
    }

    public final int component8() {
        return this.migratedEstRuleCount;
    }

    @NotNull
    public final GatewayPixelMigrationResultDTO copy(@NotNull String pixelId, @NotNull String sourceMetaPixelId, boolean enableAam, @NotNull List<String> aamField, boolean enableFirstPartyCookie, boolean enableAutomaticForkMetaPixelEvent, int estRuleCount, int migratedEstRuleCount) {
        Intrinsics.checkNotNullParameter((Object)pixelId, (String)"pixelId");
        Intrinsics.checkNotNullParameter((Object)sourceMetaPixelId, (String)"sourceMetaPixelId");
        Intrinsics.checkNotNullParameter(aamField, (String)"aamField");
        return new GatewayPixelMigrationResultDTO(pixelId, sourceMetaPixelId, enableAam, aamField, enableFirstPartyCookie, enableAutomaticForkMetaPixelEvent, estRuleCount, migratedEstRuleCount);
    }

    public static /* synthetic */ GatewayPixelMigrationResultDTO copy$default(GatewayPixelMigrationResultDTO gatewayPixelMigrationResultDTO, String string, String string2, boolean bl, List list, boolean bl2, boolean bl3, int n, int n2, int n3, Object object) {
        if ((n3 & 1) != 0) {
            string = gatewayPixelMigrationResultDTO.pixelId;
        }
        if ((n3 & 2) != 0) {
            string2 = gatewayPixelMigrationResultDTO.sourceMetaPixelId;
        }
        if ((n3 & 4) != 0) {
            bl = gatewayPixelMigrationResultDTO.enableAam;
        }
        if ((n3 & 8) != 0) {
            list = gatewayPixelMigrationResultDTO.aamField;
        }
        if ((n3 & 0x10) != 0) {
            bl2 = gatewayPixelMigrationResultDTO.enableFirstPartyCookie;
        }
        if ((n3 & 0x20) != 0) {
            bl3 = gatewayPixelMigrationResultDTO.enableAutomaticForkMetaPixelEvent;
        }
        if ((n3 & 0x40) != 0) {
            n = gatewayPixelMigrationResultDTO.estRuleCount;
        }
        if ((n3 & 0x80) != 0) {
            n2 = gatewayPixelMigrationResultDTO.migratedEstRuleCount;
        }
        return gatewayPixelMigrationResultDTO.copy(string, string2, bl, list, bl2, bl3, n, n2);
    }

    @NotNull
    public String toString() {
        return "GatewayPixelMigrationResultDTO(pixelId=" + this.pixelId + ", sourceMetaPixelId=" + this.sourceMetaPixelId + ", enableAam=" + this.enableAam + ", aamField=" + this.aamField + ", enableFirstPartyCookie=" + this.enableFirstPartyCookie + ", enableAutomaticForkMetaPixelEvent=" + this.enableAutomaticForkMetaPixelEvent + ", estRuleCount=" + this.estRuleCount + ", migratedEstRuleCount=" + this.migratedEstRuleCount + ")";
    }

    public int hashCode() {
        int result = this.pixelId.hashCode();
        result = result * 31 + this.sourceMetaPixelId.hashCode();
        result = result * 31 + Boolean.hashCode(this.enableAam);
        result = result * 31 + ((Object)this.aamField).hashCode();
        result = result * 31 + Boolean.hashCode(this.enableFirstPartyCookie);
        result = result * 31 + Boolean.hashCode(this.enableAutomaticForkMetaPixelEvent);
        result = result * 31 + Integer.hashCode(this.estRuleCount);
        result = result * 31 + Integer.hashCode(this.migratedEstRuleCount);
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GatewayPixelMigrationResultDTO)) {
            return false;
        }
        GatewayPixelMigrationResultDTO gatewayPixelMigrationResultDTO = (GatewayPixelMigrationResultDTO)other;
        if (!Intrinsics.areEqual((Object)this.pixelId, (Object)gatewayPixelMigrationResultDTO.pixelId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.sourceMetaPixelId, (Object)gatewayPixelMigrationResultDTO.sourceMetaPixelId)) {
            return false;
        }
        if (this.enableAam != gatewayPixelMigrationResultDTO.enableAam) {
            return false;
        }
        if (!Intrinsics.areEqual(this.aamField, gatewayPixelMigrationResultDTO.aamField)) {
            return false;
        }
        if (this.enableFirstPartyCookie != gatewayPixelMigrationResultDTO.enableFirstPartyCookie) {
            return false;
        }
        if (this.enableAutomaticForkMetaPixelEvent != gatewayPixelMigrationResultDTO.enableAutomaticForkMetaPixelEvent) {
            return false;
        }
        if (this.estRuleCount != gatewayPixelMigrationResultDTO.estRuleCount) {
            return false;
        }
        return this.migratedEstRuleCount == gatewayPixelMigrationResultDTO.migratedEstRuleCount;
    }
}

