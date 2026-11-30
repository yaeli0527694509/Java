package Form;

import javax.swing.*;

public class NewForm {
    private JTextField id;
    private JTextField first_name;
    private JTextField last_name;
    private JSpinner salary;
    private JComboBox specialty;
    private JCheckBox academin_education;
    private JTextField elemntry_dchool;
    private JTextField high_school;
    private JButton menu;
    private JButton save;

    worker w = new worker(this.id, this.first_name, this.last_name, this.salary, this.specialty, this.academin_education, this.elemntry_dchool, this.high_school);

    public void setSalary(JSpinner salary) {
        Integer value = Integer.valueOf(3000);
        Integer min = Integer.valueOf(3000);
        Integer max = Integer.valueOf(10000);
        Integer step = Integer.valueOf(1000);
        SpinnerNumberModel model = new SpinnerNumberModel(value, min, max, step);

        this.salary.setModel(model);
        this.salary = salary;
        //int fifty = model.getNumber().intValue();
    }

    public void setSave(worker w) {
        w.addWorker(w);
    }
}
