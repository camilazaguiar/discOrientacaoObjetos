import java.time.DayOfWeek;

public enum DiaSemana {
    DOMINGO, SEGUNDAFEIRA, TERÇAFEIRA, QUARTAFEIRA, QUINTAFEIRA, SEXTAFEIRA, SABADO;
    
    public static DiaSemana getEnum(String dia) {
        dia = dia.toUpperCase();
        for (DiaSemana value : DiaSemana.values())
            if (value.name().equals(dia))
                return value;

        return null;
    }
    public static DiaSemana converter(DayOfWeek diaJava) {
        switch (diaJava) {
            case SUNDAY:    return DOMINGO;
            case MONDAY:    return SEGUNDAFEIRA;
            case TUESDAY:   return TERÇAFEIRA;
            case WEDNESDAY: return QUARTAFEIRA;
            case THURSDAY:  return QUINTAFEIRA;
            case FRIDAY:    return SEXTAFEIRA;
            case SATURDAY:  return SABADO;
            default: return null;
        }
    }
}
