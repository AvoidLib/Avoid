package pl.olafcio.avoid.net.services.list.session;

public enum SignatureSpec {
    /**
     * There's no signature present.
     */
    UNSIGNED,

    /**
     * The signature present is invalid.
     */
    INVALID,

    /**
     * The signature is present and valid.
     */
    SIGNED
}
