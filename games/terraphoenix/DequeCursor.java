/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DequeCursor {
    static String[] field_d;
    static String field_a;
    static AccountRequestState field_b;
    static int[] field_e;
    private IntrusiveNode field_g;
    private IntrusiveDeque field_c;
    static RasterBuffer field_f;

    final IntrusiveNode nextBackward(int param0) {
        IntrusiveNode var2 = this.field_g;
        if (param0 < 1) {
          return (IntrusiveNode) null;
        }
        if (var2 == this.field_c.sentinel) {
          this.field_g = null;
          return null;
        }
        this.field_g = var2.previous;
        return var2;
    }

    final static void showLoginResult(int param0, String param1, boolean param2) {
        int var3_int = 0;
        try {
          MeshMaterial.field_d = false;
          DefaultTextWidgetRenderer.field_k = param2 ? true : false;
          if (null != LoginCredentials.field_b) {
            if (!LoginCredentials.field_b.field_J) {
              return;
            }
            if (param0 == 8) {
              if (!ArchiveSourceManager.field_b) {
                param1 = AccountEmailAndRegistration.field_c;
              } else {
                param1 = TextLineMetrics.field_b;
              }
              param0 = 2;
              QuickChatPhrase.field_s.setAccountAndClearPassword(VerticalScrollbar.field_Hb, -1);
            }
            var3_int = 1;
            if (param0 == 10) {
              LoginMethodCode.showAccountCreationForm((byte) 124);
              var3_int = 0;
            }
            if (var3_int != 0) {
              if (MeshMaterial.field_d) {
                param1 = MessageKeys.substituteIndexedPlaceholders(new String[]{param1}, -1, DefaultTextWidgetRenderer.field_q);
              }
              if (AchievementProgressRequest.field_h) {
                param1 = TextLayout.field_g;
              }
              LoginCredentials.field_b.showResult(true, param1, param0);
            }
            if (param0 != 256) {
              if (param0 == 10) {
                return;
              }
              if (!ArchiveSourceManager.field_b) {
                QuickChatPhrase.field_s.clearCredentials((byte) -107);
                return;
              }
            }
          }
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "k.D(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    public static void clearStaticReferences(boolean param0) {
        if (!param0) {
          field_a = null;
          field_d = null;
          field_b = null;
          field_e = null;
          field_f = null;
          return;
        }
        field_a = (String) null;
        field_a = null;
        field_d = null;
        field_b = null;
        field_e = null;
        field_f = null;
    }

    final IntrusiveNode beginBackwardAt(byte param0, IntrusiveNode param1) {
        int var3_int = 0;
        RuntimeException var3 = null;
        IntrusiveNode var4 = null;
        Object stackIn_6_0 = null;
        IntrusiveNode stackIn_8_0 = null;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3_int = 88 / ((-52 - param0) / 61);
          if (param1 != null) {
            var4 = param1;
          } else {
            var4 = this.field_c.sentinel.previous;
          }
          if (var4 == this.field_c.sentinel) {
            this.field_g = null;
            stackIn_6_0 = null;
            return (IntrusiveNode) (stackIn_6_0);
          }
          this.field_g = var4.previous;
          stackIn_8_0 = var4;
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_11_0 = var3;
          stackIn_11_1 = new StringBuilder().append("k.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(')').toString());
        }
    }

    final static DefaultTextWidgetRenderer getDefaultLabelPainter(int param0) {
        if (CampaignSaveQueue.field_b == null) {
          CampaignSaveQueue.field_b = new DefaultTextWidgetRenderer(DelayedGamePacket.field_l, 20, 0, 0, 0, 11579568, -1, 0, 0, DelayedGamePacket.field_l.field_s, -1, 2147483647, true);
          if (param0 < 26) {
            field_a = (String) null;
            return CampaignSaveQueue.field_b;
          }
          return CampaignSaveQueue.field_b;
        }
        if (param0 >= 26) {
          return CampaignSaveQueue.field_b;
        }
        field_a = (String) null;
        return CampaignSaveQueue.field_b;
    }

    final IntrusiveNode beginForward(int param0) {
        IntrusiveNode var2 = this.field_c.sentinel.next;
        if (var2 == this.field_c.sentinel) {
          this.field_g = null;
          return null;
        }
        if (param0 > 45) {
          this.field_g = var2.next;
          return var2;
        }
        field_b = (AccountRequestState) null;
        this.field_g = var2.next;
        return var2;
    }

    final IntrusiveNode beginForwardAt(int param0, IntrusiveNode param1) {
        IntrusiveNode var3 = null;
        RuntimeException var3_ref = null;
        IntrusiveNode stackIn_2_0 = null;
        Object stackIn_8_0 = null;
        IntrusiveNode stackIn_10_0 = null;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 < 22) {
            stackIn_2_0 = (IntrusiveNode) null;
            return stackIn_2_0;
          }
          if (param1 == null) {
            var3 = this.field_c.sentinel.next;
          } else {
            var3 = param1;
          }
          if (this.field_c.sentinel != var3) {
            this.field_g = var3.next;
            stackIn_10_0 = var3;
            return stackIn_10_0;
          }
          this.field_g = null;
          stackIn_8_0 = null;
          return (IntrusiveNode) (stackIn_8_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_13_0 = var3_ref;
          stackIn_13_1 = new StringBuilder().append("k.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    final IntrusiveNode beginBackward(byte param0) {
        IntrusiveNode var2 = this.field_c.sentinel.previous;
        if (param0 != -13) {
          field_b = (AccountRequestState) null;
          if (this.field_c.sentinel != var2) {
            this.field_g = var2.previous;
            return var2;
          }
          this.field_g = null;
          return null;
        }
        if (this.field_c.sentinel != var2) {
          this.field_g = var2.previous;
          return var2;
        }
        this.field_g = null;
        return null;
    }

    DequeCursor(IntrusiveDeque param0) {
        try {
          this.field_c = param0;
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "k.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final IntrusiveNode nextForward(int param0) {
        IntrusiveNode var2 = null;
        IntrusiveNode var2Lifetime1;
        if (param0 > -78) {
          field_a = (String) null;
          var2 = this.field_g;
          if (var2 == this.field_c.sentinel) {
            this.field_g = null;
            return null;
          }
          this.field_g = var2.next;
          return var2;
        }
        var2Lifetime1 = this.field_g;
        if (var2Lifetime1 == this.field_c.sentinel) {
          this.field_g = null;
          return null;
        }
        this.field_g = var2Lifetime1.next;
        return var2Lifetime1;
    }

    static {
        field_d = new String[]{"Moving and shooting", "Your normal cursor is shown by this green box. If the box is over a staircase, an arrow will appear to denote which direction the stairs travel.", "By left clicking on the terrain, the movement cursor will appear with a number saying how much time it will take to move to this position. Click once more to confirm and your soldier will move.", "If the cursor is positioned over a controllable soldier, it will turn blue. Click to select the soldier.", "Moving the cursor over an enemy will change the cursor to a red targeting icon. Left clicking will make your soldier fire a shot at the target. If you select your gun from the console you will enter auto-fire mode allowing you to fire at any position on the landscape. This is useful for explosive weapons or if you cannot see your target.", "If a soldier is in ready mode, they will automatically crouch when next to cover such as a low wall or hedge. Enemy fire is likely to hit the cover and thus not injure your soldier. Remember that cover can be destroyed by explosives or powerful guns."};
        field_e = new int[8192];
        field_a = "MML-4";
        field_b = new AccountRequestState();
    }
}
