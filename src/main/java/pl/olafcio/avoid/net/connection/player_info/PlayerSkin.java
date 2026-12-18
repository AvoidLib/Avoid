package pl.olafcio.avoid.net.connection.player_info;

import pl.olafcio.avoid.net.services.list.session.PlayerTextures;
import pl.olafcio.avoid.net.services.list.session.SignatureSpec;

public record PlayerSkin(PlayerTextures textures, PlayerModel model) {
    public boolean signed() {
        return textures.signatureState() == SignatureSpec.SIGNED;
    }
}
