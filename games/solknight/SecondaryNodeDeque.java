/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class SecondaryNodeDeque implements Iterable {
    DualLinkNode sentinel;
    static ClientProtocolPhaseAndLevelState field_e;
    static String field_d;
    static java.applet.Applet field_c;
    static PlatformTask field_b;
    static String field_a;

    public static void clearStaticReferences(byte param0) {
        field_d = null;
        field_b = null;
        field_e = null;
        if (param0 == -61) {
          field_a = null;
          field_c = null;
          return;
        }
        field_a = (String) null;
        field_a = null;
        field_c = null;
    }

    final static Sprite[] loadSpriteStripByName(Archive param0, int param1, String param2, String param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        Sprite[] stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4_int = param0.getGroupIdByName(91, param3);
          var5 = param0.getFileIdByName(param2, -1, var4_int);
          if (param1 != -18362) {
            SecondaryNodeDeque.clearStaticReferences((byte) -114);
          }
          stackIn_3_0 = SecondaryNodeDeque.loadRgbSpriteFramesById(param0, param1 - 6521, var5, var4_int);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_6_0 = var4;
          stackIn_6_1 = new StringBuilder().append("ik.C(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
          if (param3 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    final static void resendQueuedProgressRequests(int param0, int param1) {
        int var3 = 0;
        ClientRequestAndFrameState var4 = null;
        LevelIntroAndArchiveRecord var5 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var3 = SolKnight.field_L ? 1 : 0;
        try {
          var4 = (ClientRequestAndFrameState) (MenuAndCacheResources.field_a.beginBackward((byte) 51));
          while (var4 != null) {
            FinalScoreAndPlayfieldState.writeProgressSubmission((byte) -109, var4, param0);
            var4 = (ClientRequestAndFrameState) (MenuAndCacheResources.field_a.nextBackward(param1 - 18934));
          }
          if (param1 != 18897) {
            field_c = (java.applet.Applet) null;
          }
          var5 = (LevelIntroAndArchiveRecord) (HighscoreMenuResources.field_b.beginBackward((byte) 51));
          while (var5 != null) {
            PlayfieldAndMenuResources.writeProgressDataRequest(param0, var5, (byte) 78);
            var5 = (LevelIntroAndArchiveRecord) (HighscoreMenuResources.field_b.nextBackward(param1 ^ -18853));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw MusicPatch.wrapClientException((Throwable) ((Object) var2), "ik.F(" + param0 + ',' + param1 + ')');
        }
    }

    private final static Sprite[] loadRgbSpriteFramesById(Archive param0, int param1, int param2, int param3) {
        RuntimeException var4 = null;
        Object stackIn_4_0 = null;
        Sprite[] stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != -24883) {
            SecondaryNodeDeque.clearStaticReferences((byte) -114);
          }
          if (SoundLoadingAndRankingState.decodeSpriteSheetFromArchive(param1 ^ -24921, param2, param3, param0)) {
            stackIn_6_0 = WhirlpoolHasher.createDecodedRgbSpriteFrames(255);
            return stackIn_6_0;
          }
          stackIn_4_0 = null;
          return (Sprite[]) (stackIn_4_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_9_0 = var4;
          stackIn_9_1 = new StringBuilder().append("ik.B(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final void addFirst(int param0, DualLinkNode param1) {
        try {
          if (null != param1.secondaryNext) {
            param1.unlinkSecondary(97);
          }
          param1.secondaryPrevious = this.sentinel;
          int var3_int = -27 / ((-58 - param0) / 51);
          param1.secondaryNext = this.sentinel.secondaryNext;
          param1.secondaryNext.secondaryPrevious = param1;
          param1.secondaryPrevious.secondaryNext = param1;
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "ik.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final DualLinkNode removeLast(byte param0) {
        DualLinkNode var2 = this.sentinel.secondaryPrevious;
        if (this.sentinel == var2) {
          return null;
        }
        if (param0 <= -105) {
          var2.unlinkSecondary(97);
          return var2;
        }
        DualLinkNode var3 = (DualLinkNode) null;
        this.addFirst(-40, (DualLinkNode) null);
        var2.unlinkSecondary(97);
        return var2;
    }

    public final Iterator iterator() {
        return (Iterator) ((Object) new SecondaryNodeDequeIterator(this));
    }

    private SecondaryNodeDeque() throws Throwable {
        throw new Error();
    }

    static {
        field_e = new ClientProtocolPhaseAndLevelState();
        field_d = "To Customer Support";
        field_a = "Password is valid";
    }
}
