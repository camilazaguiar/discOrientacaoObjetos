public enum ModeloServico {
    LIMPEZA, CIRURGIA, ESTETICA, APARELHO;

    private static final ModeloServico[] arrayModelos = ModeloServico.values();

    public static int getSize() {
        return arrayModelos.length;
    }

    public static ModeloServico getEnum(String modelo) {
        modelo = modelo.toUpperCase();

        for (ModeloServico value : ModeloServico.arrayModelos)
            if (value.name().equals(modelo))
                return value;

        return null;
    }
}
