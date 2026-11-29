/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class IntrusiveDequeCursor {
    static boolean[] field_c;
    static Sprite[][] field_e;
    private IntrusiveDeque field_d;
    static int field_g;
    private static QuickChatFieldType field_h;
    private IntrusiveNode field_f;
    static int[][] field_b;
    static boolean field_a;

    final static void setMembershipLogoSprite(Sprite param0, int param1) {
        try {
          if (param1 != 2) {
            field_e = (Sprite[][]) null;
          }
          ProxySocketConnector.field_m = param0;
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "nj.L(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final IntrusiveNode beginBackward(int param0) {
        IntrusiveNode var2 = null;
        IntrusiveNode var2Lifetime1;
        if (param0 > -31) {
          this.beginBackward(-93);
          var2 = this.field_d.sentinel.previous;
          if (this.field_d.sentinel == var2) {
            this.field_f = null;
            return null;
          }
          this.field_f = var2.previous;
          return var2;
        }
        var2Lifetime1 = this.field_d.sentinel.previous;
        if (this.field_d.sentinel == var2Lifetime1) {
          this.field_f = null;
          return null;
        }
        this.field_f = var2Lifetime1.previous;
        return var2Lifetime1;
    }

    final static void settleCurrentDialogs(int param0) {
        int var1 = -127 % ((42 - param0) / 60);
        if (null != LoginCredentials.field_b) {
          LoginCredentials.field_b.snapAndPruneDialogs((byte) -37);
        }
        if (ArchiveSourceManager.field_k == null) {
          ValidatedTextField.resetNoticeDisplayState(19630);
          return;
        }
        ArchiveSourceManager.field_k.freezeNormalProgressAnimation(100);
        ValidatedTextField.resetNoticeDisplayState(19630);
    }

    final IntrusiveNode beginBackwardAt(IntrusiveNode param0, int param1) {
        IntrusiveNode var3 = null;
        RuntimeException var3_ref = null;
        int var4 = 0;
        Object stackIn_5_0 = null;
        IntrusiveNode stackIn_7_0 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 == null) {
            var3 = this.field_d.sentinel.previous;
          } else {
            var3 = param0;
          }
          if (this.field_d.sentinel == var3) {
            this.field_f = null;
            stackIn_5_0 = null;
            return (IntrusiveNode) (stackIn_5_0);
          }
          var4 = 28 / ((49 - param1) / 58);
          this.field_f = var3.previous;
          stackIn_7_0 = var3;
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_10_0 = var3_ref;
          stackIn_10_1 = new StringBuilder().append("nj.F(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(')').toString());
        }
    }

    final IntrusiveNode beginForwardAt(IntrusiveNode param0, int param1) {
        IntrusiveNode var3 = null;
        RuntimeException var3_ref = null;
        int var4 = 0;
        Object stackIn_6_0 = null;
        IntrusiveNode stackIn_8_0 = null;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != null) {
            var3 = param0;
          } else {
            var3 = this.field_d.sentinel.next;
          }
          var4 = -98 % ((-42 - param1) / 45);
          if (this.field_d.sentinel == var3) {
            this.field_f = null;
            stackIn_6_0 = null;
            return (IntrusiveNode) (stackIn_6_0);
          }
          this.field_f = var3.next;
          stackIn_8_0 = var3;
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_11_0 = var3_ref;
          stackIn_11_1 = new StringBuilder().append("nj.D(");
          if (param0 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param1).append(')').toString());
        }
    }

    final IntrusiveNode nextForward(boolean param0) {
        if (param0) {
          return (IntrusiveNode) null;
        }
        IntrusiveNode var2 = this.field_f;
        if (var2 == this.field_d.sentinel) {
          this.field_f = null;
          return null;
        }
        this.field_f = var2.next;
        return var2;
    }

    public static void clearDequeCursorStatics(byte param0) {
        field_e = (Sprite[][]) null;
        field_b = (int[][]) null;
        field_h = null;
        if (param0 == -40) {
          field_c = null;
          return;
        }
        Sprite var2 = (Sprite) null;
        IntrusiveDequeCursor.setMembershipLogoSprite((Sprite) null, 74);
        field_c = null;
    }

    final IntrusiveNode nextBackward(byte param0) {
        IntrusiveNode var2 = null;
        IntrusiveNode var2Lifetime1;
        if (param0 != -13) {
          field_e = (Sprite[][]) null;
          var2 = this.field_f;
          if (this.field_d.sentinel == var2) {
            this.field_f = null;
            return null;
          }
          this.field_f = var2.previous;
          return var2;
        }
        var2Lifetime1 = this.field_f;
        if (this.field_d.sentinel == var2Lifetime1) {
          this.field_f = null;
          return null;
        }
        this.field_f = var2Lifetime1.previous;
        return var2Lifetime1;
    }

    final static QuickChatFieldType[] getShortValueTypes(byte param0) {
        if (param0 >= 86) {
          return new QuickChatFieldType[]{PasswordFieldRenderer.field_w, AccountRegistrationPanel.field_O, EmailFormatValidator.field_n, QuickChatPhrase.field_w, WhirlpoolAndBrowserSupport.field_d, CheckboxWidget.field_P, StripedProgressWidget.field_C, ReceivedChatMessage.field_g, BenefitsAndLoginState.field_f, SpriteLoader.field_d, SpriteLoader.field_a, EnemyIndexAndChatSupport.field_e, CachedArchiveSource.field_F, field_h};
        }
        IntrusiveDequeCursor.getShortValueTypes((byte) 105);
        return new QuickChatFieldType[]{PasswordFieldRenderer.field_w, AccountRegistrationPanel.field_O, EmailFormatValidator.field_n, QuickChatPhrase.field_w, WhirlpoolAndBrowserSupport.field_d, CheckboxWidget.field_P, StripedProgressWidget.field_C, ReceivedChatMessage.field_g, BenefitsAndLoginState.field_f, SpriteLoader.field_d, SpriteLoader.field_a, EnemyIndexAndChatSupport.field_e, CachedArchiveSource.field_F, field_h};
    }

    IntrusiveDequeCursor(IntrusiveDeque param0) {
        try {
          this.field_d = param0;
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "nj.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final static void drawRasterToCanvas(int param0, int param1, java.awt.Canvas param2, int param3) {
        java.awt.Graphics var4 = null;
        Exception var4_ref = null;
        RuntimeException var4_ref2 = null;
        Sprite var5 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        Throwable decompiledCaughtException = null;
        try {
          if (param3 != 0) {
            var5 = (Sprite) null;
            IntrusiveDequeCursor.setMembershipLogoSprite((Sprite) null, 63);
          }
          try {
            var4 = param2.getGraphics();
            SectorCacheStore.field_f.drawImage(-19275, param1, param0, var4);
            var4.dispose();
            return;
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var4_ref = (Exception) (Object) decompiledCaughtException;
            param2.repaint();
            return;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var4_ref2 = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_8_0 = var4_ref2;
          stackIn_8_1 = new StringBuilder().append("nj.J(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param3).append(')').toString());
        }
    }

    final IntrusiveNode beginForward(int param0) {
        IntrusiveNode var2 = null;
        IntrusiveNode var2Lifetime1;
        if (param0 != 0) {
          IntrusiveNode var3 = (IntrusiveNode) null;
          this.beginBackwardAt((IntrusiveNode) null, 103);
          var2 = this.field_d.sentinel.next;
          if (this.field_d.sentinel == var2) {
            this.field_f = null;
            return null;
          }
          this.field_f = var2.next;
          return var2;
        }
        var2Lifetime1 = this.field_d.sentinel.next;
        if (this.field_d.sentinel == var2Lifetime1) {
          this.field_f = null;
          return null;
        }
        this.field_f = var2Lifetime1.next;
        return var2Lifetime1;
    }

    final static LoginCredentials createLoginCredentialsFromText(String param0, boolean param1, String param2, boolean param3) {
        long var4_long = 0L;
        RuntimeException var4 = null;
        Object var6 = null;
        CharSequence var7 = null;
        LoginCredentials stackIn_2_0 = null;
        LoginCredentials stackIn_7_0 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!param1) {
            stackIn_2_0 = (LoginCredentials) null;
            return stackIn_2_0;
          }
          var4_long = 0L;
          var6 = null;
          if (param2.indexOf('@') != -1) {
            var6 = param2;
          } else {
            var7 = (CharSequence) ((Object) param2);
            var4_long = TextLayout.encodeBase37AccountName(var7, -1);
          }
          stackIn_7_0 = LoginAndClientSupport.createLoginCredentials(var4_long, (String) (var6), -12, param0, param3);
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_10_0 = var4;
          stackIn_10_1 = new StringBuilder().append("nj.G(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param3).append(')').toString());
        }
    }

    static {
        field_e = new Sprite[2][64];
        field_c = new boolean[112];
        field_b = new int[64][2];
        field_h = new QuickChatFieldType(15, 0, 1, 0);
        field_a = false;
    }
}
