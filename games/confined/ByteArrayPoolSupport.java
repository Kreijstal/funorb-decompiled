/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ByteArrayPoolSupport {
    static PrimaryNodeDeque field_b;
    static String field_a;
    static RgbSprite[] field_d;
    static String[] field_c;

    public static void clearStaticReferences(byte param0) {
        field_a = null;
        field_c = null;
        if (param0 >= 43) {
          field_b = null;
          field_d = null;
          return;
        }
        field_a = (String) null;
        field_b = null;
        field_d = null;
    }

    final static void drawAccountDialogBackdrop(boolean param0, boolean param1, boolean param2) {
        java.awt.Component var4 = null;
        java.awt.Component var4Lifetime1;
        if (!param2) {
          SoftwareRasterizer.clearRaster();
          if (!param1) {
            var4 = (java.awt.Component) null;
            ByteArrayPoolSupport.detachKeyboardListeners((java.awt.Component) null, (byte) 72);
            ProjectileRay.drawAccountDialogLayers((byte) 35, param2);
            return;
          }
          ProjectileRay.drawAccountDialogLayers((byte) 35, param2);
          return;
        }
        SoftwareRasterizer.fillRectangleAlpha(0, 0, SoftwareRasterizer.field_g, SoftwareRasterizer.field_l, 0, 192);
        if (!param1) {
          var4Lifetime1 = (java.awt.Component) null;
          ByteArrayPoolSupport.detachKeyboardListeners((java.awt.Component) null, (byte) 72);
          ProjectileRay.drawAccountDialogLayers((byte) 35, param2);
          return;
        }
        ProjectileRay.drawAccountDialogLayers((byte) 35, param2);
    }

    final synchronized static byte[] acquireByteArray(int param0, int param1) {
        int fieldTemp$31 = 0;
        int fieldTemp$28 = 0;
        int dupTemp$29 = 0;
        byte[][] arrayValue$30 = null;
        int fieldTemp$21 = 0;
        int fieldTemp$25 = 0;
        int dupTemp$26 = 0;
        byte[][] arrayValue$27 = null;
        int fieldTemp$22 = 0;
        int dupTemp$23 = 0;
        byte[][] arrayValue$24 = null;
        int fieldTemp$20 = 0;
        int fieldTemp$17 = 0;
        int dupTemp$18 = 0;
        byte[][] arrayValue$19 = null;
        int dupTemp$12 = 0;
        byte[][] arrayValue$13 = null;
        int fieldTemp$16 = 0;
        int dupTemp$14 = 0;
        byte[][] arrayValue$15 = null;
        int dupTemp$2 = 0;
        byte[][] arrayValue$3 = null;
        int fieldTemp$4 = 0;
        int dupTemp$5 = 0;
        byte[][] arrayValue$6 = null;
        int dupTemp$7 = 0;
        byte[][] arrayValue$8 = null;
        int fieldTemp$9 = 0;
        int dupTemp$10 = 0;
        byte[][] arrayValue$11 = null;
        byte[] var2_ref_byte__;
        int var2;
        byte[] var3;
        int var2Lifetime1;
        int var2Lifetime2;
        int var2Lifetime3;
        int var2Lifetime4;
        int var2Lifetime5;
        int var2Lifetime6;
        int var2Lifetime1Lifetime1;
        int var2Lifetime1Lifetime2;
        int var2Lifetime2Lifetime1;
        byte[] var2_ref_byte__Lifetime1;
        byte[] var2_ref_byte__Lifetime2;
        byte[] var2_ref_byte__Lifetime3;
        byte[] var3Lifetime1;
        byte[] var3Lifetime2;
        byte[] var3Lifetime3;
        byte[] var3Lifetime4;
        byte[] var2_ref_byte__Lifetime4;
        byte[] var2_ref_byte__Lifetime5;
        byte[] var2_ref_byte__Lifetime6;
        byte[] var2_ref_byte__Lifetime7;
        byte[] var3Lifetime5;
        byte[] var3Lifetime6;
        byte[] var2_ref_byte__Lifetime1Lifetime1;
        byte[] var2_ref_byte__Lifetime1Lifetime2;
        byte[] var3Lifetime1Lifetime1;
        byte[] var3Lifetime1Lifetime2;
        byte[] var3Lifetime2Lifetime1;
        if (param0 == 100) {
          if (FieldValidationStatus.field_c > 0) {
            fieldTemp$31 = FieldValidationStatus.field_c - 1;
            FieldValidationStatus.field_c = FieldValidationStatus.field_c - 1;
            var2_ref_byte__ = SecondaryNodeDeque.field_d[fieldTemp$31];
            SecondaryNodeDeque.field_d[FieldValidationStatus.field_c] = null;
            return var2_ref_byte__;
          }
          if (param0 != 5000) {
            if (param1 >= -98) {
              ByteArrayPoolSupport.acquireByteArray(40, 47);
            }
            if (30000 == param0 &&
              TextLayout.field_f > 0) {
              fieldTemp$28 = TextLayout.field_f - 1;
              TextLayout.field_f = TextLayout.field_f - 1;
              var2_ref_byte__Lifetime4 = HomingProjectile.field_Z[fieldTemp$28];
              HomingProjectile.field_Z[TextLayout.field_f] = null;
              return var2_ref_byte__Lifetime4;
            }
            if (null == HuffmanDecoder.field_a) {
              return new byte[param0];
            }
            for (var2 = 0; NumericTextAndOverlayState.field_d.length > var2; var2++) {
              if (param0 == NumericTextAndOverlayState.field_d[var2] &&
                IndexedSpriteState.field_d[var2] > 0) {
                dupTemp$29 = IndexedSpriteState.field_d[var2] - 1;
                arrayValue$30 = HuffmanDecoder.field_a[var2];
                IndexedSpriteState.field_d[var2] = dupTemp$29;
                var3 = arrayValue$30[dupTemp$29];
                HuffmanDecoder.field_a[var2][IndexedSpriteState.field_d[var2]] = null;
                return var3;
              }
            }
            return new byte[param0];
          }
          if (AccountReconnectAndClientResources.field_a > 0) {
            fieldTemp$21 = AccountReconnectAndClientResources.field_a - 1;
            AccountReconnectAndClientResources.field_a = AccountReconnectAndClientResources.field_a - 1;
            var2_ref_byte__Lifetime5 = IntrusiveNode.field_c[fieldTemp$21];
            IntrusiveNode.field_c[AccountReconnectAndClientResources.field_a] = null;
            return var2_ref_byte__Lifetime5;
          }
          if (param1 < -98) {
            if (30000 == param0 &&
              TextLayout.field_f > 0) {
              fieldTemp$25 = TextLayout.field_f - 1;
              TextLayout.field_f = TextLayout.field_f - 1;
              var2_ref_byte__Lifetime6 = HomingProjectile.field_Z[fieldTemp$25];
              HomingProjectile.field_Z[TextLayout.field_f] = null;
              return var2_ref_byte__Lifetime6;
            }
            if (null == HuffmanDecoder.field_a) {
              return new byte[param0];
            }
            for (var2Lifetime5 = 0; NumericTextAndOverlayState.field_d.length > var2Lifetime5; var2Lifetime5++) {
              if (param0 == NumericTextAndOverlayState.field_d[var2Lifetime5] &&
                IndexedSpriteState.field_d[var2Lifetime5] > 0) {
                dupTemp$26 = IndexedSpriteState.field_d[var2Lifetime5] - 1;
                arrayValue$27 = HuffmanDecoder.field_a[var2Lifetime5];
                IndexedSpriteState.field_d[var2Lifetime5] = dupTemp$26;
                var3Lifetime5 = arrayValue$27[dupTemp$26];
                HuffmanDecoder.field_a[var2Lifetime5][IndexedSpriteState.field_d[var2Lifetime5]] = null;
                return var3Lifetime5;
              }
            }
            return new byte[param0];
          }
          ByteArrayPoolSupport.acquireByteArray(40, 47);
          if (30000 == param0 &&
            TextLayout.field_f > 0) {
            fieldTemp$22 = TextLayout.field_f - 1;
            TextLayout.field_f = TextLayout.field_f - 1;
            var2_ref_byte__Lifetime7 = HomingProjectile.field_Z[fieldTemp$22];
            HomingProjectile.field_Z[TextLayout.field_f] = null;
            return var2_ref_byte__Lifetime7;
          }
          if (null == HuffmanDecoder.field_a) {
            return new byte[param0];
          }
          for (var2Lifetime6 = 0; NumericTextAndOverlayState.field_d.length > var2Lifetime6; var2Lifetime6++) {
            if (param0 == NumericTextAndOverlayState.field_d[var2Lifetime6] &&
              IndexedSpriteState.field_d[var2Lifetime6] > 0) {
              dupTemp$23 = IndexedSpriteState.field_d[var2Lifetime6] - 1;
              arrayValue$24 = HuffmanDecoder.field_a[var2Lifetime6];
              IndexedSpriteState.field_d[var2Lifetime6] = dupTemp$23;
              var3Lifetime6 = arrayValue$24[dupTemp$23];
              HuffmanDecoder.field_a[var2Lifetime6][IndexedSpriteState.field_d[var2Lifetime6]] = null;
              return var3Lifetime6;
            }
          }
          return new byte[param0];
        }
        if (param0 == 5000) {
          if (AccountReconnectAndClientResources.field_a > 0) {
            fieldTemp$20 = AccountReconnectAndClientResources.field_a - 1;
            AccountReconnectAndClientResources.field_a = AccountReconnectAndClientResources.field_a - 1;
            var2_ref_byte__Lifetime1 = IntrusiveNode.field_c[fieldTemp$20];
            IntrusiveNode.field_c[AccountReconnectAndClientResources.field_a] = null;
            return var2_ref_byte__Lifetime1;
          }
          if (param1 >= -98) {
            ByteArrayPoolSupport.acquireByteArray(40, 47);
            if (30000 == param0 &&
              TextLayout.field_f > 0) {
              fieldTemp$17 = TextLayout.field_f - 1;
              TextLayout.field_f = TextLayout.field_f - 1;
              var2_ref_byte__Lifetime1Lifetime1 = HomingProjectile.field_Z[fieldTemp$17];
              HomingProjectile.field_Z[TextLayout.field_f] = null;
              return var2_ref_byte__Lifetime1Lifetime1;
            }
            if (null == HuffmanDecoder.field_a) {
              return new byte[param0];
            }
            for (var2Lifetime1 = 0; NumericTextAndOverlayState.field_d.length > var2Lifetime1; var2Lifetime1++) {
              if (param0 == NumericTextAndOverlayState.field_d[var2Lifetime1] &&
                IndexedSpriteState.field_d[var2Lifetime1] > 0) {
                dupTemp$18 = IndexedSpriteState.field_d[var2Lifetime1] - 1;
                arrayValue$19 = HuffmanDecoder.field_a[var2Lifetime1];
                IndexedSpriteState.field_d[var2Lifetime1] = dupTemp$18;
                var3Lifetime1 = arrayValue$19[dupTemp$18];
                HuffmanDecoder.field_a[var2Lifetime1][IndexedSpriteState.field_d[var2Lifetime1]] = null;
                return var3Lifetime1;
              }
            }
            return new byte[param0];
          }
          if (30000 != param0) {
            if (null == HuffmanDecoder.field_a) {
              return new byte[param0];
            }
            for (var2Lifetime1Lifetime1 = 0; NumericTextAndOverlayState.field_d.length > var2Lifetime1Lifetime1; var2Lifetime1Lifetime1++) {
              if (param0 == NumericTextAndOverlayState.field_d[var2Lifetime1Lifetime1] &&
                IndexedSpriteState.field_d[var2Lifetime1Lifetime1] > 0) {
                dupTemp$12 = IndexedSpriteState.field_d[var2Lifetime1Lifetime1] - 1;
                arrayValue$13 = HuffmanDecoder.field_a[var2Lifetime1Lifetime1];
                IndexedSpriteState.field_d[var2Lifetime1Lifetime1] = dupTemp$12;
                var3Lifetime1Lifetime1 = arrayValue$13[dupTemp$12];
                HuffmanDecoder.field_a[var2Lifetime1Lifetime1][IndexedSpriteState.field_d[var2Lifetime1Lifetime1]] = null;
                return var3Lifetime1Lifetime1;
              }
            }
            return new byte[param0];
          }
          if (TextLayout.field_f > 0) {
            fieldTemp$16 = TextLayout.field_f - 1;
            TextLayout.field_f = TextLayout.field_f - 1;
            var2_ref_byte__Lifetime1Lifetime2 = HomingProjectile.field_Z[fieldTemp$16];
            HomingProjectile.field_Z[TextLayout.field_f] = null;
            return var2_ref_byte__Lifetime1Lifetime2;
          }
          if (null == HuffmanDecoder.field_a) {
            return new byte[param0];
          }
          for (var2Lifetime1Lifetime2 = 0; NumericTextAndOverlayState.field_d.length > var2Lifetime1Lifetime2; var2Lifetime1Lifetime2++) {
            if (param0 == NumericTextAndOverlayState.field_d[var2Lifetime1Lifetime2] &&
              IndexedSpriteState.field_d[var2Lifetime1Lifetime2] > 0) {
              dupTemp$14 = IndexedSpriteState.field_d[var2Lifetime1Lifetime2] - 1;
              arrayValue$15 = HuffmanDecoder.field_a[var2Lifetime1Lifetime2];
              IndexedSpriteState.field_d[var2Lifetime1Lifetime2] = dupTemp$14;
              var3Lifetime1Lifetime2 = arrayValue$15[dupTemp$14];
              HuffmanDecoder.field_a[var2Lifetime1Lifetime2][IndexedSpriteState.field_d[var2Lifetime1Lifetime2]] = null;
              return var3Lifetime1Lifetime2;
            }
          }
          return new byte[param0];
        }
        if (param1 < -98) {
          if (30000 != param0) {
            if (null == HuffmanDecoder.field_a) {
              return new byte[param0];
            }
            for (var2Lifetime2 = 0; NumericTextAndOverlayState.field_d.length > var2Lifetime2; var2Lifetime2++) {
              if (param0 == NumericTextAndOverlayState.field_d[var2Lifetime2] &&
                IndexedSpriteState.field_d[var2Lifetime2] > 0) {
                dupTemp$2 = IndexedSpriteState.field_d[var2Lifetime2] - 1;
                arrayValue$3 = HuffmanDecoder.field_a[var2Lifetime2];
                IndexedSpriteState.field_d[var2Lifetime2] = dupTemp$2;
                var3Lifetime2 = arrayValue$3[dupTemp$2];
                HuffmanDecoder.field_a[var2Lifetime2][IndexedSpriteState.field_d[var2Lifetime2]] = null;
                return var3Lifetime2;
              }
            }
            return new byte[param0];
          }
          if (TextLayout.field_f > 0) {
            fieldTemp$4 = TextLayout.field_f - 1;
            TextLayout.field_f = TextLayout.field_f - 1;
            var2_ref_byte__Lifetime2 = HomingProjectile.field_Z[fieldTemp$4];
            HomingProjectile.field_Z[TextLayout.field_f] = null;
            return var2_ref_byte__Lifetime2;
          }
          if (null == HuffmanDecoder.field_a) {
            return new byte[param0];
          }
          for (var2Lifetime2Lifetime1 = 0; NumericTextAndOverlayState.field_d.length > var2Lifetime2Lifetime1; var2Lifetime2Lifetime1++) {
            if (param0 == NumericTextAndOverlayState.field_d[var2Lifetime2Lifetime1] &&
              IndexedSpriteState.field_d[var2Lifetime2Lifetime1] > 0) {
              dupTemp$5 = IndexedSpriteState.field_d[var2Lifetime2Lifetime1] - 1;
              arrayValue$6 = HuffmanDecoder.field_a[var2Lifetime2Lifetime1];
              IndexedSpriteState.field_d[var2Lifetime2Lifetime1] = dupTemp$5;
              var3Lifetime2Lifetime1 = arrayValue$6[dupTemp$5];
              HuffmanDecoder.field_a[var2Lifetime2Lifetime1][IndexedSpriteState.field_d[var2Lifetime2Lifetime1]] = null;
              return var3Lifetime2Lifetime1;
            }
          }
          return new byte[param0];
        }
        ByteArrayPoolSupport.acquireByteArray(40, 47);
        if (30000 != param0) {
          if (null == HuffmanDecoder.field_a) {
            return new byte[param0];
          }
          for (var2Lifetime3 = 0; NumericTextAndOverlayState.field_d.length > var2Lifetime3; var2Lifetime3++) {
            if (param0 == NumericTextAndOverlayState.field_d[var2Lifetime3] &&
              IndexedSpriteState.field_d[var2Lifetime3] > 0) {
              dupTemp$7 = IndexedSpriteState.field_d[var2Lifetime3] - 1;
              arrayValue$8 = HuffmanDecoder.field_a[var2Lifetime3];
              IndexedSpriteState.field_d[var2Lifetime3] = dupTemp$7;
              var3Lifetime3 = arrayValue$8[dupTemp$7];
              HuffmanDecoder.field_a[var2Lifetime3][IndexedSpriteState.field_d[var2Lifetime3]] = null;
              return var3Lifetime3;
            }
          }
          return new byte[param0];
        }
        if (TextLayout.field_f > 0) {
          fieldTemp$9 = TextLayout.field_f - 1;
          TextLayout.field_f = TextLayout.field_f - 1;
          var2_ref_byte__Lifetime3 = HomingProjectile.field_Z[fieldTemp$9];
          HomingProjectile.field_Z[TextLayout.field_f] = null;
          return var2_ref_byte__Lifetime3;
        }
        if (null != HuffmanDecoder.field_a) {
          for (var2Lifetime4 = 0; NumericTextAndOverlayState.field_d.length > var2Lifetime4; var2Lifetime4++) {
            if (param0 == NumericTextAndOverlayState.field_d[var2Lifetime4] &&
              IndexedSpriteState.field_d[var2Lifetime4] > 0) {
              dupTemp$10 = IndexedSpriteState.field_d[var2Lifetime4] - 1;
              arrayValue$11 = HuffmanDecoder.field_a[var2Lifetime4];
              IndexedSpriteState.field_d[var2Lifetime4] = dupTemp$10;
              var3Lifetime4 = arrayValue$11[dupTemp$10];
              HuffmanDecoder.field_a[var2Lifetime4][IndexedSpriteState.field_d[var2Lifetime4]] = null;
              return var3Lifetime4;
            }
          }
        }
        return new byte[param0];
    }

    final static void detachKeyboardListeners(java.awt.Component param0, byte param1) {
        try {
          param0.removeKeyListener(EntityMotionSnapshot.field_p);
          param0.removeFocusListener(EntityMotionSnapshot.field_p);
          int var2_int = -9 / ((param1 - 20) / 56);
          MenuHitAndAudioSupport.field_a = -1;
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "dl.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    static {
        field_b = new PrimaryNodeDeque();
        field_a = "Loading graphics";
    }
}
