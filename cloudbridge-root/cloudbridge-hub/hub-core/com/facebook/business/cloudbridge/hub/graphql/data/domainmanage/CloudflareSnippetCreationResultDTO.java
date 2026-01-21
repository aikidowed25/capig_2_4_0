/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.data.domainmanage;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000b\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\t\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/domainmanage/CloudflareSnippetCreationResultDTO;", "", "isCreationSuccessful", "", "detail", "", "(ZLjava/lang/String;)V", "getDetail", "()Ljava/lang/String;", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class CloudflareSnippetCreationResultDTO {
    private final boolean isCreationSuccessful;
    @NotNull
    private final String detail;

    public CloudflareSnippetCreationResultDTO(boolean isCreationSuccessful, @NotNull String detail) {
        Intrinsics.checkNotNullParameter((Object)detail, (String)"detail");
        this.isCreationSuccessful = isCreationSuccessful;
        this.detail = detail;
    }

    public /* synthetic */ CloudflareSnippetCreationResultDTO(boolean bl, String string, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            bl = true;
        }
        if ((n & 2) != 0) {
            string = "";
        }
        this(bl, string);
    }

    public final boolean isCreationSuccessful() {
        return this.isCreationSuccessful;
    }

    @NotNull
    public final String getDetail() {
        return this.detail;
    }

    public final boolean component1() {
        return this.isCreationSuccessful;
    }

    @NotNull
    public final String component2() {
        return this.detail;
    }

    @NotNull
    public final CloudflareSnippetCreationResultDTO copy(boolean isCreationSuccessful, @NotNull String detail) {
        Intrinsics.checkNotNullParameter((Object)detail, (String)"detail");
        return new CloudflareSnippetCreationResultDTO(isCreationSuccessful, detail);
    }

    public static /* synthetic */ CloudflareSnippetCreationResultDTO copy$default(CloudflareSnippetCreationResultDTO cloudflareSnippetCreationResultDTO, boolean bl, String string, int n, Object object) {
        if ((n & 1) != 0) {
            bl = cloudflareSnippetCreationResultDTO.isCreationSuccessful;
        }
        if ((n & 2) != 0) {
            string = cloudflareSnippetCreationResultDTO.detail;
        }
        return cloudflareSnippetCreationResultDTO.copy(bl, string);
    }

    @NotNull
    public String toString() {
        return "CloudflareSnippetCreationResultDTO(isCreationSuccessful=" + this.isCreationSuccessful + ", detail=" + this.detail + ")";
    }

    public int hashCode() {
        int result2 = Boolean.hashCode(this.isCreationSuccessful);
        result2 = result2 * 31 + this.detail.hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CloudflareSnippetCreationResultDTO)) {
            return false;
        }
        CloudflareSnippetCreationResultDTO cloudflareSnippetCreationResultDTO = (CloudflareSnippetCreationResultDTO)other;
        if (this.isCreationSuccessful != cloudflareSnippetCreationResultDTO.isCreationSuccessful) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.detail, (Object)cloudflareSnippetCreationResultDTO.detail);
    }

    public CloudflareSnippetCreationResultDTO() {
        this(false, null, 3, null);
    }
}

