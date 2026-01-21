/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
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
package com.facebook.business.cloudbridge.hub.web.backup.encryption;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.vertx.core.buffer.Buffer;
import io.vertx.core.json.JsonObject;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0019\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\b\u0010\u0011\u001a\u00020\u0012H\u0016R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/backup/encryption/BackupDataEncrypted;", "", "iv", "", "backupData", "([B[B)V", "getBackupData", "()[B", "getIv", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class BackupDataEncrypted {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final byte[] iv;
    @NotNull
    private final byte[] backupData;

    public BackupDataEncrypted(@JsonProperty(value="IV") @NotNull byte[] iv, @JsonProperty(value="BACKUP_CONFIG") @NotNull byte[] backupData) {
        Intrinsics.checkNotNullParameter((Object)iv, (String)"iv");
        Intrinsics.checkNotNullParameter((Object)backupData, (String)"backupData");
        this.iv = iv;
        this.backupData = backupData;
    }

    @NotNull
    public final byte[] getIv() {
        return this.iv;
    }

    @NotNull
    public final byte[] getBackupData() {
        return this.backupData;
    }

    @NotNull
    public String toString() {
        String string = JsonObject.mapFrom((Object)this).toString();
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"toString(...)");
        return string;
    }

    @NotNull
    public final byte[] component1() {
        return this.iv;
    }

    @NotNull
    public final byte[] component2() {
        return this.backupData;
    }

    @NotNull
    public final BackupDataEncrypted copy(@JsonProperty(value="IV") @NotNull byte[] iv, @JsonProperty(value="BACKUP_CONFIG") @NotNull byte[] backupData) {
        Intrinsics.checkNotNullParameter((Object)iv, (String)"iv");
        Intrinsics.checkNotNullParameter((Object)backupData, (String)"backupData");
        return new BackupDataEncrypted(iv, backupData);
    }

    public static /* synthetic */ BackupDataEncrypted copy$default(BackupDataEncrypted backupDataEncrypted, byte[] byArray, byte[] byArray2, int n, Object object) {
        if ((n & 1) != 0) {
            byArray = backupDataEncrypted.iv;
        }
        if ((n & 2) != 0) {
            byArray2 = backupDataEncrypted.backupData;
        }
        return backupDataEncrypted.copy(byArray, byArray2);
    }

    public int hashCode() {
        int result2 = Arrays.hashCode(this.iv);
        result2 = result2 * 31 + Arrays.hashCode(this.backupData);
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BackupDataEncrypted)) {
            return false;
        }
        BackupDataEncrypted backupDataEncrypted = (BackupDataEncrypted)other;
        if (!Intrinsics.areEqual((Object)this.iv, (Object)backupDataEncrypted.iv)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.backupData, (Object)backupDataEncrypted.backupData);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0004\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/backup/encryption/BackupDataEncrypted$Companion;", "", "()V", "deserialize", "Lcom/facebook/business/cloudbridge/hub/web/backup/encryption/BackupDataEncrypted;", "byteArray", "", "serialize", "backupDataEncrypted", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final BackupDataEncrypted deserialize(@NotNull byte[] byteArray) {
            Intrinsics.checkNotNullParameter((Object)byteArray, (String)"byteArray");
            Object object = new JsonObject(Buffer.buffer((byte[])byteArray)).mapTo(BackupDataEncrypted.class);
            Intrinsics.checkNotNullExpressionValue((Object)object, (String)"mapTo(...)");
            return (BackupDataEncrypted)object;
        }

        @NotNull
        public final byte[] serialize(@NotNull BackupDataEncrypted backupDataEncrypted) {
            Intrinsics.checkNotNullParameter((Object)backupDataEncrypted, (String)"backupDataEncrypted");
            String string = backupDataEncrypted.toString();
            byte[] byArray = string.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue((Object)byArray, (String)"getBytes(...)");
            return byArray;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

