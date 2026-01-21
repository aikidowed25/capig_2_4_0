/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.datamodel.role;

import com.facebook.business.cloudbridge.datamodel.role.AdvertiserRole;
import com.facebook.business.cloudbridge.datamodel.role.AgencyRole;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0017\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u000f\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\u0003H\u0016J\u0006\u0010\b\u001a\u00020\u0003J\u0006\u0010\t\u001a\u00020\nJ\u0006\u0010\u000b\u001a\u00020\nR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\r"}, d2={"Lcom/facebook/business/cloudbridge/datamodel/role/Role;", "", "name", "", "(Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getDisplayName", "getTenantId", "isAdvertiserRole", "", "isAgencyRole", "Companion", "signals.cloudbridge.v2.libs.hub-datamodels.jar-java17"})
public class Role {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final String name;

    public Role(@JsonProperty(value="name") @NotNull String name) {
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        this.name = name;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final boolean isAgencyRole() {
        String[] stringArray = new String[]{"-"};
        List roleItem = StringsKt.split$default((CharSequence)this.name, (String[])stringArray, (boolean)false, (int)0, (int)6, null);
        return Intrinsics.areEqual(roleItem.get(0), (Object)"agency");
    }

    public final boolean isAdvertiserRole() {
        String[] stringArray = new String[]{"-"};
        List roleItem = StringsKt.split$default((CharSequence)this.name, (String[])stringArray, (boolean)false, (int)0, (int)6, null);
        return Intrinsics.areEqual(roleItem.get(0), (Object)"advertiser");
    }

    @NotNull
    public final String getTenantId() {
        String[] stringArray = new String[]{"-"};
        List roleItem = StringsKt.split$default((CharSequence)this.name, (String[])stringArray, (boolean)false, (int)0, (int)6, null);
        return Intrinsics.areEqual(roleItem.get(0), (Object)"advertiser") ? (String)roleItem.get(2) : "";
    }

    @NotNull
    public String getDisplayName() {
        return this.name;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004\u00a8\u0006\u0006"}, d2={"Lcom/facebook/business/cloudbridge/datamodel/role/Role$Companion;", "", "()V", "convert", "Lcom/facebook/business/cloudbridge/datamodel/role/Role;", "role", "signals.cloudbridge.v2.libs.hub-datamodels.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final Role convert(@NotNull Role role) {
            Intrinsics.checkNotNullParameter((Object)role, (String)"role");
            Object object = new String[]{"-"};
            List items = StringsKt.split$default((CharSequence)role.getName(), (String[])object, (boolean)false, (int)0, (int)6, null);
            object = (String)items.get(0);
            return Intrinsics.areEqual((Object)object, (Object)"advertiser") ? (Role)new AdvertiserRole(role.getName()) : (Intrinsics.areEqual((Object)object, (Object)"agency") ? (Role)new AgencyRole(role.getName()) : new Role(role.getName()));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

