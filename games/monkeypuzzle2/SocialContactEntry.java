/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SocialContactEntry extends WidgetStyleProperties {
    String field_bb;
    static int field_cb;
    static int field_eb;
    static int[] field_fb;
    String field_db;
    int field_gb;
    static String[] field_hb;

    final static int getStartupLoadingPercent(byte param0) {
        if (param0 < 5) {
          SocialContactEntry.exitFullscreen(-39);
        }
        if (SliderPainter.field_a < 2) {
          return 0;
        }
        if (ClientNoticeTextResources.field_h != 0) {
          if (ClientStartupAndDialogSupport.field_a != null) {
            if (!ClientStartupAndDialogSupport.field_a.ensureIndexLoaded(-58)) {
              return 14;
            }
            if (!ClientStartupAndDialogSupport.field_a.hasGroupName("", (byte) -102)) {
              return 29;
            }
            if (!ClientStartupAndDialogSupport.field_a.tryLoadGroupByName(0, "")) {
              return 29;
            }
          }
          if (!RadialSelectorWidget.field_B.ensureIndexLoaded(93)) {
            return 43;
          }
          if (!RadialSelectorWidget.field_B.tryLoadGroupByName(0, "commonui")) {
            return 57;
          }
          if (!DebouncedFieldValidator.field_a.ensureIndexLoaded(-90)) {
            return 71;
          }
          if (!DebouncedFieldValidator.field_a.tryLoadGroupByName(0, "commonui")) {
            return 80;
          }
          if (!WidgetStyleProperties.field_m.ensureIndexLoaded(-47)) {
            return 82;
          }
          if (!WidgetStyleProperties.field_m.tryLoadAllGroups(0)) {
            return 86;
          }
        } else {
          if (!RadialSelectorWidget.field_B.ensureIndexLoaded(-46)) {
            return 20;
          }
          if (!RadialSelectorWidget.field_B.tryLoadGroupByName(0, "commonui")) {
            return 40;
          }
          if (!DebouncedFieldValidator.field_a.ensureIndexLoaded(-59)) {
            return 50;
          }
          if (!DebouncedFieldValidator.field_a.tryLoadGroupByName(0, "commonui")) {
            return 60;
          }
          if (!WidgetStyleProperties.field_m.ensureIndexLoaded(107)) {
            return 70;
          }
          if (!WidgetStyleProperties.field_m.tryLoadAllGroups(0)) {
            return 80;
          }
        }
        return 100;
    }

    final static void loadPuzzleLevel(int param0, byte param1) {
        int var6_int = 0;
        int[] array$1 = null;
        int var15 = 0;
        int[] array$0 = null;
        int stackIn_6_0 = 0;
        RuntimeException decompiledCaughtException = null;
        byte[] var2 = null;
        RuntimeException var2_ref = null;
        PacketBuffer var3 = null;
        int var4 = 0;
        int var5 = 0;
        int[] var6 = null;
        int[] var7 = null;
        int var8 = 0;
        int var9 = 0;
        PuzzlePiece var9_ref_ki = null;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var16 = 0;
        byte[] var17 = null;
        byte[] var18 = null;
        Object var19 = null;
        PuzzlePiece var19_ref = null;
        int[] var20 = null;
        int[] var21 = null;
        byte[] var22 = null;
        int[] var23 = null;
        int[] var24 = null;
        int var8Lifetime1;
        int var8Lifetime2;
        int var9Lifetime1;
        int var10Lifetime1;
        int var11Lifetime1;
        int var13Lifetime1;
        int var14Lifetime1;
        var19 = null;
        var16 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          var22 = NodeHashTableIterator.field_d.getFileByName("level" + param0, "", param1 + 49);
          var18 = var22;
          var17 = var18;
          var2 = var17;
          if (var17 == null) {
            return;
          }
          var3 = new PacketBuffer(var22);
          stackIn_6_0 = (var3.readUnsignedByte((byte) 114) != SceneModeSupport.field_a) ? 0 : 1;
          var4 = stackIn_6_0;
          SceneModeSupport.setSceneMode(true, var3.readUnsignedByte((byte) 114));
          var5 = var3.readUnsignedShort(17277);
          if (var4 != 0) {
            for (var6_int = 0; var5 > var6_int; var6_int++) {
              var19_ref = (PuzzlePiece) (GameAssetsAndSpriteSupport.field_b.removeLast(param1 + 4069));
              var19_ref.decodeAnchoredPiece((byte) 126, var3);
              GameAssetsAndSpriteSupport.field_b.addFirst(-8212, var19_ref);
            }
            var5 = var3.readUnsignedShort(17277);
          }
          var23 = new int[var5];
          var20 = var23;
          var6 = var20;
          VineDistanceConstraint.field_o = 0;
          var24 = new int[var5];
          var21 = var24;
          var7 = var21;
          for (var8 = 0; var5 > var8; var8++) {
            var9_ref_ki = (PuzzlePiece) (GameAssetsAndSpriteSupport.field_b.removeLast(4011));
            var9_ref_ki.decodeAnchoredPiece((byte) 116, var3);
            if (var9_ref_ki.field_w == 2) {
              EmailAvailabilityQuery.queueTutorialHint(3, true);
            } else {
              if (3 != var9_ref_ki.field_w) {
                if (5 == var9_ref_ki.field_w) {
                  EmailAvailabilityQuery.queueTutorialHint(2, true);
                }
              } else {
                EmailAvailabilityQuery.queueTutorialHint(4, true);
              }
            }
            var9_ref_ki.drawPieceCollisionMask((byte) -113);
            var6[var8] = (int)var9_ref_ki.field_B;
            var7[var8] = (int)var9_ref_ki.field_q;
            if (var9_ref_ki.field_w == 0) {
              VineDistanceConstraint.field_o = VineDistanceConstraint.field_o + 1;
            }
            GameMenuAndGuestPlaySupport.field_a.addFirst(-8212, var9_ref_ki);
          }
          if (param1 != -58) {
            field_hb = (String[]) null;
          }
          for (var8Lifetime1 = 1; var5 > var8Lifetime1; var8Lifetime1++) {
            var9 = var8Lifetime1 - 1;
            var10 = var23[var8Lifetime1];
            var11 = var24[var8Lifetime1];
            while (var9 >= 0) {
              if (var10 < var23[var9]) {
                var6[var9 + 1] = var23[var9];
                var7[1 + var9] = var24[var9];
                var9--;
                continue;
              }
              break;
            }
            var6[1 + var9] = var10;
            var7[1 + var9] = var11;
          }
          var8Lifetime2 = 15;
          var9Lifetime1 = var23[0];
          var10Lifetime1 = var23[0];
          ArchiveLoadingProgress.field_f = new int[32];
          GameConnectionPhase.field_c = 0;
          SliderPainter.field_e = new int[32][4];
          var11Lifetime1 = var24[0];
          var12 = 0;
          for (var13 = 1; var13 < var5; var13++) {
            if (var8Lifetime2 < var23[var13] - var9Lifetime1) {
              ArchiveLoadingProgress.field_f[var12] = (var9Lifetime1 + var10Lifetime1) / 2;
              var14 = var11Lifetime1 / StartupStatusAndSpriteResources.field_a[0].field_n + 1;
              array$1 = new int[var14];
              SliderPainter.field_e[var12] = array$1;
              for (var15 = 0; var14 > var15; var15++) {
                SliderPainter.field_e[var12][var15] = ClientClockAndRandomSupport.nextBoundedRandomInt((byte) -128, 16);
              }
              var11Lifetime1 = var24[var13];
              var12++;
              var9Lifetime1 = var23[var13];
            }
            if (var11Lifetime1 < var24[var13]) {
              var11Lifetime1 = var24[var13];
            }
            var10Lifetime1 = var23[var13];
          }
          ArchiveLoadingProgress.field_f[var12] = (var10Lifetime1 + var9Lifetime1) / 2;
          var13Lifetime1 = var11Lifetime1 / StartupStatusAndSpriteResources.field_a[0].field_n + 1;
          array$0 = new int[var13Lifetime1];
          SliderPainter.field_e[var12] = array$0;
          for (var14Lifetime1 = 0; var14Lifetime1 < var13Lifetime1; var14Lifetime1++) {
            SliderPainter.field_e[var12][var14Lifetime1] = ClientClockAndRandomSupport.nextBoundedRandomInt((byte) 92, 16);
          }
          var12++;
          GameConnectionPhase.field_c = var12;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) var2_ref), "rb.B(" + param0 + ',' + param1 + ')');
        }
    }

    public static void resetStaticState(int param0) {
        field_fb = null;
        field_hb = null;
        if (param0 > -114) {
          field_eb = -20;
        }
    }

    final static void exitFullscreen(int param0) {
        ValidationStatusIcon.detachCanvasInputListeners(AwtRasterBuffer.field_f, (byte) -125);
        if (param0 != 3591) {
          field_eb = -116;
        }
        AwtRasterBuffer.field_f.exitFullscreen((byte) -107, TextAccountCredentials.field_k);
        IntHashTable.field_e.requestFocus();
        AwtRasterBuffer.field_f = null;
    }

    SocialContactEntry() {
        super(0L, (WidgetStyleProperties) null);
    }

    static {
        field_hb = new String[]{"Explorer in the Mist", "King of the Jungle", "Nut Cracker", "See No Monkey", "Hear No Monkey", "Speak No Monkey", "Monkeying Around", "Bad Monkey", "Naughty Monkey", "Cheeky Monkey"};
    }
}
