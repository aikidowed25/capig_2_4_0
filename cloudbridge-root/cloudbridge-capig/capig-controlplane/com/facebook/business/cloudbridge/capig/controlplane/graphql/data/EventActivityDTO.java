/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.expediagroup.graphql.generator.annotations.GraphQLName
 *  com.expediagroup.graphql.generator.scalars.ID
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.data;

import com.expediagroup.graphql.generator.annotations.GraphQLName;
import com.expediagroup.graphql.generator.scalars.ID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@GraphQLName(value="EventActivity")
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\nJ\u0016\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u0014\u0010\fJ\t\u0010\u0015\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0005H\u00c6\u0003JE\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0005H\u00c6\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u001a\u0010\u001bJ\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001f\u001a\u00020\u0007H\u00d6\u0001J\t\u0010 \u001a\u00020\u0005H\u00d6\u0001R\u0019\u0010\u0002\u001a\u00020\u0003\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\t\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\b\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011\u0082\u0002\u000b\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b!\u00a8\u0006!"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/EventActivityDTO;", "", "id", "Lcom/expediagroup/graphql/generator/scalars/ID;", "name", "", "receivedCount", "", "publishedCount", "lastUpdated", "(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getId-CJxqpO8", "()Ljava/lang/String;", "Ljava/lang/String;", "getLastUpdated", "getName", "getPublishedCount", "()I", "getReceivedCount", "component1", "component1-CJxqpO8", "component2", "component3", "component4", "component5", "copy", "copy-rywFWG8", "(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;)Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/EventActivityDTO;", "equals", "", "other", "hashCode", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class EventActivityDTO {
    @NotNull
    private final String id;
    @NotNull
    private final String name;
    private final int receivedCount;
    private final int publishedCount;
    @NotNull
    private final String lastUpdated;

    private EventActivityDTO(String id, String name, int receivedCount, int publishedCount, String lastUpdated) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)lastUpdated, (String)"lastUpdated");
        this.id = id;
        this.name = name;
        this.receivedCount = receivedCount;
        this.publishedCount = publishedCount;
        this.lastUpdated = lastUpdated;
    }

    @NotNull
    public final String getId-CJxqpO8() {
        return this.id;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final int getReceivedCount() {
        return this.receivedCount;
    }

    public final int getPublishedCount() {
        return this.publishedCount;
    }

    @NotNull
    public final String getLastUpdated() {
        return this.lastUpdated;
    }

    @NotNull
    public final String component1-CJxqpO8() {
        return this.id;
    }

    @NotNull
    public final String component2() {
        return this.name;
    }

    public final int component3() {
        return this.receivedCount;
    }

    public final int component4() {
        return this.publishedCount;
    }

    @NotNull
    public final String component5() {
        return this.lastUpdated;
    }

    @NotNull
    public final EventActivityDTO copy-rywFWG8(@NotNull String id, @NotNull String name, int receivedCount, int publishedCount, @NotNull String lastUpdated) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)lastUpdated, (String)"lastUpdated");
        return new EventActivityDTO(id, name, receivedCount, publishedCount, lastUpdated, null);
    }

    public static /* synthetic */ EventActivityDTO copy-rywFWG8$default(EventActivityDTO eventActivityDTO, String string, String string2, int n, int n2, String string3, int n3, Object object) {
        if ((n3 & 1) != 0) {
            string = eventActivityDTO.id;
        }
        if ((n3 & 2) != 0) {
            string2 = eventActivityDTO.name;
        }
        if ((n3 & 4) != 0) {
            n = eventActivityDTO.receivedCount;
        }
        if ((n3 & 8) != 0) {
            n2 = eventActivityDTO.publishedCount;
        }
        if ((n3 & 0x10) != 0) {
            string3 = eventActivityDTO.lastUpdated;
        }
        return eventActivityDTO.copy-rywFWG8(string, string2, n, n2, string3);
    }

    @NotNull
    public String toString() {
        return "EventActivityDTO(id=" + ID.toString-impl((String)this.id) + ", name=" + this.name + ", receivedCount=" + this.receivedCount + ", publishedCount=" + this.publishedCount + ", lastUpdated=" + this.lastUpdated + ")";
    }

    public int hashCode() {
        int result = ID.hashCode-impl((String)this.id);
        result = result * 31 + this.name.hashCode();
        result = result * 31 + Integer.hashCode(this.receivedCount);
        result = result * 31 + Integer.hashCode(this.publishedCount);
        result = result * 31 + this.lastUpdated.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EventActivityDTO)) {
            return false;
        }
        EventActivityDTO eventActivityDTO = (EventActivityDTO)other;
        if (!ID.equals-impl0((String)this.id, (String)eventActivityDTO.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.name, (Object)eventActivityDTO.name)) {
            return false;
        }
        if (this.receivedCount != eventActivityDTO.receivedCount) {
            return false;
        }
        if (this.publishedCount != eventActivityDTO.publishedCount) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.lastUpdated, (Object)eventActivityDTO.lastUpdated);
    }

    public /* synthetic */ EventActivityDTO(String id, String name, int receivedCount, int publishedCount, String lastUpdated, DefaultConstructorMarker $constructor_marker) {
        this(id, name, receivedCount, publishedCount, lastUpdated);
    }
}

