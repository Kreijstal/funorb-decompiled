/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ButtonSelectionGroup extends IntrusiveNode {
    static String field_k;
    DungeonImageButton field_l;
    private IntrusiveDeque field_m;
    private boolean field_i;
    static int[] field_j;

    final void clearButtonSelection(byte param0) {
        ButtonGroupLink var2 = null;
        int var3 = DungeonAssault.field_K;
        if (param0 == 80) {
          var2 = (ButtonGroupLink) (this.field_m.beginBackward(param0 ^ -24124));
          while (var2 != null) {
            var2.field_m.field_p = RaidActionResult.field_a;
            var2.field_m.field_m = -256 + RaidActionResult.field_a;
            if (var2.field_m.field_B) {
              var2.field_m.field_L = RaidActionResult.field_a;
            }
            var2.field_m.field_B = false;
            var2 = (ButtonGroupLink) (this.field_m.nextBackward(4));
          }
          this.field_l = null;
          return;
        }
    }

    ButtonSelectionGroup(boolean param0) {
        this.field_m = new IntrusiveDeque();
        this.field_i = param0 ? true : false;
    }

    final void selectButton(DungeonImageButton param0, int param1) {
        ButtonGroupLink var3 = null;
        int var4 = 0;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        var4 = DungeonAssault.field_K;
        try {
          var3 = (ButtonGroupLink) (this.field_m.beginBackward(-24172));
          if (param1 != -256) {
            this.field_l = (DungeonImageButton) null;
          }
          while (var3 != null) {
            var3.field_m.field_m = RaidActionResult.field_a - 256;
            var3.field_m.field_p = RaidActionResult.field_a;
            if (var3.field_m != param0 &&
              var3.field_m.field_B) {
              var3.field_m.field_B = false;
              var3.field_m.field_L = RaidActionResult.field_a;
            }
            var3 = (ButtonGroupLink) (this.field_m.nextBackward(4));
          }
          param0.field_C = RaidActionResult.field_a;
          param0.field_B = true;
          this.field_l = param0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_14_0 = var3_ref;
          stackIn_14_1 = new StringBuilder().append("nn.F(");
          if (param0 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param1).append(')').toString());
        }
    }

    private final void removeButtonFromGroup(DungeonImageButton param0, int param1) {
        ButtonGroupLink var3 = null;
        int var4 = DungeonAssault.field_K;
        try {
          if (this != param0.field_M) {
            throw new RuntimeException();
          }
          if (param1 != 29339) {
            field_k = (String) null;
          }
          var3 = (ButtonGroupLink) (this.field_m.beginBackward(-24172));
          while (var3 != null) {
            if (var3.field_m == param0) {
              var3.unlink(false);
            }
            var3 = (ButtonGroupLink) (this.field_m.nextBackward(4));
          }
          param0.field_M = null;
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "nn.E(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final void addButtonToGroup(DungeonImageButton param0, byte param1) {
        ButtonGroupLink var3 = null;
        RuntimeException var3_ref = null;
        int var4 = 0;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        var4 = DungeonAssault.field_K;
        try {
          if (param0.field_M != null) {
            param0.field_M.removeButtonFromGroup(param0, 29339);
          }
          param0.field_M = this;
          var3 = (ButtonGroupLink) (this.field_m.beginBackward(param1 ^ 24184));
          while (var3 != null) {
            if (param0 == var3.field_m) {
              return;
            }
            var3 = (ButtonGroupLink) (this.field_m.nextBackward(param1 + 24));
          }
          this.field_m.addFirst(new ButtonGroupLink(param0), false);
          if (param1 == -20) {
            return;
          }
          this.field_l = (DungeonImageButton) null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_15_0 = var3_ref;
          stackIn_15_1 = new StringBuilder().append("nn.C(");
          if (param0 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_k = null;
        field_j = null;
        if (param0 == -80) {
          return;
        }
        ButtonSelectionGroup.clearStaticReferences((byte) 94);
    }

    final void deselectButton(byte param0, DungeonImageButton param1) {
        ButtonGroupLink var3 = null;
        int var5 = DungeonAssault.field_K;
        if (!this.field_i) {
          return;
        }
        try {
          var3 = (ButtonGroupLink) (this.field_m.beginBackward(-24172));
          while (var3 != null) {
            var3.field_m.field_m = -256 + RaidActionResult.field_a;
            var3.field_m.field_p = RaidActionResult.field_a;
            var3 = (ButtonGroupLink) (this.field_m.nextBackward(4));
          }
          param1.field_L = RaidActionResult.field_a;
          int var4 = 43 / ((param0 + 7) / 51);
          if (param1 == this.field_l) {
            this.field_l = null;
          }
          param1.field_B = false;
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "nn.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
    }
}
