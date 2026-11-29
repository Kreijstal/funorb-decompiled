/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class LoginCredentialType {
    int field_c;
    static int field_a;
    static int field_b;

    final static void selectRandomBackgroundTrack(int param0) {
        AchievementNotification.setBackgroundMusicTrack(StrongCacheEntry.field_y[ModalDialog.nextIntBelowBound(28207, TypeZeroEncodedNameCredentials.field_n, StrongCacheEntry.field_y.length)], -102);
        if (param0 < 81) {
          field_a = -35;
        }
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    final static void runStartupMusicHook(boolean param0) {
        if (param0) {
          LoginCredentialType.selectRandomBackgroundTrack(-48);
        }
    }

    LoginCredentialType(int param0) {
        this.field_c = param0;
    }

    final static boolean isNoticeMenuConfigured(boolean param0) {
        if (!param0) {
          return true;
        }
        return FullscreenAndMenuSupport.field_a;
    }

    final static LobbyPlayerRow findLobbyPlayerById(byte param0, long param1) {
        if (param0 <= -75) {
          return (LobbyPlayerRow) (LobbyTabbedPanel.field_Mb.get(param1, 3000));
        }
        LoginCredentialType.findLobbyPlayerById((byte) -33, -47L);
        return (LobbyPlayerRow) (LobbyTabbedPanel.field_Mb.get(param1, 3000));
    }

    static {
        field_b = 20;
    }
}
