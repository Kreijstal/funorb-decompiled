/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GrowableIntArray {
    static IndexedSprite field_g;
    static LobbyWidget field_f;
    static long field_d;
    private int[] field_c;
    private int field_e;
    private boolean field_b;
    static String field_h;
    private int field_a;

    final static void checkAppletUsernameParameter(java.applet.Applet param0, byte param1) {
        RuntimeException runtimeException = null;
        String var2 = null;
        CharSequence var3 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2 = param0.getParameter("username");
          if (var2 != null) {
            var3 = (CharSequence) ((Object) var2);
            if (0L != AccountReplyFraming.encodeBase37AccountName(var3, false)) {
              if (param1 != -43) {
                field_h = (String) null;
              }
              return;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_9_0 = runtimeException;
          stackIn_9_1 = new StringBuilder().append("ml.P(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(')').toString());
        }
    }

    final static short[] readPackedShortArray(short[] param0, int param1, BitPacketBuffer param2, int param3) {
        int var4_int = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        java.applet.Applet var9 = null;
        Object stackIn_5_0 = null;
        short[] stackIn_18_0 = null;
        RuntimeException stackIn_21_0 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        var8 = Chess.field_G;
        try {
          var4_int = param2.readBits(20, param1);
          if (param3 <= 40) {
            var9 = (java.applet.Applet) null;
            GrowableIntArray.checkAppletUsernameParameter((java.applet.Applet) null, (byte) 24);
          }
          if (var4_int == 0) {
            stackIn_5_0 = null;
            return (short[]) (stackIn_5_0);
          }
          if (param0 == null ||
            param0.length != var4_int) {
            param0 = new short[var4_int];
          }
          var5 = param2.readBits(127, 4);
          var6 = (short)param2.readBits(22, 16);
          if (var5 > 0) {
            for (var7 = 0; var4_int > var7; var7++) {
              param0[var7] = (short)(param2.readBits(29, var5) + var6);
            }
          } else {
            for (var7 = 0; var7 < var4_int; var7++) {
              param0[var7] = (short)var6;
            }
          }
          stackIn_18_0 = (short[]) (param0);
          return stackIn_18_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_21_0 = var4;
          stackIn_21_1 = new StringBuilder().append("ml.B(");
          if (param0 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          stackIn_24_1 = ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',').append(param3).append(')').toString());
        }
    }

    private final int computeCapacity(int param0, int param1) {
        int var3;
        int var4;
        var4 = Chess.field_G;
        var3 = this.field_c.length;
        if (param1 != -1) {
          return 7;
        }
        while (var3 <= param0) {
          if (!this.field_b) {
            var3 = var3 + this.field_a;
            continue;
          }
          if (var3 != 0) {
            var3 = var3 * this.field_a;
            continue;
          }
          var3 = 1;
        }
        return var3;
    }

    final static void appendBoundedChatHistory(byte param0, LobbyChatMessage param1) {
        int dupTemp$3 = 0;
        int dupTemp$0 = 0;
        int var3 = 0;
        int incrementValue$2 = 0;
        int fieldTemp$1 = 0;
        RuntimeException stackIn_24_0 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var4 = 0;
        int var5 = 0;
        int var2_intLifetime1;
        int var2_intLifetime2;
        var5 = Chess.field_G;
        try {
          for (var2_int = 0; var2_int < 3; var2_int++) {
            GzipInflater.field_f[var2_int] = 0;
          }
          for (var2_intLifetime1 = 0; LobbyChatMenuState.field_c > var2_intLifetime1; var2_intLifetime1++) {
            if (param1.field_k == NodeHashTableIterator.field_i[var2_intLifetime1].field_k) {
              dupTemp$3 = NodeHashTableIterator.field_i[var2_intLifetime1].getChatMessageVisibilityLevel(2);
              GzipInflater.field_f[dupTemp$3] = GzipInflater.field_f[dupTemp$3] + 1;
            }
          }
          dupTemp$0 = param1.getChatMessageVisibilityLevel(2);
          GzipInflater.field_f[dupTemp$0] = GzipInflater.field_f[dupTemp$0] + 1;
          var2_intLifetime2 = 0;
          if (param0 <= 3) {
            field_f = (LobbyWidget) null;
          }
          for (var3 = 0; var3 < LobbyChatMenuState.field_c; var3++) {
            boolean decompiledFrameRemainder0 = true;
            if (param1.field_k == NodeHashTableIterator.field_i[var3].field_k) {
              var4 = NodeHashTableIterator.field_i[var3].getChatMessageVisibilityLevel(2);
              if (GzipInflater.field_f[var4] > FaceNormal.field_b) {
                GzipInflater.field_f[var4] = GzipInflater.field_f[var4] - 1;
                decompiledFrameRemainder0 = false;
              }
            }
            if (decompiledFrameRemainder0) {
              incrementValue$2 = var2_intLifetime2;
              var2_intLifetime2++;
              NodeHashTableIterator.field_i[incrementValue$2] = NodeHashTableIterator.field_i[var3];
            }
          }
          LobbyChatMenuState.field_c = var2_intLifetime2;
          fieldTemp$1 = LobbyChatMenuState.field_c;
          LobbyChatMenuState.field_c = LobbyChatMenuState.field_c + 1;
          NodeHashTableIterator.field_i[fieldTemp$1] = param1;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_24_0 = var2;
          stackIn_24_1 = new StringBuilder().append("ml.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_24_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(')').toString());
        }
    }

    final static void drawThreePartHorizontalFrame(int param0, RgbSprite[] param1, int param2, int param3, int param4) {
        int var8 = 0;
        int var9 = 0;
        int var10 = Chess.field_G;
        if (param1 == null ||
          0 >= param4) {
          return;
        }
        int var5_int = param1[0].field_v;
        int var6 = param1[2].field_v;
        int var7 = param1[1].field_v;
        param1[0].draw(param2, param0);
        param1[2].draw(param2 + (param4 - var6), param0);
        SoftwareRasterizer.saveClip(IntrusiveNode.field_d);
        SoftwareRasterizer.intersectClip(var5_int + param2, param0, param4 + (param2 - var6), param1[1].field_u + param0);
        if (param3 > -125) {
          return;
        }
        try {
          var8 = var5_int + param2;
          var9 = -var6 + param2 + param4;
          for (param2 = var8; param2 < var9; param2 = param2 + var7) {
            param1[1].draw(param2, param0);
          }
          SoftwareRasterizer.restoreClip(IntrusiveNode.field_d);
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "ml.I(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    final int get(int param0, int param1) {
        if (param1 != 1) {
          java.applet.Applet var4 = (java.applet.Applet) null;
          GrowableIntArray.checkAppletUsernameParameter((java.applet.Applet) null, (byte) 91);
        }
        if (this.field_e < param0) {
          throw new ArrayIndexOutOfBoundsException(param0);
        }
        return this.field_c[param0];
    }

    private final void grow(int param0, int param1) {
        int[] var4 = new int[this.computeCapacity(param1, -1)];
        int[] var3 = var4;
        ArrayBlockSupport.copyIntRange(this.field_c, 0, var4, 0, this.field_c.length);
        if (param0 != 19840) {
          field_f = (LobbyWidget) null;
        }
        this.field_c = var4;
    }

    final static void openLobbyTableContextMenu(String param0, LobbyTableRow param1, byte param2, boolean param3) {
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        LobbyContextMenuController var9 = null;
        String var10 = null;
        LobbyContextMenuController var11 = null;
        String var12 = null;
        LobbyContextMenuController var13 = null;
        String var14 = null;
        LobbyContextMenuController var15 = null;
        try {
          DirectByteStorage.createPlayerActionContextWithIntGuard(0L, (String) null, -103, LobbyWidget.field_zb, -1, param1, (int[]) null, param1.getLobbyTableId((byte) -82), (String) null);
          if (param1.field_Vb && (param1.field_Mb == 2 ||
            !(2 > TypeZeroEncodedNameCredentials.field_t))) {
            var9 = LobbyMenuAndLeaderboardState.field_d;
            var10 = MatchingFieldValidator.substituteIndexedPlaceholders(LobbyActionAndBoardResources.field_h, new String[]{param0}, (byte) -43);
            var9.field_b.addContextMenuItem((byte) -12, var10, 10);
          }
          LobbyMenuAndLeaderboardState.field_d.addInvitationAndTableActions((byte) -97);
          if (param3) {
            if (SecondaryNodeDeque.field_g == LobbyMenuAndLeaderboardState.field_d.field_d) {
              var13 = LobbyMenuAndLeaderboardState.field_d;
              var14 = MatchingFieldValidator.substituteIndexedPlaceholders(QuickChatPhraseCache.field_c, new String[]{param0}, (byte) -54);
              var13.field_b.addContextMenuItem((byte) -12, var14, 16);
            } else {
              var11 = LobbyMenuAndLeaderboardState.field_d;
              var12 = MatchingFieldValidator.substituteIndexedPlaceholders(DisplayMode.field_b, new String[]{param0}, (byte) -71);
              var11.field_b.addContextMenuItem((byte) -12, var12, 15);
            }
          }
          var5 = -10 / ((34 - param2) / 47);
          var15 = LobbyMenuAndLeaderboardState.field_d;
          var6 = TextHotspotBounds.field_m;
          var7 = StartupProgressSupport.field_f;
          var15.field_b.layoutContextMenu(true, var6, 0, var7, 0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_14_0 = var4;
          stackIn_14_1 = new StringBuilder().append("ml.F(");
          if (param0 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          stackIn_17_1 = ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',');
          if (param1 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    private final void set(boolean param0, int param1, int param2) {
        if (this.field_e < param1) {
          this.field_e = param1;
        }
        if (this.field_c.length <= param1) {
          this.grow(19840, param1);
        }
        this.field_c[param1] = param2;
        if (!param0) {
          this.field_c = (int[]) null;
        }
    }

    final static void resetChatTextInput(int param0) {
        ChatTextAndNavigationSupport.field_c.setLength(param0);
        ChatAndSpriteState.field_g = 0;
    }

    final void append(int param0, byte param1) {
        this.set(true, this.field_e + 1, param0);
        int var3 = 77 / ((param1 - 0) / 42);
    }

    final void removeAt(int param0, int param1) {
        if (param0 < ~param1 ||
          this.field_e < param1) {
          throw new ArrayIndexOutOfBoundsException(param1);
        }
        if (this.field_e != param1) {
          ArrayBlockSupport.copyIntRange(this.field_c, param1 + 1, this.field_c, param1, this.field_e - param1);
        }
        this.field_e = this.field_e - 1;
    }

    final int size(boolean param0) {
        if (!param0) {
          return 127;
        }
        return 1 + this.field_e;
    }

    public static void clearStaticReferences(byte param0) {
        field_g = null;
        if (param0 != -122) {
          field_f = (LobbyWidget) null;
        }
        field_h = null;
        field_f = null;
    }

    final static boolean containsTextOrReverse(String param0, String param1, int param2) {
        String var3 = null;
        boolean stackIn_12_0 = false;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        try {
          var3 = LoginProgressAndTextSupport.reverseString(param2, param0);
          if (param1.indexOf(param0) != -1) {
            return true;
          }
          if (param1.indexOf(var3) != -1) {
            return true;
          }
          stackIn_12_0 = (param1.startsWith(param0)) || (param1.startsWith(var3)) || (param1.endsWith(param0)) || (param1.endsWith(var3));
          return stackIn_12_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_15_0 = var3_ref;
          stackIn_15_1 = new StringBuilder().append("ml.H(");
          if (param0 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          stackIn_18_1 = ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',');
          if (param1 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param2).append(')').toString());
        }
    }

    final static boolean tryLoadAllArchiveGroups(int param0, ResourceArchive param1) {
        RuntimeException var2 = null;
        BitPacketBuffer var3 = null;
        boolean stackIn_3_0 = false;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 0) {
            var3 = (BitPacketBuffer) null;
            GrowableIntArray.readPackedShortArray((short[]) null, 52, (BitPacketBuffer) null, 27);
          }
          stackIn_3_0 = param1.tryLoadAllGroups((byte) -40);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("ml.O(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    private GrowableIntArray() throws Throwable {
        throw new Error();
    }

    static {
    }
}
