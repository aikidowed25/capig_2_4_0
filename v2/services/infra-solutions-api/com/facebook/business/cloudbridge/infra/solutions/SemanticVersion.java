/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlin.text.MatchResult
 *  kotlin.text.Regex
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.infra.solutions;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0086\b\u0018\u0000 \u001f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u001fB;\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0002\u0010\tJ\u0011\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0000H\u0096\u0002J\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J?\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007H\u00c6\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u0012\u001a\u0004\u0018\u00010\u001bH\u00d6\u0003J\t\u0010\u001c\u001a\u00020\u0003H\u00d6\u0001J\b\u0010\u001d\u001a\u00020\u0007H\u0016J\f\u0010\u001e\u001a\u00020\u001a*\u00020\u0007H\u0002R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b\u00a8\u0006 "}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/SemanticVersion;", "", "major", "", "minor", "patch", "preRelease", "", "buildMetadata", "(IIILjava/lang/String;Ljava/lang/String;)V", "getBuildMetadata", "()Ljava/lang/String;", "getMajor", "()I", "getMinor", "getPatch", "getPreRelease", "compareTo", "other", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "", "hashCode", "toString", "isNumeric", "Companion", "signals.cloudbridge.v2.services.infra-solutions-api.jar-java17"})
@SourceDebugExtension(value={"SMAP\nSemanticVersion.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticVersion.kt\ncom/facebook/business/cloudbridge/infra/solutions/SemanticVersion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,132:1\n1#2:133\n*E\n"})
public final class SemanticVersion
implements Comparable<SemanticVersion> {
    @NotNull
    public static final Companion Companion = new Companion(null);
    private final int major;
    private final int minor;
    private final int patch;
    @Nullable
    private final String preRelease;
    @Nullable
    private final String buildMetadata;

    public SemanticVersion(int major, int minor, int patch, @Nullable String preRelease, @Nullable String buildMetadata) {
        CharSequence charSequence;
        this.major = major;
        this.minor = minor;
        this.patch = patch;
        this.preRelease = preRelease;
        this.buildMetadata = buildMetadata;
        if (!(this.major >= 0)) {
            boolean $i$a$-require-SemanticVersion$62 = false;
            String $i$a$-require-SemanticVersion$62 = "Major version must be a positive number";
            throw new IllegalArgumentException($i$a$-require-SemanticVersion$62.toString());
        }
        if (!(this.minor >= 0)) {
            boolean $i$a$-require-SemanticVersion$72 = false;
            String $i$a$-require-SemanticVersion$72 = "Minor version must be a positive number";
            throw new IllegalArgumentException($i$a$-require-SemanticVersion$72.toString());
        }
        if (!(this.patch >= 0)) {
            boolean $i$a$-require-SemanticVersion$82 = false;
            String $i$a$-require-SemanticVersion$82 = "Patch version must be a positive number";
            throw new IllegalArgumentException($i$a$-require-SemanticVersion$82.toString());
        }
        if (this.preRelease != null && !new Regex("[\\dA-z\\-]+(?:\\.[\\dA-z\\-]+)*").matches(charSequence = (CharSequence)this.preRelease)) {
            boolean $i$a$-require-SemanticVersion$92 = false;
            String $i$a$-require-SemanticVersion$92 = "Pre-release version is not valid";
            throw new IllegalArgumentException($i$a$-require-SemanticVersion$92.toString());
        }
        if (this.buildMetadata != null && !new Regex("[\\dA-z\\-]+(?:\\.[\\dA-z\\-]+)*").matches(charSequence = (CharSequence)this.buildMetadata)) {
            boolean bl = false;
            String string = "Build metadata is not valid";
            throw new IllegalArgumentException(string.toString());
        }
    }

    public /* synthetic */ SemanticVersion(int n, int n2, int n3, String string, String string2, int n4, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n4 & 1) != 0) {
            n = 0;
        }
        if ((n4 & 2) != 0) {
            n2 = 0;
        }
        if ((n4 & 4) != 0) {
            n3 = 0;
        }
        if ((n4 & 8) != 0) {
            string = null;
        }
        if ((n4 & 0x10) != 0) {
            string2 = null;
        }
        this(n, n2, n3, string, string2);
    }

    public final int getMajor() {
        return this.major;
    }

    public final int getMinor() {
        return this.minor;
    }

    public final int getPatch() {
        return this.patch;
    }

    @Nullable
    public final String getPreRelease() {
        return this.preRelease;
    }

    @Nullable
    public final String getBuildMetadata() {
        return this.buildMetadata;
    }

    @NotNull
    public String toString() {
        StringBuilder stringBuilder;
        StringBuilder $this$toString_u24lambda_u245 = stringBuilder = new StringBuilder();
        boolean bl = false;
        $this$toString_u24lambda_u245.append(this.major + "." + this.minor + "." + this.patch);
        if (this.preRelease != null) {
            $this$toString_u24lambda_u245.append('-');
            $this$toString_u24lambda_u245.append(this.preRelease);
        }
        if (this.buildMetadata != null) {
            $this$toString_u24lambda_u245.append('+');
            $this$toString_u24lambda_u245.append(this.buildMetadata);
        }
        String string = stringBuilder.toString();
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"toString(...)");
        return string;
    }

    @Override
    public int compareTo(@NotNull SemanticVersion other) {
        Intrinsics.checkNotNullParameter((Object)other, (String)"other");
        if (this.major > other.major) {
            return 1;
        }
        if (this.major < other.major) {
            return -1;
        }
        if (this.minor > other.minor) {
            return 1;
        }
        if (this.minor < other.minor) {
            return -1;
        }
        if (this.patch > other.patch) {
            return 1;
        }
        if (this.patch < other.patch) {
            return -1;
        }
        if (this.preRelease == null && other.preRelease == null) {
            return 0;
        }
        if (this.preRelease != null && other.preRelease == null) {
            return -1;
        }
        if (this.preRelease == null && other.preRelease != null) {
            return 1;
        }
        String string = this.preRelease;
        if (string == null) {
            string = "";
        }
        String[] stringArray = new String[]{"."};
        List parts = StringsKt.split$default((CharSequence)string, (String[])stringArray, (boolean)false, (int)0, (int)6, null);
        String string2 = other.preRelease;
        if (string2 == null) {
            string2 = "";
        }
        String[] stringArray2 = new String[]{"."};
        List otherParts = StringsKt.split$default((CharSequence)string2, (String[])stringArray2, (boolean)false, (int)0, (int)6, null);
        int i = 0;
        int endIndex = RangesKt.coerceAtMost((int)parts.size(), (int)otherParts.size()) - 1;
        if (i <= endIndex) {
            while (true) {
                String otherPart;
                String part;
                if (!Intrinsics.areEqual((Object)(part = (String)parts.get(i)), (Object)(otherPart = (String)otherParts.get(i)))) {
                    boolean partIsNumeric = this.isNumeric(part);
                    boolean otherPartIsNumeric = this.isNumeric(otherPart);
                    if (partIsNumeric && !otherPartIsNumeric) {
                        return -1;
                    }
                    if (!partIsNumeric && otherPartIsNumeric) {
                        return 1;
                    }
                    if (!partIsNumeric && !otherPartIsNumeric) {
                        if (part.compareTo(otherPart) > 0) {
                            return 1;
                        }
                        if (part.compareTo(otherPart) < 0) {
                            return -1;
                        }
                    } else {
                        int otherPartInt;
                        int partInt = Integer.parseInt(part);
                        if (partInt > (otherPartInt = Integer.parseInt(otherPart))) {
                            return 1;
                        }
                        if (partInt < otherPartInt) {
                            return -1;
                        }
                    }
                }
                if (i == endIndex) break;
                ++i;
            }
        }
        if (parts.size() == endIndex + 1 && otherParts.size() > endIndex + 1) {
            return -1;
        }
        if (parts.size() > endIndex + 1 && otherParts.size() == endIndex + 1) {
            return 1;
        }
        return 0;
    }

    private final boolean isNumeric(String $this$isNumeric) {
        CharSequence charSequence = $this$isNumeric;
        return new Regex("\\d+").matches(charSequence);
    }

    public final int component1() {
        return this.major;
    }

    public final int component2() {
        return this.minor;
    }

    public final int component3() {
        return this.patch;
    }

    @Nullable
    public final String component4() {
        return this.preRelease;
    }

    @Nullable
    public final String component5() {
        return this.buildMetadata;
    }

    @NotNull
    public final SemanticVersion copy(int major, int minor, int patch, @Nullable String preRelease, @Nullable String buildMetadata) {
        return new SemanticVersion(major, minor, patch, preRelease, buildMetadata);
    }

    public static /* synthetic */ SemanticVersion copy$default(SemanticVersion semanticVersion, int n, int n2, int n3, String string, String string2, int n4, Object object) {
        if ((n4 & 1) != 0) {
            n = semanticVersion.major;
        }
        if ((n4 & 2) != 0) {
            n2 = semanticVersion.minor;
        }
        if ((n4 & 4) != 0) {
            n3 = semanticVersion.patch;
        }
        if ((n4 & 8) != 0) {
            string = semanticVersion.preRelease;
        }
        if ((n4 & 0x10) != 0) {
            string2 = semanticVersion.buildMetadata;
        }
        return semanticVersion.copy(n, n2, n3, string, string2);
    }

    public int hashCode() {
        int result = Integer.hashCode(this.major);
        result = result * 31 + Integer.hashCode(this.minor);
        result = result * 31 + Integer.hashCode(this.patch);
        result = result * 31 + (this.preRelease == null ? 0 : this.preRelease.hashCode());
        result = result * 31 + (this.buildMetadata == null ? 0 : this.buildMetadata.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SemanticVersion)) {
            return false;
        }
        SemanticVersion semanticVersion = (SemanticVersion)other;
        if (this.major != semanticVersion.major) {
            return false;
        }
        if (this.minor != semanticVersion.minor) {
            return false;
        }
        if (this.patch != semanticVersion.patch) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.preRelease, (Object)semanticVersion.preRelease)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.buildMetadata, (Object)semanticVersion.buildMetadata);
    }

    public SemanticVersion() {
        this(0, 0, 0, null, null, 31, null);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/SemanticVersion$Companion;", "", "()V", "parse", "Lcom/facebook/business/cloudbridge/infra/solutions/SemanticVersion;", "version", "", "signals.cloudbridge.v2.services.infra-solutions-api.jar-java17"})
    @SourceDebugExtension(value={"SMAP\nSemanticVersion.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticVersion.kt\ncom/facebook/business/cloudbridge/infra/solutions/SemanticVersion$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,132:1\n1#2:133\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final SemanticVersion parse(@NotNull String version) {
            CharSequence charSequence;
            CharSequence charSequence2;
            String string;
            int n;
            int n2;
            int n3;
            Intrinsics.checkNotNullParameter((Object)version, (String)"version");
            if (Intrinsics.areEqual((Object)version, (Object)"nightly")) {
                return new SemanticVersion(0, 0, 0, null, null, 24, null);
            }
            String sevVersion = version.charAt(0) == 'v' ? StringsKt.drop((String)version, (int)1) : version;
            String versionRegex = "(0|[1-9]\\d*)\\.(0|[1-9]\\d*)\\.(0|[1-9]\\d*)";
            String metaDataRegex = "(?:-([\\dA-z\\-]+(?:\\.[\\dA-z\\-]+)*))?(?:\\+([\\dA-z\\-]+(?:\\.[\\dA-z\\-]+)*))?";
            Regex pattern = new Regex(StringsKt.trimMargin$default((String)(versionRegex + metaDataRegex), null, (int)1, null));
            MatchResult matchResult = pattern.matchEntire((CharSequence)sevVersion);
            if (matchResult == null) {
                throw new IllegalArgumentException("Invalid version string [" + version + "]");
            }
            MatchResult result = matchResult;
            int n4 = Integer.parseInt((String)result.getGroupValues().get(1));
            int n5 = Integer.parseInt((String)result.getGroupValues().get(2));
            int n6 = Integer.parseInt((String)result.getGroupValues().get(3));
            CharSequence charSequence3 = (CharSequence)result.getGroupValues().get(4);
            if (charSequence3.length() == 0) {
                n3 = n6;
                n2 = n5;
                n = n4;
                boolean bl = false;
                string = null;
                n4 = n;
                n5 = n2;
                n6 = n3;
                charSequence2 = string;
            } else {
                charSequence2 = charSequence3;
            }
            String string2 = (String)charSequence2;
            charSequence3 = (CharSequence)result.getGroupValues().get(5);
            if (charSequence3.length() == 0) {
                string = string2;
                n3 = n6;
                n2 = n5;
                n = n4;
                boolean bl = false;
                Object var13_13 = null;
                n4 = n;
                n5 = n2;
                n6 = n3;
                string2 = string;
                charSequence = var13_13;
            } else {
                charSequence = charSequence3;
            }
            String string3 = (String)charSequence;
            String string4 = string2;
            int n7 = n6;
            int n8 = n5;
            int n9 = n4;
            return new SemanticVersion(n9, n8, n7, string4, string3);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

