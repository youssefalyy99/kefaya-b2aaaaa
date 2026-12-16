package finalproject;

public class DepartmentRepository extends FileRepository<Department> {

    public DepartmentRepository(DataStore store) {
        super(store, "departments.txt");
    }

    @Override
    protected String idOf(Department d) {
        return d.getDepartmentId();
    }

    @Override
    protected String toLine(Department d) {
        return join(d.getDepartmentId(), d.getName(), String.valueOf(d.isActive()));
    }

    @Override
    protected Department fromLine(String line) {
        String[] f = split(line);
        Department department = new Department(f[0], f[1]);
        if (!Boolean.parseBoolean(f[2])) {
            department.deactivate();
        }
        return department;
    }
}