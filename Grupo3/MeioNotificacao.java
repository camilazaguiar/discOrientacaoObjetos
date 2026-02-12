public enum MeioNotificacao {
    SMS, EMAIL, PUSH;

    public static MeioNotificacao getEnum(String meio) {
        meio = meio.toUpperCase();

        for (MeioNotificacao value : MeioNotificacao.values())
            if (value.name().equals(meio))
                return value;

        return null;
    }
}