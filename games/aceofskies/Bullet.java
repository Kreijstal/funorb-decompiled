/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class Bullet extends FlightBody {
    static String field_k;
    Aircraft sourceAircraft;
    int remainingTicks;
    static int field_g;
    static String field_j;

    public Bullet() {
        super(new Vector2());
    }

    final void spawn(int sideOffset, int headingOffset, double turnOffset, Aircraft sourceAircraft) {
        try {
          this.sourceAircraft = sourceAircraft;
          this.position.setFrom(this.sourceAircraft.position, true);
          this.speed = 20.0;
          this.remainingTicks = 64;
          this.headingOffset = headingOffset;
          this.heading = this.sourceAircraft.heading;
          this.moveSideways((byte) 111, (double)sideOffset);
          this.turn(turnOffset, (byte) 25);
          this.moveForward(24.0, 128);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "eu.M(" + sideOffset + ',' + headingOffset + ',' + turnOffset + ',' + (sourceAircraft != null ? "{...}" : "null") + ')');
        }
    }

    final static void persistSessionSeedBytes(int param0) {
        try {
          if (param0 != 0) {
            field_g = -18;
          }
          if (null != BitmapFontMetrics.field_g) {
            try {
              BitmapFontMetrics.field_g.seek(true, 0L);
              BitmapFontMetrics.field_g.write(24, IntKeyLookup.incomingPacket.payload, IntKeyLookup.incomingPacket.position, -105);
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              Throwable decompiledCaughtException = decompiledCaughtParameter0;
              Exception var1 = (Exception) (Object) decompiledCaughtException;
            }
          }
          IntKeyLookup.incomingPacket.position = IntKeyLookup.incomingPacket.position + 24;
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static void requestMenu(byte obfuscationGuard, int screenId, boolean pointerSelection) {
        int var3 = -50 % ((-21 - obfuscationGuard) / 51);
        AffineTransform3D.menuTransitionTicks = 0;
        OpenGlFoamWaterReflectionEffect.nextMenuId = screenId;
        if (!(OpenGlFoamWaterReflectionEffect.nextMenuId < 0)) {
          GlyphMask.menuScreens[OpenGlFoamWaterReflectionEffect.nextMenuId].open(pointerSelection, 1);
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 24) {
          Bullet.clearStaticReferences(111);
          field_j = null;
          field_k = null;
          return;
        }
        field_j = null;
        field_k = null;
    }

    final static byte[] copyByteRange(byte[] param0, int param1, byte param2, int param3) {
        String stackIn_5_2 = null;
        try {
          byte[] var6 = new byte[param1];
          byte[] var4 = var6;
          int var5 = -115 / ((param2 + 94) / 32);
          ArrayBlockSupport.copyByteRange(param0, param3, var6, 0, param1);
          byte[] stackIn_1_0 = var6;
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var4_ref = decompiledCaughtException;
          RuntimeException stackIn_4_0 = var4_ref;
          StringBuilder stackIn_4_1 = new StringBuilder().append("eu.I(");
          if (param0 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final static void sortAndLimitRankingRows(int param0, boolean param1) {
        int var3 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          DefaultTextWidgetRenderer.sortRankingRowIndexes(MidiNote.field_o, (byte) -31, LoginCredentialsAndLogoAudio.field_a, param1, param0, DiskArchiveRequest.field_w, 0);
          for (int var2_int = 0; DiskArchiveRequest.field_w > var2_int; var2_int++) {
            WidgetMenuEntryAndDisplayState.field_d[param0 + var2_int] = var2_int;
          }
          DefaultTextWidgetRenderer.sortRankingRowIndexes(PasswordEmailWarningState.field_d, (byte) -52, AccountInputAndTooltipState.field_a, false, param0 + param0, DiskArchiveRequest.field_w + param0, param0);
          if (param0 >= DiskArchiveRequest.field_w) {
            return;
          }
          DiskArchiveRequest.field_w = param0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var2 = decompiledCaughtException;
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) var2), "eu.J(" + param0 + ',' + param1 + ')');
        }
    }

    static {
        field_k = "Data server full or too many connections from your address. Please try again in a few minutes.";
        field_j = "Back";
    }
}
