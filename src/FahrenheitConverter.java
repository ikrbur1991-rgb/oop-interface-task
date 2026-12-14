public class FahrenheitConverter implements BaseConverter {
    @Override
    public double convert(double celsius) {
        return (celsius * 9.0 / 5.0) + 32.0;
    }
}
