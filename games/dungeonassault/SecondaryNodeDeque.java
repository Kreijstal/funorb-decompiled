/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class SecondaryNodeDeque implements Iterable {
    static AccountRequestState field_b;
    static String field_c;
    static String field_f;
    DualLinkNode sentinel;
    static RgbSprite field_a;
    static int field_g;
    static String field_e;

    final static boolean isStartupDisplayAllowed(boolean param0) {
        if (param0) {
          field_g = -66;
          return true;
        }
        return true;
    }

    final void addLast(DualLinkNode param0, boolean param1) {
        if (param1) {
          return;
        }
        try {
          if (null != param0.field_l) {
            param0.unlinkSecondary((byte) -2);
          }
          param0.field_n = this.sentinel;
          param0.field_l = this.sentinel.field_l;
          param0.field_l.field_n = param0;
          param0.field_n.field_l = param0;
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "dh.D(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public final Iterator iterator() {
        return (Iterator) ((Object) new SecondaryNodeDequeIterator(this));
    }

    final static void drawTutorialPanelBackdrop(int param0, int param1, int param2, int param3) {
        int[] var11 = null;
        int[] var9 = null;
        int[] var8 = null;
        int[] var14 = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = DungeonAssault.field_K;
        try {
          var11 = new int[4];
          var9 = var11;
          var8 = var9;
          var14 = var8;
          SoftwareRasterizer.saveClip(var11);
          SoftwareRasterizer.setClip(0, param3 - 16, 640, param2 + (param0 + param3));
          var5 = (200 - ArchiveLoadStep.field_s.field_E >> 1) + param1;
          for (var6 = -16 + param3; 32 + param2 + param3 > var6; var6 = var6 + ArchiveLoadStep.field_s.field_G) {
            ArchiveLoadStep.field_s.draw(var5, var6);
          }
          SoftwareRasterizer.restoreClip(var14);
          DeferredGamePacket.field_n.drawWithVerticalOpacityGradient(param1 + (-DeferredGamePacket.field_n.field_E + 200 >> 1), -(DeferredGamePacket.field_n.field_G >> 1) - 16 + param3, 500, 0);
          TutorialScrollResources.field_c.drawWithVerticalOpacityGradient((200 - TutorialScrollResources.field_c.field_E >> 1) + param1, param2 + param3 + (20 - (TutorialScrollResources.field_c.field_G >> 1)), 0, 500);
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "dh.A(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    final static void advanceStartupLogoFrame(int param0) {
        if (0 - DefaultTextWidgetRenderer.field_b == MouseWheelInput.field_d) {
          MouseWheelInput.field_d = MouseWheelInput.field_d + 1;
          if (param0 <= -123) {
            return;
          }
          SecondaryNodeDeque.isStartupDisplayAllowed(true);
          return;
        }
        if (MouseWheelInput.field_d != -DefaultTextWidgetRenderer.field_b + 250) {
          MouseWheelInput.field_d = MouseWheelInput.field_d + 1;
          if (param0 <= -123) {
            return;
          }
          SecondaryNodeDeque.isStartupDisplayAllowed(true);
          return;
        }
        MouseWheelInput.field_d = MouseWheelInput.field_d + 1;
        if (param0 <= -123) {
          return;
        }
        SecondaryNodeDeque.isStartupDisplayAllowed(true);
    }

    final DualLinkNode removeFirst(boolean param0) {
        DualLinkNode var2 = this.sentinel.field_n;
        if (this.sentinel == var2) {
          return null;
        }
        var2.unlinkSecondary((byte) -2);
        if (param0) {
          return var2;
        }
        DualLinkNode var3 = (DualLinkNode) null;
        this.addLast((DualLinkNode) null, false);
        return var2;
    }

    final static boolean hasAuthenticatedGameSocket(byte param0) {
        if (param0 >= -46) {
          field_g = -126;
          if (GameSocketState.field_c == null) {
            return false;
          }
          if (VerticalScrollbar.field_A == ArchiveProvider.field_c) {
            return true;
          }
          return false;
        }
        if (GameSocketState.field_c == null) {
          return false;
        }
        if (VerticalScrollbar.field_A == ArchiveProvider.field_c) {
          return true;
        }
        return false;
    }

    public static void clearStaticReferences(int param0) {
        field_b = null;
        field_c = null;
        field_a = null;
        if (param0 == 20) {
          field_f = null;
          field_e = null;
          return;
        }
        SecondaryNodeDeque.clearStaticReferences(-80);
        field_f = null;
        field_e = null;
    }

    private SecondaryNodeDeque() throws Throwable {
        throw new Error();
    }

    static {
        field_c = "<br><br>This will activate your dungeon, allowing other players to raid it.";
        field_b = new AccountRequestState();
        field_e = "Traps";
    }
}
