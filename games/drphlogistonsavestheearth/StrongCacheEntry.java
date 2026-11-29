/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StrongCacheEntry extends WeightedCacheEntry {
    private Object field_I;
    static int[] field_J;
    static int field_G;
    static int field_D;
    static String field_E;
    static int field_F;
    static IndexedSprite[] field_A;
    static int field_z;
    static int[] field_y;
    static IntrusiveDeque field_C;
    static int field_B;

    final boolean isSoftReference(byte param0) {
        if (param0 != 28) {
          return false;
        }
        return false;
    }

    final Object getReferent(byte param0) {
        if (param0 <= 57) {
          ResourceArchive var3 = (ResourceArchive) null;
          StrongCacheEntry.loadIndexedSpriteFramesById(-9, true, -89, (ResourceArchive) null);
          return this.field_I;
        }
        return this.field_I;
    }

    final static IndexedSprite[] loadIndexedSpriteFramesById(int param0, boolean param1, int param2, ResourceArchive param3) {
        RuntimeException var4 = null;
        IndexedSprite[] stackIn_2_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!param1) {
            stackIn_2_0 = (IndexedSprite[]) null;
            return stackIn_2_0;
          }
          if (DisplayMode.decodeSpriteSheetFromArchive(param0, param3, param2, (byte) -98)) {
            return RegistrationAgreementPane.buildDecodedIndexedSpriteFrames(24782);
          }
          return null;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_9_0 = var4;
          stackIn_9_1 = new StringBuilder().append("rd.B(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    public static void clearRasterAndCacheEntryStatics(int param0) {
        field_y = null;
        field_C = null;
        field_J = null;
        field_E = null;
        field_A = null;
        if (param0 > -102) {
          StrongCacheEntry.decreaseSoundEffectsVolume(-77);
        }
    }

    final static void decreaseSoundEffectsVolume(int param0) {
        if (param0 != 300) {
          StrongCacheEntry.clearRasterAndCacheEntryStatics(37);
          if (SecondaryNodeDeque.field_e <= 10) {
            PendingReflectionCheck.setSoundEffectsVolume(0, (byte) 24);
            return;
          }
          PendingReflectionCheck.setSoundEffectsVolume(SecondaryNodeDeque.field_e - 10, (byte) 24);
          return;
        }
        if (SecondaryNodeDeque.field_e <= 10) {
          PendingReflectionCheck.setSoundEffectsVolume(0, (byte) 24);
          return;
        }
        PendingReflectionCheck.setSoundEffectsVolume(SecondaryNodeDeque.field_e - 10, (byte) 24);
    }

    StrongCacheEntry(Object param0, int param1) {
        super(param1);
        try {
          this.field_I = param0;
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "rd.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    static {
        field_E = "This password contains your email address, and would be easy to guess";
        field_J = new int[]{100, 100, 100, 100, 100, 300, 300, 200, 200, 100, 100, 200, 300, 200, 1000};
        DisplayNameSelectionPanel.configureMembershipSlideTiming((byte) 127, 50);
        field_y = new int[8192];
        field_C = new IntrusiveDeque();
    }
}
