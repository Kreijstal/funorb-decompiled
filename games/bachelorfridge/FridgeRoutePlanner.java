/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FridgeRoutePlanner {
    private boolean[][] field_p;
    private int field_h;
    private int field_j;
    private FridgeCreature field_o;
    private FridgeGridCell[][] field_f;
    private int field_c;
    static String[] field_n;
    private FridgeRouteNode[][] field_m;
    private int field_q;
    private int field_b;
    static int field_r;
    static Sprite field_k;
    static String field_i;
    IntrusiveDeque field_e;
    private int field_a;
    private int[][] field_d;
    private int field_l;
    private int field_g;

    final static String substituteIndexedPlaceholders(boolean param0, String[] param1, String param2) {
        StringBuilder discarded$0 = null;
        StringBuilder discarded$1 = null;
        StringBuilder discarded$2 = null;
        int stackIn_8_0 = 0;
        String stackIn_28_0 = null;
        RuntimeException stackIn_31_0 = null;
        StringBuilder stackIn_31_1 = null;
        String stackIn_32_2 = null;
        StringBuilder stackIn_34_1 = null;
        String stackIn_35_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6_int = 0;
        StringBuilder var6 = null;
        String var7_ref_String = null;
        int var7 = 0;
        int var8 = 0;
        String var9 = null;
        int var10 = 0;
        int var11 = 0;
        int var5Lifetime1;
        int var8Lifetime1;
        var11 = BachelorFridge.field_y;
        try {
          var3_int = param2.length();
          if (!param0) {
            field_n = (String[]) null;
          }
          var4 = var3_int;
          var5 = 0;
          while (true) {
            var6_int = param2.indexOf("<%", var5);
            if (0 <= var6_int) {
              stackIn_8_0 = 2 + var6_int;
              for (var5 = stackIn_8_0; var3_int > var5; var5++) {
                if (MiniCreatureStatsPanel.isAsciiDigit(param2.charAt(var5), 48)) {
                  continue;
                }
                break;
              }
              var7_ref_String = param2.substring(2 + var6_int, var5);
              if (!ValidatedTextField.canParseDecimalInt((byte) 107, (CharSequence) ((Object) var7_ref_String))) {
                continue;
              }
              if (var3_int <= var5) {
                continue;
              }
              if (62 != param2.charAt(var5)) {
                continue;
              }
              var5++;
              var8 = CreatureTableEntry.parseDecimalInt((byte) 47, (CharSequence) ((Object) var7_ref_String));
              var4 = var4 + (param1[var8].length() + var6_int - var5);
              continue;
            }
            break;
          }
          var6 = new StringBuilder(var4);
          var7 = 0;
          var5Lifetime1 = 0;
          while (true) {
            var8Lifetime1 = param2.indexOf("<%", var5Lifetime1);
            if (var8Lifetime1 < 0) {
              discarded$0 = var6.append(param2.substring(var7));
              stackIn_28_0 = var6.toString();
              return stackIn_28_0;
            }
            for (var5Lifetime1 = var8Lifetime1 + 2; var3_int > var5Lifetime1; var5Lifetime1++) {
              if (MiniCreatureStatsPanel.isAsciiDigit(param2.charAt(var5Lifetime1), 48)) {
                continue;
              }
              break;
            }
            var9 = param2.substring(2 + var8Lifetime1, var5Lifetime1);
            if (!ValidatedTextField.canParseDecimalInt((byte) 113, (CharSequence) ((Object) var9))) {
              continue;
            }
            if (var3_int <= var5Lifetime1) {
              continue;
            }
            if (param2.charAt(var5Lifetime1) != 62) {
              continue;
            }
            var5Lifetime1++;
            var10 = CreatureTableEntry.parseDecimalInt((byte) 47, (CharSequence) ((Object) var9));
            discarded$1 = var6.append(param2.substring(var7, var8Lifetime1));
            discarded$2 = var6.append(param1[var10]);
            var7 = var5Lifetime1;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_31_0 = var3;
          stackIn_31_1 = new StringBuilder().append("lga.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_32_2 = "null";
          } else {
            stackIn_32_2 = "{...}";
          }
          stackIn_34_1 = ((StringBuilder) (Object) stackIn_31_1).append(stackIn_32_2).append(',');
          if (param2 == null) {
            stackIn_35_2 = "null";
          } else {
            stackIn_35_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_31_0), ((StringBuilder) (Object) stackIn_34_1).append(stackIn_35_2).append(')').toString());
        }
    }

    public static void clearRoutePlannerSharedAssets(int param0) {
        if (param0 == -4) {
          field_i = null;
          field_n = null;
          field_k = null;
          return;
        }
        String var2 = (String) null;
        FridgeRoutePlanner.substituteIndexedPlaceholders(true, (String[]) null, (String) null);
        field_i = null;
        field_n = null;
        field_k = null;
    }

    final static void setFocusedChatInput(QuickChatMenu param0, boolean param1) {
        if (param0 == null) {
          return;
        }
        try {
          UpdateConnectionMessages.field_d = param0;
          QuickChatMenuRoot.field_a.children.clear(82);
          QuickChatMenuRoot.field_a.addChildComponent(-1, UpdateConnectionMessages.field_d);
          MoveOrder.field_k = param1 ? true : false;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "lga.H(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    private final void visitFridgeRouteNeighbor(FridgeRouteNode param0, int param1, int param2, int param3) {
        RuntimeException stackIn_21_0 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        RuntimeException decompiledCaughtException = null;
        FridgeRouteNode var5 = null;
        RuntimeException var5_ref = null;
        FridgeRouteNode var6 = null;
        try {
          if (param3 >= ~param1 &&
            param2 >= 0 &&
            param1 <= this.field_l - 1 &&
            param2 <= -1 + this.field_b) {
            if (this.field_p[param1][param2]) {
              return;
            }
            if (0 == this.field_f[param1][param2].field_e &&
              -1 + this.field_b > param2) {
              return;
            }
            if (this.field_f[param0.field_k][param0.field_g].field_e == 3 &&
              this.field_f[param1][param2].field_e == 0) {
              return;
            }
            if (param0.field_g == param2 &&
              0 == this.field_f[param1][param2].field_e) {
              return;
            }
            this.field_p[param1][param2] = true;
            this.field_d[param1][param2] = param0.field_l + 1;
            var6 = new FridgeRouteNode(param0, param1, param2, this.field_d[param1][param2]);
            var5 = var6;
            this.field_m[param1][param2] = var6;
            this.field_e.addFirst(-16, var5);
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5_ref = decompiledCaughtException;
          stackIn_21_0 = var5_ref;
          stackIn_21_1 = new StringBuilder().append("lga.A(");
          if (param0 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final void queueNextRouteMovement(byte param0) {
        int var3;
        LobbyAcceptActionState var4;
        var3 = BachelorFridge.field_y;
        var4 = (LobbyAcceptActionState) (this.field_e.beginForward((byte) 90));
        var4.unlink(false);
        if (var4.field_f == 8) {
          this.field_o.field_i.addLast(new BacteriumHorizontalSlideAnimation(this.field_o, var4.field_j * -56), true);
        } else {
          if (1 == var4.field_f) {
            this.field_o.field_i.addLast(new BacteriumVerticalSlideAnimation(this.field_o, -39 * var4.field_j), true);
          } else {
            if (var4.field_f != 4) {
              if (var4.field_f == 2) {
                this.field_o.field_i.addLast(new BacteriumHorizontalSlideAnimation(this.field_o, var4.field_j * 56), true);
              }
            } else {
              if (this.field_o.field_m[this.field_o.field_u][this.field_o.field_l].field_e != 3) {
              }
              this.field_o.field_i.addLast(new BacteriumVerticalSlideAnimation(this.field_o, var4.field_j * 39), true);
            }
          }
        }
        if (param0 == 82) {
          return;
        }
        field_k = (Sprite) null;
    }

    final void buildRouteMovementSteps(int param0) {
        FridgeRouteNode var2;
        int var3;
        int var4;
        LobbyAcceptActionState var5;
        int var6;
        FridgeRouteNode var8;
        FridgeRouteNode var9;
        FridgeRouteNode var12;
        var6 = BachelorFridge.field_y;
        if (param0 == 8) {
          var8 = this.field_m[this.field_h][this.field_c];
          var2 = var8;
          this.field_e = new IntrusiveDeque();
          var3 = this.field_h;
          var4 = this.field_c;
          var5 = new LobbyAcceptActionState(-1, 0);
          while (var2 != null) {
            var4 = var8.field_g;
            var3 = var8.field_k;
            var9 = var8.field_h;
            if (var9 == null) {
              continue;
            }
            if (var9.field_k > var3 &&
              var5.field_f != 8) {
              this.field_e.addFirst(-21, var5);
              var5 = new LobbyAcceptActionState(8, 1);
              continue;
            }
            if (var9.field_k < var3 &&
              2 != var5.field_f) {
              this.field_e.addFirst(-116, var5);
              var5 = new LobbyAcceptActionState(2, 1);
              continue;
            }
            if (var9.field_g > var4) {
              this.field_e.addFirst(-57, var5);
              var5 = new LobbyAcceptActionState(1, 2);
              continue;
            }
            if (var9.field_g < var4) {
              this.field_e.addFirst(param0 - 41, var5);
              var5 = new LobbyAcceptActionState(4, 2);
              continue;
            }
            var5.field_j = var5.field_j + 1;
            if (var5.field_f != 1 &&
              var5.field_f != 4) {
              continue;
            }
            var5.field_j = var5.field_j + 1;
          }
        } else {
          this.buildRouteMovementSteps(-28);
          var8 = this.field_m[this.field_h][this.field_c];
          var2 = var8;
          this.field_e = new IntrusiveDeque();
          var3 = this.field_h;
          var4 = this.field_c;
          var5 = new LobbyAcceptActionState(-1, 0);
          while (var2 != null) {
            var4 = var8.field_g;
            var3 = var8.field_k;
            var12 = var8.field_h;
            if (var12 == null) {
              continue;
            }
            if (var12.field_k > var3 &&
              var5.field_f != 8) {
              this.field_e.addFirst(-21, var5);
              var5 = new LobbyAcceptActionState(8, 1);
              continue;
            }
            if (var12.field_k < var3 &&
              2 != var5.field_f) {
              this.field_e.addFirst(-116, var5);
              var5 = new LobbyAcceptActionState(2, 1);
              continue;
            }
            if (var12.field_g > var4) {
              this.field_e.addFirst(-57, var5);
              var5 = new LobbyAcceptActionState(1, 2);
              continue;
            }
            if (var12.field_g < var4) {
              this.field_e.addFirst(param0 - 41, var5);
              var5 = new LobbyAcceptActionState(4, 2);
              continue;
            }
            var5.field_j = var5.field_j + 1;
            if (var5.field_f != 1 &&
              var5.field_f != 4) {
              continue;
            }
            var5.field_j = var5.field_j + 1;
          }
        }
        if (var5 == null) {
          return;
        }
        this.field_e.addFirst(-57, var5);
    }

    final void searchFridgeRoutes(byte param0) {
        int var3;
        FridgeRouteNode var4;
        FridgeRouteNode var5;
        var3 = BachelorFridge.field_y;
        this.field_q = this.field_g;
        this.field_a = this.field_j;
        if (param0 <= 48) {
          return;
        }
        this.field_e.addFirst(-79, new FridgeRouteNode((FridgeRouteNode) null, this.field_a, this.field_q, 0));
        while (!this.field_e.isEmpty(12917)) {
          var4 = (FridgeRouteNode) (this.field_e.removeFirst(false));
          var5 = var4;
          if ((this.field_f[var4.field_k][var4.field_g].field_d & 2) == 2) {
            this.visitFridgeRouteNeighbor(var5, 1 + var5.field_k, var5.field_g, -1);
          }
          if ((this.field_f[var4.field_k][var4.field_g].field_d & 8) == 8) {
            this.visitFridgeRouteNeighbor(var5, var5.field_k - 1, var5.field_g, -1);
          }
          if ((4 & this.field_f[var4.field_k][var4.field_g].field_d) == 4) {
            this.visitFridgeRouteNeighbor(var5, var5.field_k, 2 + var5.field_g, -1);
          }
          if ((this.field_f[var4.field_k][var4.field_g].field_d & 1) != 1) {
            continue;
          }
          this.visitFridgeRouteNeighbor(var5, var5.field_k, -2 + var5.field_g, -1);
        }
    }

    final static void leaveFullscreen(byte param0) {
        if (null == GameOptionValueList.field_c) {
          return;
        }
        WidgetStyle.detachCanvasInputListeners((byte) 70, GameOptionValueList.field_c);
        GameOptionValueList.field_c.exitFullscreenAndDisposeWindow(-6, DiveBomberEvent.field_r);
        GameOptionValueList.field_c = null;
        if (null != CloseButtonSpriteState.field_l) {
          CloseButtonSpriteState.field_l.restoreWindowedSize(true);
        }
        if (param0 > 107) {
          TBomberAnimation.field_y.requestFocus();
          return;
        }
        field_i = (String) null;
        TBomberAnimation.field_y.requestFocus();
    }

    FridgeRoutePlanner(FridgeCreature param0) {
        try {
          this.field_o = param0;
          this.field_f = this.field_o.field_m;
          this.field_l = this.field_f.length;
          this.field_b = this.field_f[0].length;
          this.field_h = this.field_o.field_x;
          this.field_d = new int[this.field_l][this.field_b];
          this.field_j = this.field_o.field_u;
          this.field_c = this.field_o.field_z;
          this.field_p = new boolean[this.field_l][this.field_b];
          this.field_m = new FridgeRouteNode[this.field_l][this.field_b];
          this.field_g = this.field_o.field_l;
          this.field_e = new IntrusiveDeque();
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "lga.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_n = new String[]{"Grosser, with more added slime...", "... more creatures to choose from ...", "... more vomit, more poo and more mayhem!"};
        field_i = "Send private Quick Chat to <%0>";
        field_r = 3;
    }
}
