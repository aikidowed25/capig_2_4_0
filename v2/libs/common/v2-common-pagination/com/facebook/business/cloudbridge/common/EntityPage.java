/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.common;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001d\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0002\u0010\u0007J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u00c6\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J+\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0006H\u00d6\u0001R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/cloudbridge/common/EntityPage;", "T", "", "items", "", "lastEvaluatedKey", "", "(Ljava/util/List;Ljava/lang/String;)V", "getItems", "()Ljava/util/List;", "getLastEvaluatedKey", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.common.v2-common-pagination.jar-java17"})
public final class EntityPage<T> {
    @NotNull
    private final List<T> items;
    @Nullable
    private final String lastEvaluatedKey;

    public EntityPage(@NotNull List<? extends T> items, @Nullable String lastEvaluatedKey) {
        Intrinsics.checkNotNullParameter(items, (String)"items");
        this.items = items;
        this.lastEvaluatedKey = lastEvaluatedKey;
    }

    @NotNull
    public final List<T> getItems() {
        return this.items;
    }

    @Nullable
    public final String getLastEvaluatedKey() {
        return this.lastEvaluatedKey;
    }

    @NotNull
    public final List<T> component1() {
        return this.items;
    }

    @Nullable
    public final String component2() {
        return this.lastEvaluatedKey;
    }

    @NotNull
    public final EntityPage<T> copy(@NotNull List<? extends T> items, @Nullable String lastEvaluatedKey) {
        Intrinsics.checkNotNullParameter(items, (String)"items");
        return new EntityPage<T>(items, lastEvaluatedKey);
    }

    public static /* synthetic */ EntityPage copy$default(EntityPage entityPage, List list, String string, int n, Object object) {
        if ((n & 1) != 0) {
            list = entityPage.items;
        }
        if ((n & 2) != 0) {
            string = entityPage.lastEvaluatedKey;
        }
        return entityPage.copy(list, string);
    }

    @NotNull
    public String toString() {
        return "EntityPage(items=" + this.items + ", lastEvaluatedKey=" + this.lastEvaluatedKey + ")";
    }

    public int hashCode() {
        int result = ((Object)this.items).hashCode();
        result = result * 31 + (this.lastEvaluatedKey == null ? 0 : this.lastEvaluatedKey.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EntityPage)) {
            return false;
        }
        EntityPage entityPage = (EntityPage)other;
        if (!Intrinsics.areEqual(this.items, entityPage.items)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.lastEvaluatedKey, (Object)entityPage.lastEvaluatedKey);
    }
}

