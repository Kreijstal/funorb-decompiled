/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FixedCapacityNodeCache {
    static AccountRegistrationPanel field_e;
    static RenderSprite woodenTileSprite;
    static String field_f;
    static int field_g;
    private DualLinkNode field_b;
    static SpriteData[] brassSliderSpriteData;
    private SecondaryNodeDeque field_d;
    private int field_c;
    private IntrusiveNodeHashTable field_h;

    final static void queuePolicyPageNavigation(String param0, boolean param1) {
        try {
          RegistrationAgreementPane.field_x = param0;
          CommonUiArchiveAndFontState.setAccountActionCode(12, 20665);
          if (param1) {
            field_g = 25;
          }
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "qk.E(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static Sprite[] buildBeveledNineSliceFrame(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8) {
        int stackIn_11_0 = 0;
        int stackIn_22_0 = 0;
        int stackIn_35_0 = 0;
        int stackIn_46_0 = 0;
        boolean var15 = (AceOfSkies.obfuscationControl);
        int var9 = param4 + (param1 + param5);
        Sprite[] var10 = new Sprite[]{new Sprite(var9, var9), new Sprite(param0, var9), new Sprite(var9, var9), new Sprite(var9, param0), new Sprite(64, 64), new Sprite(var9, param0), new Sprite(var9, var9), new Sprite(param0, var9), new Sprite(var9, var9)};
        Sprite[] var11_ref_ll__ = var10;
        int var12 = 0;
        scanLoop1: while (true) {
          if (var12 < var11_ref_ll__.length) {
            Sprite var13 = var11_ref_ll__[var12];
            stackIn_11_0 = 0;
            if (var15) {
              break scanLoop1;
            }
            int var14 = stackIn_11_0;
            while (var14 < var13.pixels.length) {
              var13.pixels[var14] = param8;
              var14++;
            }
            var12++;
            continue scanLoop1;
          }
          stackIn_11_0 = 0;
          break;
        }
        int var11 = stackIn_11_0;
        scanLoop2: while (true) {
          if (var11 < param4) {
            stackIn_22_0 = 0;
            if (var15) {
              break scanLoop2;
            }
            int var12Lifetime1 = stackIn_22_0;
            while (var12Lifetime1 < var9) {
              var10[6].pixels[var9 * (-var11 + (var9 - 1)) + var12Lifetime1] = param2;
              var10[8].pixels[(-var11 + (var9 - 1)) * var9 + var12Lifetime1] = param2;
              var10[2].pixels[-var11 + var9 + (-1 + var12Lifetime1 * var9)] = param2;
              var10[8].pixels[-var11 - (-var9 + 1) + var12Lifetime1 * var9] = param2;
              var12Lifetime1++;
            }
            var11++;
            continue scanLoop2;
          }
          stackIn_22_0 = 0;
          break;
        }
        int var11Lifetime1 = stackIn_22_0;
        while (true) {
          int stackIn_24_0 = var11Lifetime1;
          int stackIn_24_1 = param4;
          if (stackIn_24_0 < stackIn_24_1) {
            stackIn_35_0 = 0;
            if (!var15) {
              int var12Lifetime2 = stackIn_35_0;
              while (var9 > var12Lifetime2) {
                var10[0].pixels[var11Lifetime1 * var9 + var12Lifetime2] = param3;
                var10[0].pixels[var11Lifetime1 + var12Lifetime2 * var9] = param3;
                stackIn_24_0 = ~(var9 - var11Lifetime1);
                stackIn_24_1 = ~var12Lifetime2;
                if (stackIn_24_0 < stackIn_24_1) {
                  var10[2].pixels[var11Lifetime1 * var9 + var12Lifetime2] = param3;
                  var10[6].pixels[var11Lifetime1 + var9 * var12Lifetime2] = param3;
                }
                var12Lifetime2++;
              }
              var11Lifetime1++;
              continue;
            }
          } else {
            stackIn_35_0 = 0;
          }
          var11Lifetime1 = stackIn_35_0;
          scanLoop3: while (true) {
            if (param0 > var11Lifetime1) {
              stackIn_46_0 = 0;
              if (var15) {
                break scanLoop3;
              }
              int var12Lifetime2Lifetime1 = stackIn_46_0;
              while (param4 > var12Lifetime2Lifetime1) {
                var10[7].pixels[(-1 - var12Lifetime2Lifetime1 + var9) * param0 + var11Lifetime1] = param2;
                var10[5].pixels[-var12Lifetime2Lifetime1 - (-var9 + 1 - var11Lifetime1 * var9)] = param2;
                var10[1].pixels[var12Lifetime2Lifetime1 * param0 + var11Lifetime1] = param3;
                var10[3].pixels[var9 * var11Lifetime1 + var12Lifetime2Lifetime1] = param3;
                var12Lifetime2Lifetime1++;
              }
              var11Lifetime1++;
              continue scanLoop3;
            }
            var11Lifetime1 = 0;
            stackIn_46_0 = param7;
            break;
          }
          if (stackIn_46_0 > -89) {
            FixedCapacityNodeCache.buildBeveledNineSliceFrame(-50, 101, 116, 1, 33, 12, 71, 24, -27);
          }
          scanLoop4: while (param0 >> 1 > var11Lifetime1) {
            int var12Lifetime2Lifetime2 = 0;
            while (true) {
              if (param5 > var12Lifetime2Lifetime2) {
                var10[1].pixels[var11Lifetime1 + (-1 + (-var12Lifetime2Lifetime2 + var9)) * param0] = param6;
                var10[3].pixels[var9 * var11Lifetime1 - 1 + (var9 - var12Lifetime2Lifetime2)] = param6;
                var10[7].pixels[var12Lifetime2Lifetime2 * param0 + var11Lifetime1] = param6;
                var10[5].pixels[var9 * var11Lifetime1 + var12Lifetime2Lifetime2] = param6;
                var12Lifetime2Lifetime2++;
                if (!var15) {
                  continue;
                }
              } else {
                var11Lifetime1++;
              }
              break;
            }
            if (!var15) {
              continue scanLoop4;
            }
            break;
          }
          return var10;
        }
    }

    public static void clearStaticReferences(int param0) {
        brassSliderSpriteData = null;
        if (param0 != 0) {
          return;
        }
        field_e = null;
        field_f = null;
        woodenTileSprite = null;
    }

    final void putCachedNode(DualLinkNode param0, int param1, long param2) {
        String stackIn_10_2 = null;
        try {
          boolean decompiledSharedTail0 = (this.field_c == 0);
          if (!decompiledSharedTail0) {
            this.field_c = this.field_c - 1;
            decompiledSharedTail0 = (AceOfSkies.obfuscationControl);
          }
          if (decompiledSharedTail0) {
            DualLinkNode var5 = this.field_d.removeFirst(param1 - 18522);
            var5.unlink(-126);
            var5.unlinkSecondaryNode(-119);
            if (this.field_b == var5) {
              var5 = this.field_d.removeFirst(param1 - 18522);
              var5.unlink(-128);
              var5.unlinkSecondaryNode(param1 - 125);
            }
          }
          this.field_h.put(125, param2, param0);
          this.field_d.addLast(param1, param0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException runtimeException = decompiledCaughtException;
          RuntimeException stackIn_9_0 = runtimeException;
          StringBuilder stackIn_9_1 = new StringBuilder().append("qk.A(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    final static void pushSoftwareRasterState(byte param0) {
        RasterStateSnapshot var1 = (RasterStateSnapshot) (SpriteDecodeWidthAndCanvasPaintState.field_b.removeLast(param0 + 4187));
        if (var1 == null) {
          var1 = new RasterStateSnapshot();
        }
        var1.captureRasterState(SoftwareRasterizer.stride, 251, SoftwareRasterizer.framebufferHeight, SoftwareRasterizer.clipTop, SoftwareRasterizer.clipLeft, SoftwareRasterizer.clipBottom, SoftwareRasterizer.framebuffer, SoftwareRasterizer.clipRight);
        RenderStateStack.field_i.addLast(104, var1);
        if (param0 != -92) {
          field_e = (AccountRegistrationPanel) null;
        }
    }

    final DualLinkNode getCachedNode(byte param0, long param1) {
        if (param0 != -27) {
          field_g = 50;
        }
        DualLinkNode var4 = (DualLinkNode) (this.field_h.findByKey((byte) 106, param1));
        if (var4 != null) {
          this.field_d.addLast(2, var4);
        }
        return var4;
    }

    FixedCapacityNodeCache(int param0) {
        int var2 = 0;
        this.field_b = new DualLinkNode();
        this.field_d = new SecondaryNodeDeque();
        this.field_c = param0;
        for (var2 = 1; param0 > var2 + var2; var2 = var2 + var2) {
        }
        this.field_h = new IntrusiveNodeHashTable(var2);
    }

    static {
        field_f = "You have 1 unread message!";
    }
}
