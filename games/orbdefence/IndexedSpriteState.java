/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class IndexedSpriteState {
    int field_g;
    static QuickChatParameterType field_a;
    int field_h;
    static PlatformTask field_f;
    int field_d;
    int field_c;
    int field_b;
    int field_i;
    static int[] field_j;
    static String field_e;

    final static boolean hasGameplayInputOverlay(int param0) {
        boolean stackIn_9_0 = false;
        if (param0 != 0) {
          field_j = (int[]) null;
        }
        stackIn_9_0 = (ArchiveSourceManager.field_j != null) || (HighscoreTable.hasMenuOverlay(1024)) || (ClientResourceSupport.field_h != null) || (StagedArchiveLoader.hasSecondaryGameplayOverlay(-1));
        return stackIn_9_0;
    }

    public static void clearStaticReferences(byte param0) {
        int var1 = 67 / ((66 - param0) / 58);
        field_a = null;
        field_j = null;
        field_f = null;
        field_e = null;
    }

    final static void setMusicVolume(int param0, int param1) {
        ImageProducerRasterBuffer.field_g = param0;
        if (MenuSelectionInput.field_c != null) {
          MenuSelectionInput.field_c.setMasterVolume(param0, 111);
        }
        if (ChatAndAccountNameSupport.field_f != null) {
          ChatAndAccountNameSupport.field_f.setVolume(0, param0);
        }
        if (param1 != -23235) {
          field_f = (PlatformTask) null;
        }
    }

    final static void writeIntegerLookupQuery(int param0, int param1, PendingIntegerLookup param2) {
        BitPacketBuffer var3 = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        try {
          var3 = GameOutputPacketState.field_b;
          var3.writeCipheredByte(param1, 126);
          var3.writeByte(2, -29);
          var3.writeByte(0, -63);
          var3.writeByte(param2.field_h, -21);
          if (param0 >= -11) {
            field_a = (QuickChatParameterType) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_5_0 = var3_ref;
          stackIn_5_1 = new StringBuilder().append("ia.E(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    final static void appendBoundedChatHistory(ChatMessage param0, boolean param1) {
        int dupTemp$3 = 0;
        int dupTemp$0 = 0;
        int var3 = 0;
        int incrementValue$2 = 0;
        int fieldTemp$1 = 0;
        RuntimeException stackIn_23_0 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var4 = 0;
        int var5 = 0;
        int var2_intLifetime1;
        int var2_intLifetime2;
        var5 = OrbDefence.field_D ? 1 : 0;
        try {
          for (var2_int = 0; var2_int < 3; var2_int++) {
            MenuOrbAnimation.field_j[var2_int] = 0;
          }
          var2_intLifetime1 = 0;
          if (param1) {
            field_e = (String) null;
          }
          while (BoundedRandomAccessFile.field_b > var2_intLifetime1) {
            if (param0.field_d == ViewportSizingController.field_d[var2_intLifetime1].field_d) {
              dupTemp$3 = ViewportSizingController.field_d[var2_intLifetime1].getChatMessageRetentionPriority((byte) -63);
              MenuOrbAnimation.field_j[dupTemp$3] = MenuOrbAnimation.field_j[dupTemp$3] + 1;
            }
            var2_intLifetime1++;
          }
          dupTemp$0 = param0.getChatMessageRetentionPriority((byte) -12);
          MenuOrbAnimation.field_j[dupTemp$0] = MenuOrbAnimation.field_j[dupTemp$0] + 1;
          var2_intLifetime2 = 0;
          for (var3 = 0; BoundedRandomAccessFile.field_b > var3; var3++) {
            boolean decompiledFrameRemainder0 = true;
            if (param0.field_d == ViewportSizingController.field_d[var3].field_d) {
              var4 = ViewportSizingController.field_d[var3].getChatMessageRetentionPriority((byte) -25);
              if (RememberedLoginMethod.field_b < MenuOrbAnimation.field_j[var4]) {
                MenuOrbAnimation.field_j[var4] = MenuOrbAnimation.field_j[var4] - 1;
                decompiledFrameRemainder0 = false;
              }
            }
            if (decompiledFrameRemainder0) {
              incrementValue$2 = var2_intLifetime2;
              var2_intLifetime2++;
              ViewportSizingController.field_d[incrementValue$2] = ViewportSizingController.field_d[var3];
            }
          }
          BoundedRandomAccessFile.field_b = var2_intLifetime2;
          fieldTemp$1 = BoundedRandomAccessFile.field_b;
          BoundedRandomAccessFile.field_b = BoundedRandomAccessFile.field_b + 1;
          ViewportSizingController.field_d[fieldTemp$1] = param0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_23_0 = var2;
          stackIn_23_1 = new StringBuilder().append("ia.H(");
          if (param0 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(',').append(param1).append(')').toString());
        }
    }

    abstract void drawAlpha(int param0, int param1, int param2);

    abstract void draw(int param0, int param1);

    static {
        field_j = new int[8192];
        field_a = new QuickChatParameterType(2, 4, 4, 0);
        field_e = "<%0> BOSS";
    }
}
