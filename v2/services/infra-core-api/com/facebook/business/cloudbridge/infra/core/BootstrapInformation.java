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
package com.facebook.business.cloudbridge.infra.core;

import com.facebook.business.cloudbridge.commons.annotation.CoverageIgnore;
import com.facebook.business.cloudbridge.infra.core.BootstrapMigrationInformation;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.vertx.core.buffer.Buffer;
import io.vertx.core.json.JsonObject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@CoverageIgnore(reason="Tested and covered in root")
@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u000f\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\f\u001a\u00020\rH\u00d6\u0001J\t\u0010\u000e\u001a\u00020\u000fH\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0011"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/BootstrapInformation;", "", "bootstrapMigrationInformation", "Lcom/facebook/business/cloudbridge/infra/core/BootstrapMigrationInformation;", "(Lcom/facebook/business/cloudbridge/infra/core/BootstrapMigrationInformation;)V", "getBootstrapMigrationInformation", "()Lcom/facebook/business/cloudbridge/infra/core/BootstrapMigrationInformation;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "signals.cloudbridge.v2.services.infra-core-api.jar-java17"})
public final class BootstrapInformation {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final BootstrapMigrationInformation bootstrapMigrationInformation;

    public BootstrapInformation(@JsonProperty(value="bootstrap_migration_information") @NotNull BootstrapMigrationInformation bootstrapMigrationInformation) {
        Intrinsics.checkNotNullParameter((Object)bootstrapMigrationInformation, (String)"bootstrapMigrationInformation");
        this.bootstrapMigrationInformation = bootstrapMigrationInformation;
    }

    @NotNull
    public final BootstrapMigrationInformation getBootstrapMigrationInformation() {
        return this.bootstrapMigrationInformation;
    }

    @NotNull
    public final BootstrapMigrationInformation component1() {
        return this.bootstrapMigrationInformation;
    }

    @NotNull
    public final BootstrapInformation copy(@JsonProperty(value="bootstrap_migration_information") @NotNull BootstrapMigrationInformation bootstrapMigrationInformation) {
        Intrinsics.checkNotNullParameter((Object)bootstrapMigrationInformation, (String)"bootstrapMigrationInformation");
        return new BootstrapInformation(bootstrapMigrationInformation);
    }

    public static /* synthetic */ BootstrapInformation copy$default(BootstrapInformation bootstrapInformation, BootstrapMigrationInformation bootstrapMigrationInformation, int n, Object object) {
        if ((n & 1) != 0) {
            bootstrapMigrationInformation = bootstrapInformation.bootstrapMigrationInformation;
        }
        return bootstrapInformation.copy(bootstrapMigrationInformation);
    }

    @NotNull
    public String toString() {
        return "BootstrapInformation(bootstrapMigrationInformation=" + this.bootstrapMigrationInformation + ")";
    }

    public int hashCode() {
        return this.bootstrapMigrationInformation.hashCode();
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BootstrapInformation)) {
            return false;
        }
        BootstrapInformation bootstrapInformation = (BootstrapInformation)other;
        return Intrinsics.areEqual((Object)this.bootstrapMigrationInformation, (Object)bootstrapInformation.bootstrapMigrationInformation);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0004\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/BootstrapInformation$Companion;", "", "()V", "toBootstrapInformation", "Lcom/facebook/business/cloudbridge/infra/core/BootstrapInformation;", "byteArray", "", "toByteArray", "bootstrapInformation", "signals.cloudbridge.v2.services.infra-core-api.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final BootstrapInformation toBootstrapInformation(@NotNull byte[] byteArray) {
            Intrinsics.checkNotNullParameter((Object)byteArray, (String)"byteArray");
            Object object = new JsonObject(Buffer.buffer((byte[])byteArray)).mapTo(BootstrapInformation.class);
            Intrinsics.checkNotNullExpressionValue((Object)object, (String)"mapTo(...)");
            return (BootstrapInformation)object;
        }

        @NotNull
        public final byte[] toByteArray(@NotNull BootstrapInformation bootstrapInformation) {
            Intrinsics.checkNotNullParameter((Object)bootstrapInformation, (String)"bootstrapInformation");
            String string = JsonObject.mapFrom((Object)bootstrapInformation).toString();
            Intrinsics.checkNotNullExpressionValue((Object)string, (String)"toString(...)");
            String string2 = string;
            byte[] byArray = string2.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue((Object)byArray, (String)"getBytes(...)");
            return byArray;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

