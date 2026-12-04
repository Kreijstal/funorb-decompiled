/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class PointerYAndBoardTileState extends LobbySpectateAndArchiveState {
    static Calendar field_o;
    static int field_m;
    static LobbyOptionWidget[][] field_n;
    static volatile long field_l;

    final static int floorDivide(int param0, boolean param1, int param2) {
        int var3 = param2 >>> 31;
        if (param1) {
          return -13;
        }
        return -var3 + (param2 + var3) / param0;
    }

    final static void configureMembershipPriceBadge(int param0, int param1, int param2, byte param3, Sprite param4, int param5, int param6, int param7, BitmapFont param8, int param9, int param10) {
        try {
          IterableDualLinkDeque.field_b = param1;
          ArchiveRequest.field_p = param7;
          GameStartedAndIgnoreListState.field_c = param0;
          StatusEffectInfo.field_c = param2;
          BuffVendorAnimation.field_B = param4;
          SetMoveSlotCooldownEffect.field_j = param9;
          MembershipBenefitsArchiveState.field_m = param10;
          if (param3 > -57) {
            field_l = -90L;
          }
          TeleportEvent.field_r = param6;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "gd.A(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ',' + param5 + ',' + param6 + ',' + param7 + ',' + (param8 != null ? "{...}" : "null") + ',' + param9 + ',' + param10 + ')');
        }
    }

    public static void resetStaticState(byte param0) {
        field_n = (LobbyOptionWidget[][]) null;
        field_o = null;
        if (param0 != -49) {
          field_m = 109;
        }
    }

    static {
        field_o = Calendar.getInstance(TimeZone.getTimeZone("GMT"));
        field_m = 0;
        field_l = 0L;
    }
}
