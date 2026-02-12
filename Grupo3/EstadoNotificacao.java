public enum EstadoNotificacao {
    PREVISTA, PENDENTE, ENVIADA, CANCELADA;

    public static EstadoNotificacao getEnum(String estado) {
        estado = estado.toUpperCase();

        for (EstadoNotificacao value : EstadoNotificacao.values())
            if (value.name().equals(estado))
                return value;

        return null;
    }
}