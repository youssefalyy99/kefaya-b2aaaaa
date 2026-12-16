package finalproject;

public class MedicationRepository extends FileRepository<Medication> {

    public MedicationRepository(DataStore store) {
        super(store, "medications.txt");
    }

    @Override
    protected String idOf(Medication m) {
        return m.getMedicationId();
    }

    @Override
    protected String toLine(Medication m) {
        return join(m.getMedicationId(), m.getName(),
                String.valueOf(m.getUnitPrice()),
                String.valueOf(m.getStockQty()),
                String.valueOf(m.getReorderLevel()));
    }

    @Override
    protected Medication fromLine(String line) {
        String[] f = split(line);
        return new Medication(f[0], f[1],
                Double.parseDouble(f[2]),
                Integer.parseInt(f[3]),
                Integer.parseInt(f[4]));
    }
}