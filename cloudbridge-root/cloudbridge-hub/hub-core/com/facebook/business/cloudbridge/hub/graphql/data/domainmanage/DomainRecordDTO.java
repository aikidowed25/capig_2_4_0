/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.data.domainmanage;

import com.facebook.business.cloudbridge.hub.graphql.data.domainmanage.DNSValidationStatusTypeDTO;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u00a2\u0006\u0002\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\bH\u00c6\u0003J\t\u0010\u001a\u001a\u00020\nH\u00c6\u0003JE\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nH\u00c6\u0001J\u0013\u0010\u001c\u001a\u00020\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001e\u001a\u00020\u001fH\u00d6\u0001J\t\u0010 \u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000f\u00a8\u0006!"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/domainmanage/DomainRecordDTO;", "", "type", "", "name", "value", "category", "active", "", "status", "Lcom/facebook/business/cloudbridge/hub/graphql/data/domainmanage/DNSValidationStatusTypeDTO;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/facebook/business/cloudbridge/hub/graphql/data/domainmanage/DNSValidationStatusTypeDTO;)V", "getActive", "()Z", "getCategory", "()Ljava/lang/String;", "getName", "getStatus", "()Lcom/facebook/business/cloudbridge/hub/graphql/data/domainmanage/DNSValidationStatusTypeDTO;", "getType", "getValue", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class DomainRecordDTO {
    @NotNull
    private final String type;
    @NotNull
    private final String name;
    @NotNull
    private final String value;
    @NotNull
    private final String category;
    private final boolean active;
    @NotNull
    private final DNSValidationStatusTypeDTO status;

    public DomainRecordDTO(@NotNull String type, @NotNull String name, @NotNull String value, @NotNull String category, boolean active, @NotNull DNSValidationStatusTypeDTO status2) {
        Intrinsics.checkNotNullParameter((Object)type, (String)"type");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)value, (String)"value");
        Intrinsics.checkNotNullParameter((Object)category, (String)"category");
        Intrinsics.checkNotNullParameter((Object)((Object)status2), (String)"status");
        this.type = type;
        this.name = name;
        this.value = value;
        this.category = category;
        this.active = active;
        this.status = status2;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    @NotNull
    public final String getCategory() {
        return this.category;
    }

    public final boolean getActive() {
        return this.active;
    }

    @NotNull
    public final DNSValidationStatusTypeDTO getStatus() {
        return this.status;
    }

    @NotNull
    public final String component1() {
        return this.type;
    }

    @NotNull
    public final String component2() {
        return this.name;
    }

    @NotNull
    public final String component3() {
        return this.value;
    }

    @NotNull
    public final String component4() {
        return this.category;
    }

    public final boolean component5() {
        return this.active;
    }

    @NotNull
    public final DNSValidationStatusTypeDTO component6() {
        return this.status;
    }

    @NotNull
    public final DomainRecordDTO copy(@NotNull String type, @NotNull String name, @NotNull String value, @NotNull String category, boolean active, @NotNull DNSValidationStatusTypeDTO status2) {
        Intrinsics.checkNotNullParameter((Object)type, (String)"type");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)value, (String)"value");
        Intrinsics.checkNotNullParameter((Object)category, (String)"category");
        Intrinsics.checkNotNullParameter((Object)((Object)status2), (String)"status");
        return new DomainRecordDTO(type, name, value, category, active, status2);
    }

    public static /* synthetic */ DomainRecordDTO copy$default(DomainRecordDTO domainRecordDTO, String string, String string2, String string3, String string4, boolean bl, DNSValidationStatusTypeDTO dNSValidationStatusTypeDTO, int n, Object object) {
        if ((n & 1) != 0) {
            string = domainRecordDTO.type;
        }
        if ((n & 2) != 0) {
            string2 = domainRecordDTO.name;
        }
        if ((n & 4) != 0) {
            string3 = domainRecordDTO.value;
        }
        if ((n & 8) != 0) {
            string4 = domainRecordDTO.category;
        }
        if ((n & 0x10) != 0) {
            bl = domainRecordDTO.active;
        }
        if ((n & 0x20) != 0) {
            dNSValidationStatusTypeDTO = domainRecordDTO.status;
        }
        return domainRecordDTO.copy(string, string2, string3, string4, bl, dNSValidationStatusTypeDTO);
    }

    @NotNull
    public String toString() {
        return "DomainRecordDTO(type=" + this.type + ", name=" + this.name + ", value=" + this.value + ", category=" + this.category + ", active=" + this.active + ", status=" + this.status + ")";
    }

    public int hashCode() {
        int result2 = this.type.hashCode();
        result2 = result2 * 31 + this.name.hashCode();
        result2 = result2 * 31 + this.value.hashCode();
        result2 = result2 * 31 + this.category.hashCode();
        result2 = result2 * 31 + Boolean.hashCode(this.active);
        result2 = result2 * 31 + this.status.hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DomainRecordDTO)) {
            return false;
        }
        DomainRecordDTO domainRecordDTO = (DomainRecordDTO)other;
        if (!Intrinsics.areEqual((Object)this.type, (Object)domainRecordDTO.type)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.name, (Object)domainRecordDTO.name)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.value, (Object)domainRecordDTO.value)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.category, (Object)domainRecordDTO.category)) {
            return false;
        }
        if (this.active != domainRecordDTO.active) {
            return false;
        }
        return this.status == domainRecordDTO.status;
    }
}

